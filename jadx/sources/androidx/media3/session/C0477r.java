package androidx.media3.session;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.session.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0477r implements MediaControllerImplBase.RemoteSessionTask, MediaSessionLegacyStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6928g;

    public /* synthetic */ C0477r(int i4, Object obj, Object obj2, boolean z3) {
        this.f6925d = i4;
        this.f6926e = obj;
        this.f6928g = obj2;
        this.f6927f = z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6925d) {
            case 0:
                ((MediaControllerImplBase) this.f6926e).lambda$setMediaItem$24((MediaItem) this.f6928g, this.f6927f, iMediaSession, i4);
                break;
            case 1:
                ((MediaControllerImplBase) this.f6926e).lambda$setAudioAttributes$67((AudioAttributes) this.f6928g, this.f6927f, iMediaSession, i4);
                break;
            default:
                ((MediaControllerImplBase) this.f6926e).lambda$setMediaItems$26((List) this.f6928g, this.f6927f, iMediaSession, i4);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f6926e).lambda$handleMediaRequest$25((MediaItem) this.f6928g, this.f6927f, controllerInfo);
    }
}
