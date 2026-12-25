package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlayerWrapper.AnonymousClass1 f6799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6801g;

    public /* synthetic */ V0(PlayerWrapper.AnonymousClass1 anonymousClass1, int i4, int i5, int i6) {
        this.f6798d = i6;
        this.f6799e = anonymousClass1;
        this.f6800f = i4;
        this.f6801g = i5;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.PlayerWrapper.1.a(androidx.media3.session.PlayerWrapper$1, int, int):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6798d) {
            case 0:
                this.f6799e.lambda$onSetVolumeTo$0(this.f6800f, this.f6801g);
                break;
            default:
                this.f6799e.lambda$onAdjustVolume$1(this.f6800f, this.f6801g);
                break;
        }
    }
}
