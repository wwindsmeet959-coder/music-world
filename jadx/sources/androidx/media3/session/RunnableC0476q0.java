package androidx.media3.session;

import java.util.List;

/* JADX INFO: renamed from: androidx.media3.session.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0476q0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6924h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0476q0(int i4, int i5, Object obj, Object obj2, Object obj3) {
        this.f6920d = i5;
        this.f6922f = obj;
        this.f6921e = i4;
        this.f6923g = obj2;
        this.f6924h = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6920d) {
            case 0:
                ((MediaNotificationManager) this.f6922f).lambda$updateNotification$4(this.f6921e, (MediaSession) this.f6923g, (MediaNotification) this.f6924h);
                break;
            case 1:
                ((MediaSessionLegacyStub.AnonymousClass2) this.f6922f).lambda$onSuccess$0(this.f6921e, (List) this.f6923g, (MediaSession.ControllerInfo) this.f6924h);
                break;
            default:
                ((MediaSessionStub.SessionTask) this.f6922f).run((MediaSessionImpl) this.f6923g, (MediaSession.ControllerInfo) this.f6924h, this.f6921e);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0476q0(MediaSessionStub.SessionTask sessionTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        this.f6920d = 2;
        this.f6922f = sessionTask;
        this.f6923g = mediaSessionImpl;
        this.f6924h = controllerInfo;
        this.f6921e = i4;
    }
}
