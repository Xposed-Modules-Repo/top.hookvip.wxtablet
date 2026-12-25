package top.hookvip.wxtablet.entry

import android.app.Application
import android.content.Context
import android.content.Intent
import android.view.View
import androidx.core.view.isGone
import com.highcapable.yukihookapi.hook.entity.YukiBaseHooker
import com.highcapable.yukihookapi.hook.factory.field
import com.highcapable.yukihookapi.hook.factory.method
import com.highcapable.yukihookapi.hook.log.YLog
import top.hookvip.wxtablet.BuildConfig
import top.hookvip.wxtablet.data.HostInfo
import top.hookvip.wxtablet.utils.WXConfig
import java.lang.reflect.Method

object TabletHooker : YukiBaseHooker() {

    override fun onHook() {
        if ("com.tencent.mm.app.Application".toClassOrNull(appClassLoader) == null) return

        val tinker = "com.tencent.tinker.loader.app.TinkerApplication".toClass()
        // 补丁加载器已就绪。等微信的初始化回调结束再查找，后台线程可能已完成平板判断。
        val createDelegate = tinker.method {
            name { it == "createInlineFence" || it == "createDelegate" }
            param(
                Application::class.java, Int::class.java, String::class.java, Boolean::class.java,
                Long::class.java, Long::class.java, Intent::class.java
            )
        }.ignored().give()
        if (createDelegate != null) {
            createDelegate.hook {
                before { onTinkerLoaded(instance) }
            }
            return
        }

        // 未知 Tinker 实现仍沿用原入口，避免在热更新前读取基础包。
        tinker.method {
            name("onBaseContextAttached")
            param(Context::class.java, Long::class.java, Long::class.java)
        }.hook {
            after { onTinkerLoaded(instance) }
        }
    }

    private fun onTinkerLoaded(application: Any) {
        val loader = application.javaClass.method {
            name = "getClassLoader"
            superClass()
        }.get(application).invoke<ClassLoader>()!!
        logTinkerResult(application, loader)
        installHooks(HostInfo(appInfo.dataDir, loader))
    }

    @Suppress("DEPRECATION")
    private fun logTinkerResult(application: Any, loader: ClassLoader) {
        try {
            val intent = application.javaClass.field {
                name("tinkerResultIntent")
                superClass()
            }.get(application).cast<Intent>()
            val extras = intent?.extras
            val result = extras?.get("intent_return_code")
            YLog.info("Tinker result = ${result ?: "unknown"}")
            if (!BuildConfig.DEBUG) return

            YLog.debug("TinkerLoader.tryLoad -> TinkerClassLoader = $loader")
            YLog.debug("TinkerLoader.tryLoad -> PathClassLoader = ${application.javaClass.classLoader}")
            if (extras == null) return
            for (key in extras.keySet()) {
                YLog.debug("TinkerLoader.tryLoad -> ResultIntent($key = ${extras.get(key)})")
            }
        } catch (e: Exception) {
            YLog.warn("Failed to read tinkerResultIntent", e)
        }
    }

    private fun installHooks(host: HostInfo) {
        YLog.info("Installing tablet hooks for ${host.version}")
        WXConfig(host).use { config ->
            config.tabletMethods().forEach(::hookTabletCheck)
            config.loginButtonMethod()?.let(::hookLoginButton)
        }
    }

    private fun hookTabletCheck(method: Method) {
        method.hook {
            // 在微信写入缓存前返回，聊天页的语音布局例外只影响本次调用。
            before {
                result = Throwable().stackTrace.none {
                    it.className.startsWith("com.tencent.mm.pluginsdk.ui.chat.")
                }
            }
        }
    }

    private fun hookLoginButton(method: Method) {
        method.hook {
            before {
                val button = args(0).cast<View>() ?: return@before
                if (button.isGone) button.visibility = View.VISIBLE
            }
        }
    }
}
