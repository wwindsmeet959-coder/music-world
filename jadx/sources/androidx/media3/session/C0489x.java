package androidx.media3.session;

import java.util.List;

/* JADX INFO: renamed from: androidx.media3.session.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0489x implements MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f6964f;

    public /* synthetic */ C0489x(int i4, List list, MediaControllerImplBase mediaControllerImplBase) {
        this.f6962d = i4;
        this.f6963e = mediaControllerImplBase;
        this.f6964f = list;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6962d) {
            case 0:
                this.f6963e.lambda$addMediaItems$32(this.f6964f, iMediaSession, i4);
                break;
            default:
                this.f6963e.lambda$setMediaItems$25(this.f6964f, iMediaSession, i4);
                break;
        }
    }
}
