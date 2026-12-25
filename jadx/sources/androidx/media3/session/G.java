package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G implements MediaControllerImplBase.RemoteSessionTask, MediaSessionLegacyStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f6710f;

    public /* synthetic */ G(Object obj, float f4, int i4) {
        this.f6708d = i4;
        this.f6709e = obj;
        this.f6710f = f4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6708d) {
            case 0:
                ((MediaControllerImplBase) this.f6709e).lambda$setPlaybackSpeed$17(this.f6710f, iMediaSession, i4);
                break;
            default:
                ((MediaControllerImplBase) this.f6709e).lambda$setVolume$49(this.f6710f, iMediaSession, i4);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f6709e).lambda$onSetPlaybackSpeed$12(this.f6710f, controllerInfo);
    }
}
