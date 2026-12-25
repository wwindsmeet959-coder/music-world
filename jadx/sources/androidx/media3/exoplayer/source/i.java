package androidx.media3.exoplayer.source;

import android.os.Bundle;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.Extractor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Y1.d, Consumer, ProgressiveMediaExtractor.Factory {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6593d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.source.BundledExtractorsAdapter.init(androidx.media3.common.DataReader, android.net.Uri, java.util.Map<java.lang.String, java.util.List<java.lang.String>>, long, long, androidx.media3.extractor.ExtractorOutput):void, androidx.media3.exoplayer.source.MediaParserExtractorAdapter.<clinit>():void, androidx.media3.exoplayer.source.MergingMediaPeriod.selectTracks(androidx.media3.exoplayer.trackselection.ExoTrackSelection[], boolean[], androidx.media3.exoplayer.source.SampleStream[], boolean[], long):long, androidx.media3.exoplayer.source.SampleQueue.<init>(androidx.media3.exoplayer.upstream.Allocator, androidx.media3.exoplayer.drm.DrmSessionManager, androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher):void, androidx.media3.exoplayer.source.SpannedData.<init>():void, androidx.media3.exoplayer.source.TrackGroupArray.fromBundle(android.os.Bundle):androidx.media3.exoplayer.source.TrackGroupArray, androidx.media3.exoplayer.source.TrackGroupArray.getTrackTypes():Z1.Y, androidx.media3.exoplayer.source.TrackGroupArray.toBundle():android.os.Bundle] */
    public /* synthetic */ i(int i4) {
        this.f6593d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.SampleQueue.a(androidx.media3.exoplayer.source.SampleQueue$SharedSampleMetadata):void */
    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6593d) {
            case 1:
                SampleQueue.lambda$new$0((SampleQueue.SharedSampleMetadata) obj);
                break;
            default:
                SpannedData.lambda$new$0(obj);
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.BundledExtractorsAdapter.a(androidx.media3.extractor.Extractor):java.lang.String */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.MergingMediaPeriod.a(androidx.media3.exoplayer.source.MediaPeriod):java.util.List */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.TrackGroupArray.a(androidx.media3.common.TrackGroup):java.lang.Integer */
    @Override // Y1.d
    public Object apply(Object obj) {
        switch (this.f6593d) {
            case 0:
                return MergingMediaPeriod.lambda$selectTracks$0((MediaPeriod) obj);
            case 1:
            case 2:
            case 4:
            default:
                return TrackGroup.fromBundle((Bundle) obj);
            case 3:
                return BundledExtractorsAdapter.lambda$init$0((Extractor) obj);
            case 5:
                return TrackGroupArray.lambda$getTrackTypes$0((TrackGroup) obj);
            case 6:
                return ((TrackGroup) obj).toBundle();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.MediaParserExtractorAdapter.a(androidx.media3.exoplayer.analytics.PlayerId):androidx.media3.exoplayer.source.ProgressiveMediaExtractor */
    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
    public ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId playerId) {
        return MediaParserExtractorAdapter.lambda$static$0(playerId);
    }
}
