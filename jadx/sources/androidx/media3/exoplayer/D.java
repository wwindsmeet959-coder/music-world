package androidx.media3.exoplayer;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f6359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Pair f6360f;

    public /* synthetic */ D(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, int i4) {
        this.f6358d = i4;
        this.f6359e = forwardingEventListener;
        this.f6360f = pair;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.MediaSourceList.ForwardingEventListener.e(androidx.media3.exoplayer.MediaSourceList$ForwardingEventListener, android.util.Pair):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6358d) {
            case 0:
                this.f6359e.lambda$onDrmKeysLoaded$7(this.f6360f);
                break;
            case 1:
                this.f6359e.lambda$onDrmKeysRemoved$10(this.f6360f);
                break;
            case 2:
                this.f6359e.lambda$onDrmKeysRestored$9(this.f6360f);
                break;
            default:
                this.f6359e.lambda$onDrmSessionReleased$11(this.f6360f);
                break;
        }
    }
}
