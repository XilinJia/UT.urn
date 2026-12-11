package ac.stresa.uturn

import ac.mdiq.podcini.shared.PROVIDER_API_VERSION
import ac.mdiq.podcini.shared.ProviderAttrs
import ac.mdiq.podcini.sources.IFeedSearchProvider
import ac.mdiq.podcini.sources.IMediaSearchProvider
import ac.mdiq.podcini.sources.IPodciniGateway
import ac.mdiq.podcini.sources.Provider
import ac.roma.npeconnector.FeedSearcher
import ac.roma.npeconnector.FeedType
import ac.roma.npeconnector.MediaSearcher
import ac.roma.npeconnector.gatewayInit
import ac.stresa.uturn.potoken.PoTokenProviderImpl
import android.app.Service
import android.content.Intent
import android.os.IBinder

class GatewayService : Service() {
    private val searchProviderBinder = FeedSearcher("UT.urn", 0)
    private val mediaSearcherBinder = MediaSearcher("UT.urn", 0)
    private val uturnProviderBinder = UTurnProvider()
    private val gatewayBinder = object : IPodciniGateway.Stub() {
        override fun getAttributes(): ProviderAttrs {
            return ProviderAttrs(
                name = "UT.urn",
                apiVersion = PROVIDER_API_VERSION,
                feedType = FeedType.YouTube.name,
                hasVideo = true,
                hasMultiQualities = true,
                hasSeparateAVs = true,
                hasViewCount = true,
                hasLikeCount = true,
                hasTranscripts = true,
            )
        }
        override fun getSearchProvider(): IFeedSearchProvider {
            return searchProviderBinder
        }
        override fun getMediaSearcher(): IMediaSearchProvider {
            return mediaSearcherBinder
        }
        override fun getProvider(): Provider {
            return uturnProviderBinder
        }
    }
    override fun onCreate() {
        gatewayInit(PoTokenProviderImpl)
    }

    override fun onBind(intent: Intent): IBinder? {
//        Log.d("GatewayService", "onBind: ${intent.action}")
        return gatewayBinder
    }
}