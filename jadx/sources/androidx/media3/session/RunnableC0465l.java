package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0465l implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerHolder f6882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaController f6883f;

    public /* synthetic */ RunnableC0465l(MediaControllerHolder mediaControllerHolder, MediaController mediaController, int i4) {
        this.f6881d = i4;
        this.f6882e = mediaControllerHolder;
        this.f6883f = mediaController;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaController.Builder.a(androidx.media3.session.MediaControllerHolder, androidx.media3.session.MediaController):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaControllerHolder.j(androidx.media3.session.MediaControllerHolder, androidx.media3.session.MediaController):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6881d) {
            case 0:
                this.f6882e.setController(this.f6883f);
                break;
            default:
                this.f6882e.lambda$setController$0(this.f6883f);
                break;
        }
    }
}
