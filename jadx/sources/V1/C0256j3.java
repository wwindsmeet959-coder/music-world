package V1;

/* JADX INFO: renamed from: V1.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0256j3 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4675f;

    public /* synthetic */ C0256j3(S2 s3, int i4, int i5) {
        this.f4673d = i5;
        this.f4674e = s3;
        this.f4675f = i4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4673d) {
            case 0:
                this.f4674e.H(this.f4675f);
                break;
            case 1:
                int i4 = this.f4675f;
                this.f4674e.O(i4, i4 - 1);
                break;
            case 2:
                int i5 = this.f4675f;
                this.f4674e.O(i5, i5 + 1);
                break;
            default:
                this.f4674e.H(this.f4675f);
                break;
        }
        return p064q2.y.f10150a;
    }
}
