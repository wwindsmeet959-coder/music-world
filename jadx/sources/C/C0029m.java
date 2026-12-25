package C;

/* JADX INFO: renamed from: C.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0029m implements S0.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.d f510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0030n f511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f512c = 0;

    public C0029m(V.d dVar, InterfaceC0030n interfaceC0030n) {
        this.f510a = dVar;
        this.f511b = interfaceC0030n;
    }

    @Override // S0.w
    public final long a(P0.i iVar, long j4, P0.k kVar, long j5) {
        long jA = this.f511b.a();
        if (!p000a.a.t0(jA)) {
            jA = this.f512c;
        }
        this.f512c = jA;
        return P0.h.c(P0.h.c(android.support.v4.media.session.b.d(iVar.f2766a, iVar.f2767b), android.support.v4.media.session.b.X(jA)), this.f510a.a(j5, 0L, kVar));
    }
}
