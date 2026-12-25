@file:OptIn(org.luckypray.dexkit.annotations.DexKitExperimentalApi::class)

package top.hookvip.wxtablet.utils

import android.view.View
import com.highcapable.yukihookapi.hook.log.YLog
import org.luckypray.dexkit.DexKitBridge
import org.luckypray.dexkit.DexKitCacheBridge
import org.luckypray.dexkit.result.MethodData
import top.hookvip.wxtablet.data.HostInfo
import java.lang.reflect.Method

internal class WXConfig(
    private val host: HostInfo
) : AutoCloseable {

    private companion object {
        private var initialized = false

        @Synchronized
        fun initCache(cacheDir: String) {
            if (initialized) return
            System.loadLibrary("dexkit")
            DexKitCacheBridge.init(FastKv("WXConfigV2", cacheDir))
            initialized = true
        }
    }

    init {
        initCache(host.cacheDir)
    }

    private val bridge = DexKitCacheBridge.create(host.version, host.loader)

    fun tabletMethods(): List<Method> = resolve("TabletCheck") {
        // 旧版没有该日志。8.0.78 起 Lenovo 字符串移到了无参机型判断中。
        val check = findTabletCheck("inTabletEnv, no tablet condition matched, return false")
            ?: findTabletCheck("Lenovo TB-9707F")
            ?: error("Tablet check not found")

        // 两个入口一起缓存，避免 8.0.80 起外层直接返回已缓存的判断结果。
        val entry = check.callers.singleOrNull {
            it.className == check.className && it.paramCount == 0 && it.returnTypeName == "boolean"
        }
        listOfNotNull(check, entry)
    }

    fun loginButtonMethod(): Method? = resolve("LoginButton") {
        // 8.0.81 有多个登录页面引用同一字符串，旧版可能没有该按钮。
        val candidates = findMethod {
            matcher {
                returnType(Void.TYPE)
                usingStrings("loginAsOtherDeviceBtn")
            }
        }.filter { it.paramTypeNames.firstOrNull() == View::class.java.name }
        if (candidates.size <= 1) candidates else listOf(candidates.single { "aspad" in it.usingStrings })
    }.singleOrNull()

    private fun DexKitBridge.findTabletCheck(marker: String) = findMethod {
        matcher {
            returnType(Boolean::class.java)
            paramCount(1)
            usingStrings(marker)
        }
    }.singleOrNull()

    private fun resolve(name: String, find: DexKitBridge.() -> List<MethodData>): List<Method> {
        fun lookup(allowRetry: Boolean): List<Method> {
            var scanned = false
            val descriptors = bridge.getMethodsDirectOrEmpty(name) {
                scanned = true
                find()
            }
            val methods = try {
                descriptors.map { it.getMethodInstance(host.loader) }
            } catch (e: ReflectiveOperationException) {
                // 缓存桥在反射之前写入结果，重查失败时也要清理当前版本的失效记录。
                DexKitCacheBridge.clearCache(host.version)
                if (scanned || !allowRetry) throw e
                YLog.warn("Stale $name cache for ${host.version}, retrying", e)
                return lookup(allowRetry = false)
            }
            YLog.info("$name (${if (scanned) "query" else "cache"}) = $descriptors")
            return methods
        }

        return try {
            lookup(allowRetry = true)
        } catch (e: Exception) {
            YLog.warn("Failed to resolve $name for ${host.version}", e)
            emptyList()
        }
    }

    override fun close() = bridge.close()
}
