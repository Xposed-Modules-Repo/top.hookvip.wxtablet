@file:OptIn(org.luckypray.dexkit.annotations.DexKitExperimentalApi::class)

package top.hookvip.wxtablet.utils

import com.highcapable.yukihookapi.hook.log.YLog
import io.fastkv.FastKV
import io.fastkv.interfaces.FastCipher
import org.json.JSONArray
import org.luckypray.dexkit.DexKitCacheBridge

internal class FastKv(id: String, storePath: String) : DexKitCacheBridge.Cache {
    private companion object {
        const val PASSWORD = "8x9IDjjFd3UOawiT"
    }

    private val kv by lazy {
        FastKV.Builder(storePath, id).cipher(Cipher()).build()
    }

    override fun getString(key: String, default: String?) = access(default) {
        getString(key, default)
    }

    override fun putString(key: String, value: String) = write { putString(key, value) }

    override fun getStringList(key: String, default: List<String>?) = access(default) {
        val json = JSONArray(getString(key, null) ?: return@access default)
        List(json.length()) { json.getString(it) }
    }

    override fun putStringList(key: String, value: List<String>) = write {
        putString(key, JSONArray(value).toString())
    }

    override fun remove(key: String) = write { remove(key) }
    override fun getAllKeys() = access(emptySet<String>()) { all.keys }
    override fun clearAll() = write { clear() }

    private inline fun write(block: FastKV.() -> Unit) = access(Unit, block)

    // 缓存不可用时仍允许 DexKit 查询并使用本次结果。
    private inline fun <T> access(default: T, block: FastKV.() -> T): T = try {
        kv.block()
    } catch (e: Exception) {
        YLog.warn("Failed to access DexKit cache", e)
        default
    }

    private class Cipher : FastCipher {
        private val aes = AesHelper(PASSWORD, PASSWORD)

        override fun encrypt(src: ByteArray) = aes.encrypt(src)
        override fun decrypt(dst: ByteArray) = aes.decrypt(dst)

        override fun encrypt(src: Int) = src
        override fun encrypt(src: Long) = src
        override fun decrypt(dst: Int) = dst
        override fun decrypt(dst: Long) = dst
    }
}
