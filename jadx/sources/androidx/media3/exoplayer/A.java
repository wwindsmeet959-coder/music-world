package androidx.media3.exoplayer;

import Z1.V;
import android.util.Pair;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6352g;

    public /* synthetic */ A(Object obj, Object obj2, Object obj3, int i4) {
        this.f6349d = i4;
        this.f6350e = obj;
        this.f6351f = obj2;
        this.f6352g = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.MediaPeriodQueue.a(androidx.media3.exoplayer.MediaPeriodQueue, Z1.V, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6349d) {
            case 0:
                ((MediaPeriodQueue) this.f6350e).lambda$notifyQueueUpdate$0((V) this.f6351f, (MediaSource.MediaPeriodId) this.f6352g);
                break;
            default:
                ((MediaSourceList.ForwardingEventListener) this.f6350e).lambda$onDrmSessionManagerError$8((Pair) this.f6351f, (Exception) this.f6352g);
                break;
        }
    }
}
