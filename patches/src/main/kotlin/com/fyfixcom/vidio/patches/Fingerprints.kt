package com.fyfixcom.vidio.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string

/**
 * MediaItemCreator.setupAds(MediaItem.Builder, Ad) — the single choke point where
 * an ad tag URL gets attached to a player media item (pre-roll / mid-roll / live).
 * Identified by the log line it writes right before attaching the ads configuration.
 */
object SetupAdsFingerprint : Fingerprint(
    definingClass = "Lcom/kmklabs/vidioplayer/internal/MediaItemCreator;",
    name = "setupAds",
    returnType = "Lceb${'$'}b;",
    parameters = listOf("Lceb${'$'}b;", "Lcom/kmklabs/vidioplayer/api/Ad;"),
    filters = listOf(
        string("Setting up Ads for media item"),
    ),
)

/**
 * com.google.android.gms.ads.AdView.loadAd(AdRequest) (obfuscated as `g`) —
 * the banner load entry every AdMob banner in the app funnels through
 * (BannerAdView, SideAdManager, overlay ads). Delegates to the internal
 * AdViewDelegate (`l0.j`).
 */
object AdViewLoadFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/c;",
    name = "g",
    returnType = "V",
    parameters = listOf("Lha;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/google/android/gms/ads/internal/client/l0;",
            name = "j",
        ),
    ),
)

/**
 * AdManagerAdView.loadAd(AdManagerAdRequest) (obfuscated as `m`) —
 * the Google Ad Manager banner load entry. Delegates to `l0.o`.
 */
object AdManagerAdViewLoadFingerprint : Fingerprint(
    definingClass = "Lcom/google/android/gms/ads/admanager/AdManagerAdView;",
    name = "m",
    returnType = "V",
    parameters = listOf("Lw50;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/google/android/gms/ads/internal/client/l0;",
            name = "o",
        ),
    ),
)

/**
 * The suspend function that loads the below-player native ad
 * (AdLoader.Builder → build → loadAd for a NativeAd). It is only called from
 * the below-player ad flow, so parking it means no native ad is ever requested.
 * Identified by the NativeAd type-descriptor string it passes around.
 */
object NativeAdLoadFingerprint : Fingerprint(
    definingClass = "Lv88;",
    name = "a",
    returnType = "Ljava/lang/Object;",
    parameters = listOf(
        "Ljava/lang/String;",
        "Ljava/util/List;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Li04;",
    ),
    filters = listOf(
        // AdLoader.Builder.build() — the point where the native AdLoader is constructed.
        methodCall(
            definingClass = "Lcom/google/android/gms/ads/b${'$'}a;",
            name = "a",
        ),
    ),
)

/**
 * cce.a() — shows the "Rate us" bottom sheet after a successful payment
 * (bundle argument "condition.key" = "success_payment").
 */
object RatePopupAfterPaymentFingerprint : Fingerprint(
    definingClass = "Lcce;",
    name = "a",
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        string("success_payment"),
    ),
)

/**
 * MainActivity's rating prompt controller method A() — shows the same
 * "Rate us" bottom sheet on the home screen when its condition flag allows it.
 */
object MainActivityRatePromptFingerprint : Fingerprint(
    definingClass = "Lcom/vidio/android/v4/main/j;",
    name = "A",
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        string("condition.key"),
    ),
)
