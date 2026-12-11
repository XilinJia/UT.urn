package ac.stresa.uturn

import ac.mdiq.podcini.shared.CaptionSpec
import ac.mdiq.podcini.shared.HTTPAttribs
import ac.roma.npeconnector.BaseProvider
import ac.roma.npeconnector.toCaptionSpec
import android.util.Log
import io.ktor.http.Url

class UTurnProvider: BaseProvider(0) {

    override fun httpAtribsFor(url: String): HTTPAttribs {
        return HTTPAttribs(userAgent(url), "https://www.youtube.com", "https://www.youtube.com")
    }

    override fun getCaptionSpecs(url: String): List<CaptionSpec> {
        var cSpecs = listOf<CaptionSpec>()
        val subs = getStreamInfo(url)?.subtitles
        if (subs != null) cSpecs = subs.mapNotNull { it.toCaptionSpec() }.toList()
        return cSpecs
    }

    override fun isChannel(url: String): Boolean {
        try {
            val uURL =  Url(url)
            return uURL.encodedPath.startsWith("/channel") || uURL.encodedPath.startsWith("/@")
        } catch (e: Exception) {
            Log.e(TAG, "isYTChannel urlInit is not valid $url")
            return false
        }
    }

    override fun isPlaylist(url: String): Boolean {
        try { return Url(url).encodedPath.startsWith("/playlist")
        } catch (e: Exception) {
            Log.e(TAG, "isYTChannel urlInit is not valid $url")
            return false
        }
    }

    companion object {
        private const val TAG = "UTurnProvider"
    }
}
