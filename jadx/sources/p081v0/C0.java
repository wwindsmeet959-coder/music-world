package p081v0;

import D0.C0042a;
import I0.E;
import T2.I;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import p005b0.c;
import p009c0.AbstractC0502d;
import p009c0.AbstractC0514p;
import p009c0.C0516s;
import p009c0.D;
import p009c0.H;
import p009c0.M;
import p009c0.U;
import p009c0.r;
import p019f0.b;
import p057p.K;
import p069s0.A;
import p077u0.e0;

/* JADX INFO: loaded from: classes.dex */
public final class C0 implements e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0897t f11689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0042a f11690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f11691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11692g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public I f11696k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final InterfaceC0875h0 f11700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11701p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0902v0 f11693h = new C0902v0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0896s0 f11697l = new C0896s0(C.f11686h);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0516s f11698m = new C0516s();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f11699n = U.f7257b;

    public C0(C0897t c0897t, C0042a c0042a, K k4) {
        this.f11689d = c0897t;
        this.f11690e = c0042a;
        this.f11691f = k4;
        InterfaceC0875h0 a3 = Build.VERSION.SDK_INT >= 29 ? new A0() : new C0910z0(c0897t);
        a3.I();
        a3.w(false);
        this.f11700o = a3;
    }

    @Override // p077u0.e0
    public final void a(M m4) {
        K k4;
        int i4 = m4.f7211d | this.f11701p;
        int i5 = i4 & 4096;
        if (i5 != 0) {
            this.f11699n = m4.f7224q;
        }
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        boolean zC = interfaceC0875h0.C();
        C0902v0 c0902v0 = this.f11693h;
        boolean z3 = false;
        boolean z4 = zC && c0902v0.f12092g;
        if ((i4 & 1) != 0) {
            interfaceC0875h0.g(m4.f7212e);
        }
        if ((i4 & 2) != 0) {
            interfaceC0875h0.j(m4.f7213f);
        }
        if ((i4 & 4) != 0) {
            interfaceC0875h0.c(m4.f7214g);
        }
        if ((i4 & 8) != 0) {
            interfaceC0875h0.i(m4.f7215h);
        }
        if ((i4 & 16) != 0) {
            interfaceC0875h0.f(m4.f7216i);
        }
        if ((i4 & 32) != 0) {
            interfaceC0875h0.A(m4.f7217j);
        }
        if ((i4 & 64) != 0) {
            interfaceC0875h0.y(AbstractC0514p.F(m4.f7218k));
        }
        if ((i4 & 128) != 0) {
            interfaceC0875h0.H(AbstractC0514p.F(m4.f7219l));
        }
        if ((i4 & 1024) != 0) {
            interfaceC0875h0.e(m4.f7222o);
        }
        if ((i4 & 256) != 0) {
            interfaceC0875h0.o(m4.f7220m);
        }
        if ((i4 & 512) != 0) {
            interfaceC0875h0.b(m4.f7221n);
        }
        if ((i4 & 2048) != 0) {
            interfaceC0875h0.m(m4.f7223p);
        }
        if (i5 != 0) {
            interfaceC0875h0.v(U.a(this.f11699n) * interfaceC0875h0.k());
            interfaceC0875h0.z(U.b(this.f11699n) * interfaceC0875h0.d());
        }
        boolean z5 = m4.f7226s;
        E e4 = AbstractC0514p.f7286a;
        boolean z6 = z5 && m4.f7225r != e4;
        if ((i4 & 24576) != 0) {
            interfaceC0875h0.E(z6);
            interfaceC0875h0.w(m4.f7226s && m4.f7225r == e4);
        }
        if ((131072 & i4) != 0) {
            interfaceC0875h0.l(m4.f7231x);
        }
        if ((32768 & i4) != 0) {
            interfaceC0875h0.F(m4.f7227t);
        }
        boolean zC2 = this.f11693h.c(m4.f7232y, m4.f7214g, z6, m4.f7217j, m4.f7228u);
        if (c0902v0.f12091f) {
            interfaceC0875h0.G(c0902v0.b());
        }
        if (z6 && c0902v0.f12092g) {
            z3 = true;
        }
        C0897t c0897t = this.f11689d;
        if (z4 == z3 && (!z3 || !zC2)) {
            k1.f11948a.a(c0897t);
        } else if (!this.f11692g && !this.f11694i) {
            c0897t.invalidate();
            m(true);
        }
        if (!this.f11695j && interfaceC0875h0.K() > 0.0f && (k4 = this.f11691f) != null) {
            k4.a();
        }
        if ((i4 & 7963) != 0) {
            this.f11697l.c();
        }
        this.f11701p = m4.f7211d;
    }

    @Override // p077u0.e0
    public final long b(long j4, boolean z3) {
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        C0896s0 c0896s0 = this.f11697l;
        if (!z3) {
            return D.b(j4, c0896s0.b(interfaceC0875h0));
        }
        float[] fArrA = c0896s0.a(interfaceC0875h0);
        if (fArrA != null) {
            return D.b(j4, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // p077u0.e0
    public final void c(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        float fA = U.a(this.f11699n) * i4;
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        interfaceC0875h0.v(fA);
        interfaceC0875h0.z(U.b(this.f11699n) * i5);
        if (interfaceC0875h0.x(interfaceC0875h0.u(), interfaceC0875h0.t(), interfaceC0875h0.u() + i4, interfaceC0875h0.t() + i5)) {
            interfaceC0875h0.G(this.f11693h.b());
            if (!this.f11692g && !this.f11694i) {
                this.f11689d.invalidate();
                m(true);
            }
            this.f11697l.c();
        }
    }

    @Override // p077u0.e0
    public final void d(float[] fArr) {
        D.g(fArr, this.f11697l.b(this.f11700o));
    }

    @Override // p077u0.e0
    public final void e(r rVar, b bVar) {
        Canvas canvasA = AbstractC0502d.a(rVar);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        if (zIsHardwareAccelerated) {
            i();
            boolean z3 = interfaceC0875h0.K() > 0.0f;
            this.f11695j = z3;
            if (z3) {
                rVar.u();
            }
            interfaceC0875h0.s(canvasA);
            if (this.f11695j) {
                rVar.p();
                return;
            }
            return;
        }
        float fU = interfaceC0875h0.u();
        float fT = interfaceC0875h0.t();
        float fB = interfaceC0875h0.B();
        float fQ = interfaceC0875h0.q();
        if (interfaceC0875h0.a() < 1.0f) {
            I iG = this.f11696k;
            if (iG == null) {
                iG = AbstractC0514p.g();
                this.f11696k = iG;
            }
            iG.c(interfaceC0875h0.a());
            canvasA.saveLayer(fU, fT, fB, fQ, (Paint) iG.f3430b);
        } else {
            rVar.n();
        }
        rVar.j(fU, fT);
        rVar.t(this.f11697l.b(interfaceC0875h0));
        if (interfaceC0875h0.C() || interfaceC0875h0.r()) {
            this.f11693h.a(rVar);
        }
        C0042a c0042a = this.f11690e;
        if (c0042a != null) {
            c0042a.invoke(rVar, null);
        }
        rVar.l();
        m(false);
    }

    @Override // p077u0.e0
    public final void f(float[] fArr) {
        float[] fArrA = this.f11697l.a(this.f11700o);
        if (fArrA != null) {
            D.g(fArr, fArrA);
        }
    }

    @Override // p077u0.e0
    public final void g() {
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        if (interfaceC0875h0.n()) {
            interfaceC0875h0.h();
        }
        this.f11690e = null;
        this.f11691f = null;
        this.f11694i = true;
        m(false);
        C0897t c0897t = this.f11689d;
        c0897t.f12015B = true;
        c0897t.D(this);
    }

    @Override // p077u0.e0
    public final void h(long j4) {
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        int iU = interfaceC0875h0.u();
        int iT = interfaceC0875h0.t();
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        if (iU == i4 && iT == i5) {
            return;
        }
        if (iU != i4) {
            interfaceC0875h0.p(i4 - iU);
        }
        if (iT != i5) {
            interfaceC0875h0.D(i5 - iT);
        }
        k1.f11948a.a(this.f11689d);
        this.f11697l.c();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    @Override // p077u0.e0
    public final void i() {
        p009c0.I i4;
        boolean z3 = this.f11692g;
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        if (z3 || !interfaceC0875h0.n()) {
            if (interfaceC0875h0.C()) {
                C0902v0 c0902v0 = this.f11693h;
                if (c0902v0.f12092g) {
                    c0902v0.d();
                    i4 = c0902v0.f12090e;
                } else {
                    i4 = null;
                }
            } else {
                i4 = null;
            }
            C0042a c0042a = this.f11690e;
            if (c0042a != null) {
                interfaceC0875h0.L(this.f11698m, i4, new A(9, c0042a));
            }
            m(false);
        }
    }

    @Override // p077u0.e0
    public final void invalidate() {
        if (this.f11692g || this.f11694i) {
            return;
        }
        this.f11689d.invalidate();
        m(true);
    }

    @Override // p077u0.e0
    public final void j(C0042a c0042a, K k4) {
        m(false);
        this.f11694i = false;
        this.f11695j = false;
        this.f11699n = U.f7257b;
        this.f11690e = c0042a;
        this.f11691f = k4;
    }

    @Override // p077u0.e0
    public final void k(p005b0.b bVar, boolean z3) {
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        C0896s0 c0896s0 = this.f11697l;
        if (!z3) {
            D.c(c0896s0.b(interfaceC0875h0), bVar);
            return;
        }
        float[] fArrA = c0896s0.a(interfaceC0875h0);
        if (fArrA != null) {
            D.c(fArrA, bVar);
            return;
        }
        bVar.f7056a = 0.0f;
        bVar.f7057b = 0.0f;
        bVar.f7058c = 0.0f;
        bVar.f7059d = 0.0f;
    }

    @Override // p077u0.e0
    public final boolean l(long j4) {
        H h4;
        float fD = c.d(j4);
        float fE = c.e(j4);
        InterfaceC0875h0 interfaceC0875h0 = this.f11700o;
        if (interfaceC0875h0.r()) {
            return 0.0f <= fD && fD < ((float) interfaceC0875h0.k()) && 0.0f <= fE && fE < ((float) interfaceC0875h0.d());
        }
        if (!interfaceC0875h0.C()) {
            return true;
        }
        C0902v0 c0902v0 = this.f11693h;
        if (c0902v0.f12098m && (h4 = c0902v0.f12088c) != null) {
            return K.o(h4, c.d(j4), c.e(j4), null, null);
        }
        return true;
    }

    public final void m(boolean z3) {
        if (z3 != this.f11692g) {
            this.f11692g = z3;
            this.f11689d.v(this, z3);
        }
    }
}
