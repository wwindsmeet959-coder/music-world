package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.extractor.Extractor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements ListenerSet.Event, Y1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6614d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.ExoPlayer.Builder.<init>(android.content.Context, Y1.j, Y1.j):void, androidx.media3.exoplayer.ExoPlayerImpl.release():void, androidx.media3.exoplayer.MediaExtractorCompat.selectExtractor(androidx.media3.extractor.ExtractorInput):androidx.media3.extractor.Extractor] */
    public /* synthetic */ t(int i4) {
        this.f6614d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.MediaExtractorCompat.a(androidx.media3.extractor.Extractor):java.lang.String */
    @Override // Y1.d
    public Object apply(Object obj) {
        switch (this.f6614d) {
            case 1:
                return new DefaultAnalyticsCollector((Clock) obj);
            default:
                return MediaExtractorCompat.lambda$selectExtractor$0((Extractor) obj);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ExoPlayerImpl.lambda$release$5((Player.Listener) obj);
    }
}
