package top.hookvip.wxtablet.data

import com.highcapable.yukihookapi.hook.factory.field
import com.highcapable.yukihookapi.hook.factory.toClass

internal class HostInfo(dataDir: String,val loader: ClassLoader) {
    val cacheDir = "$dataDir/files/WeChatTablet/"
    val version: String

    init {
        val config = "com.tencent.mm.boot.BuildConfig".toClass(loader)
        val isPlay = config.field { name = "BUILD_TAG" }.get().string().contains("_GP_")
        val versionName = config.field { name = "VERSION_NAME" }.get().string()
        val versionCode = config.field { name = "VERSION_CODE" }.get().int()
        val clientVersion = config.field { name = "CLIENT_VERSION_ARM64" }.get().string()
        val prefix = if (isPlay) "Play" else ""
        version = "$prefix$versionName($versionCode)_$clientVersion"
    }
}