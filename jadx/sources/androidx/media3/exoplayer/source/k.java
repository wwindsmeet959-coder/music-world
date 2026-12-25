package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.SeekMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6598f;

    public /* synthetic */ k(Object obj, Object obj2, int i4) {
        this.f6596d = i4;
        this.f6597e = obj;
        this.f6598f = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.MediaSourceEventListener.EventDispatcher.a(androidx.media3.common.util.Consumer, androidx.media3.exoplayer.source.MediaSourceEventListener):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6596d) {
            case 0:
                ((ProgressiveMediaPeriod) this.f6597e).lambda$seekMap$1((SeekMap) this.f6598f);
                break;
            default:
                ((Consumer) this.f6597e).accept((MediaSourceEventListener) this.f6598f);
                break;
        }
    }
}
