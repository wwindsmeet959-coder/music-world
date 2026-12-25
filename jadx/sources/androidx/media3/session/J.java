package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements MediaControllerImplBase.RemoteSessionTask, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6730g;

    public /* synthetic */ J(MediaControllerImplBase mediaControllerImplBase, boolean z3, int i4, int i5) {
        this.f6727d = i5;
        this.f6728e = mediaControllerImplBase;
        this.f6729f = z3;
        this.f6730g = i4;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        MediaController.Listener listener = (MediaController.Listener) obj;
        switch (this.f6727d) {
            case 1:
                this.f6728e.lambda$onSetMediaButtonPreferences$114(this.f6729f, this.f6730g, listener);
                break;
            default:
                this.f6728e.lambda$onSetCustomLayout$113(this.f6729f, this.f6730g, listener);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        this.f6728e.lambda$setDeviceMuted$65(this.f6729f, this.f6730g, iMediaSession, i4);
    }
}
