package C;

/* JADX INFO: renamed from: C.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0022f extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0030n f482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f484g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0022f(InterfaceC0030n interfaceC0030n, boolean z3, boolean z4) {
        super(1);
        this.f482e = interfaceC0030n;
        this.f483f = z3;
        this.f484g = z4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        B0.i iVar = (B0.i) obj;
        long jA = this.f482e.a();
        iVar.g(E.f367c, new D(this.f483f ? p090y.O.f12351e : p090y.O.f12352f, jA, this.f484g ? 1 : 3, p000a.a.t0(jA)));
        return p064q2.y.f10150a;
    }
}
