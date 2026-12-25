package F;

import G.C0075k;
import Q2.AbstractC0180y;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0813l;
import p077u0.InterfaceC0816o;
import p077u0.InterfaceC0822v;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends V.p implements InterfaceC0813l, InterfaceC0816o, InterfaceC0822v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p068s.i f986q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f987r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f988s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A.G f989t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0075k f990u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public F f991v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f992w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f994y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f993x = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p041l.y f995z = new p041l.y();

    public y(p068s.i iVar, boolean z3, float f4, A.G g4, C0075k c0075k) {
        this.f986q = iVar;
        this.f987r = z3;
        this.f988s = f4;
        this.f989t = g4;
        this.f990u = c0075k;
    }

    @Override // V.p
    public final void A0() {
        AbstractC0180y.q(w0(), null, null, new x(this, null), 3);
    }

    public abstract void I0(p068s.k kVar, long j4, float f4);

    public abstract void J0(p077u0.F f4);

    public final void K0(p068s.m mVar) {
        if (mVar instanceof p068s.k) {
            I0((p068s.k) mVar, this.f993x, this.f992w);
        } else if (mVar instanceof p068s.l) {
            L0(((p068s.l) mVar).f10592a);
        } else if (mVar instanceof p068s.j) {
            L0(((p068s.j) mVar).f10590a);
        }
    }

    public abstract void L0(p068s.k kVar);

    @Override // p077u0.InterfaceC0816o
    public final void d(p077u0.F f4) {
        f4.c();
        F f5 = this.f991v;
        if (f5 != null) {
            f5.b(f4, this.f992w, this.f989t.p());
        }
        J0(f4);
    }

    @Override // p077u0.InterfaceC0822v
    public final void v(long j4) {
        this.f994y = true;
        P0.b bVar = AbstractC0807f.v(this).f11143t;
        this.f993x = p3.d.R(j4);
        float f4 = this.f988s;
        this.f992w = Float.isNaN(f4) ? q.a(bVar, this.f987r, this.f993x) : bVar.E(f4);
        p041l.y yVar = this.f995z;
        Object[] objArr = yVar.f8812a;
        int i4 = yVar.f8813b;
        for (int i5 = 0; i5 < i4; i5++) {
            K0((p068s.m) objArr[i5]);
        }
        p067r2.k.F(yVar.f8812a, 0, yVar.f8813b);
        yVar.f8813b = 0;
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
