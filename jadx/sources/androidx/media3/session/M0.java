package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSession.ControllerInfo f6751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6752f;

    public /* synthetic */ M0(MediaSession.ControllerInfo controllerInfo, int i4, int i5) {
        this.f6750d = i5;
        this.f6751e = controllerInfo;
        this.f6752f = i4;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        com.google.common.util.concurrent.A a3 = (com.google.common.util.concurrent.A) obj;
        switch (this.f6750d) {
            case 0:
                MediaSessionStub.lambda$sendLibraryResultWhenReady$10(this.f6751e, this.f6752f, a3);
                break;
            default:
                MediaSessionStub.lambda$sendSessionResultWhenReady$2(this.f6751e, this.f6752f, a3);
                break;
        }
    }
}
