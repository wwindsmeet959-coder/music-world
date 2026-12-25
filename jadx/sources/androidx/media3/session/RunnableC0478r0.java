package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0478r0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6929d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6933h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0478r0(MediaNotificationManager mediaNotificationManager, MediaSession mediaSession, MediaNotification mediaNotification, boolean z3) {
        this.f6931f = mediaNotificationManager;
        this.f6932g = mediaSession;
        this.f6933h = mediaNotification;
        this.f6930e = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6929d) {
            case 0:
                ((MediaNotificationManager) this.f6931f).lambda$updateNotification$6((MediaSession) this.f6932g, (MediaNotification) this.f6933h, this.f6930e);
                break;
            default:
                ((MediaSessionLegacyStub.AnonymousClass1) this.f6931f).lambda$onSuccess$0((MediaSession.MediaItemsWithStartPosition) this.f6932g, this.f6930e, (MediaSession.ControllerInfo) this.f6933h);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0478r0(MediaSessionLegacyStub.AnonymousClass1 anonymousClass1, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition, boolean z3, MediaSession.ControllerInfo controllerInfo) {
        this.f6931f = anonymousClass1;
        this.f6932g = mediaItemsWithStartPosition;
        this.f6930e = z3;
        this.f6933h = controllerInfo;
    }
}
