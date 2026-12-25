package androidx.media3.exoplayer.source.ads;

import Z1.AbstractC0341c0;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6572g;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i4) {
        this.f6569d = i4;
        this.f6570e = obj;
        this.f6571f = obj2;
        this.f6572g = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.a(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource, Z1.c0, androidx.media3.common.Timeline):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6569d) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.f6570e).lambda$onPrepareError$1((MediaSource.MediaPeriodId) this.f6571f, (IOException) this.f6572g);
                break;
            default:
                ((ServerSideAdInsertionMediaSource) this.f6570e).lambda$setAdPlaybackStates$0((AbstractC0341c0) this.f6571f, (Timeline) this.f6572g);
                break;
        }
    }
}
