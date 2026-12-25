package androidx.media3.session;

import android.view.Surface;

/* JADX INFO: renamed from: androidx.media3.session.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0491y implements MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f6970f;

    public /* synthetic */ C0491y(MediaControllerImplBase mediaControllerImplBase, Surface surface, int i4) {
        this.f6968d = i4;
        this.f6969e = mediaControllerImplBase;
        this.f6970f = surface;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6968d) {
            case 0:
                this.f6969e.lambda$setVideoSurface$70(this.f6970f, iMediaSession, i4);
                break;
            default:
                this.f6969e.lambda$setVideoSurfaceHolder$71(this.f6970f, iMediaSession, i4);
                break;
        }
    }
}
