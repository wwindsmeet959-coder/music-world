package C;

/* JADX INFO: renamed from: C.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0036u extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0031o f537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f538f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0036u(C0031o c0031o, int i4) {
        super(0);
        this.f537e = c0031o;
        this.f538f = i4;
    }

    @Override // D2.a
    public final Object a() {
        return Integer.valueOf(((D0.G) this.f537e.f517e).e(this.f538f));
    }
}
