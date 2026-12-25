package V1;

/* JADX INFO: renamed from: V1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0331z implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f5066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ T2 f5067f;

    public /* synthetic */ C0331z(S2 s3, T2 t4, int i4) {
        this.f5065d = i4;
        this.f5066e = s3;
        this.f5067f = t4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f5065d) {
            case 0:
                this.f5066e.w(this.f5067f);
                break;
            default:
                S2 s3 = this.f5066e;
                s3.k();
                s3.w(this.f5067f);
                break;
        }
        return p064q2.y.f10150a;
    }
}
