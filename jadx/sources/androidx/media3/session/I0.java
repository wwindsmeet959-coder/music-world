package androidx.media3.session;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements MediaSessionStub.ControllerPlayerTask, MediaSessionStub.MediaItemPlayerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaSessionStub f6724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6726f;

    public /* synthetic */ I0(MediaSessionStub mediaSessionStub, int i4, int i5) {
        this.f6724d = mediaSessionStub;
        this.f6725e = i4;
        this.f6726f = i5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        this.f6724d.lambda$removeMediaItems$43(this.f6725e, this.f6726f, playerWrapper, controllerInfo);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionStub.MediaItemPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        this.f6724d.lambda$replaceMediaItems$49(this.f6725e, this.f6726f, playerWrapper, controllerInfo, list);
    }
}
