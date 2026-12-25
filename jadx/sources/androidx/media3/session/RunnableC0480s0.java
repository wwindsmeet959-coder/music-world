package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.session.legacy.MediaSessionManager;

/* JADX INFO: renamed from: androidx.media3.session.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0480s0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f6941i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0480s0(MediaSessionImpl.AnonymousClass1 anonymousClass1, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition, boolean z3, MediaSession.ControllerInfo controllerInfo, Player.Commands commands) {
        this.f6936d = 1;
        this.f6938f = anonymousClass1;
        this.f6939g = mediaItemsWithStartPosition;
        this.f6937e = z3;
        this.f6940h = controllerInfo;
        this.f6941i = commands;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f6936d) {
            case 0:
                P p4 = (P) this.f6941i;
                ((MediaNotificationManager) this.f6938f).lambda$updateNotification$7((MediaSession) this.f6939g, (Z1.Y) this.f6940h, p4, this.f6937e);
                break;
            case 1:
                ((MediaSessionImpl.AnonymousClass1) this.f6938f).lambda$onSuccess$0((MediaSession.MediaItemsWithStartPosition) this.f6939g, this.f6937e, (MediaSession.ControllerInfo) this.f6940h, (Player.Commands) this.f6941i);
                break;
            default:
                ConnectionRequest connectionRequest = (ConnectionRequest) this.f6941i;
                ((MediaSessionService.MediaSessionServiceStub) this.f6938f).lambda$connect$0((IMediaController) this.f6939g, (MediaSessionManager.RemoteUserInfo) this.f6940h, connectionRequest, this.f6937e);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0480s0(Object obj, Object obj2, Object obj3, Object obj4, boolean z3, int i4) {
        this.f6936d = i4;
        this.f6938f = obj;
        this.f6939g = obj2;
        this.f6940h = obj3;
        this.f6941i = obj4;
        this.f6937e = z3;
    }
}
