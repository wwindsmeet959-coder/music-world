package p057p;

import A.J;
import E1.b;
import J.C0103d;
import J.C0116j0;
import J.W;
import P0.o;
import V.n;
import V.q;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import p000a.a;
import p005b0.c;
import p005b0.f;
import p009c0.AbstractC0514p;
import p054o0.r;
import p054o0.w;
import p064q2.y;
import p065r.C0740u0;
import p065r.C0744w0;
import p3.d;

/* JADX INFO: renamed from: p.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0688n implements q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f9920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f9921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f9922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r f9926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f9927k;

    public C0688n(Context context, o0 o0Var) {
        G g4 = new G(context, AbstractC0514p.F(o0Var.f9932a));
        this.f9921e = g4;
        y yVar = y.f10150a;
        this.f9922f = C0103d.N(yVar, W.f1972f);
        this.f9923g = true;
        this.f9925i = 0L;
        this.f9927k = w.a(n.f3688a, yVar, new C0687m(this, null)).c(Build.VERSION.SDK_INT >= 31 ? new E(this, g4) : new E(this, g4, o0Var));
    }

    @Override // p057p.q0
    public final boolean a() {
        G g4 = this.f9921e;
        EdgeEffect edgeEffect = g4.f9766d;
        C0689o c0689o = C0689o.f9931a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0689o.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = g4.f9767e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0689o.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = g4.f9768f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c0689o.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = g4.f9769g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c0689o.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void b() {
        boolean zIsFinished;
        G g4 = this.f9921e;
        EdgeEffect edgeEffect = g4.f9766d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = g4.f9767e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = g4.f9768f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = g4.f9769g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            g();
        }
    }

    public final long c() {
        c cVar = this.f9920d;
        long jZ = cVar != null ? cVar.f7060a : d.z(this.f9925i);
        return a.P(c.d(jZ) / f.e(this.f9925i), c.e(jZ) / f.b(this.f9925i));
    }

    @Override // p057p.q0
    public final q d() {
        return this.f9927k;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    @Override // p057p.q0
    public final long e(long j4, int i4, J j5) {
        float fH;
        float fJ;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (f.f(this.f9925i)) {
            j5.getClass();
            C0744w0 c0744w0 = (C0744w0) j5.f46f;
            return new c(C0744w0.a(c0744w0, c0744w0.f10516h, j4, c0744w0.f10515g)).f7060a;
        }
        boolean z7 = this.f9924h;
        boolean z8 = true;
        G g4 = this.f9921e;
        if (!z7) {
            if (G.g(g4.f9768f)) {
                i(0L);
            }
            if (G.g(g4.f9769g)) {
                j(0L);
            }
            if (G.g(g4.f9766d)) {
                k(0L);
            }
            if (G.g(g4.f9767e)) {
                h(0L);
            }
            this.f9924h = true;
        }
        if (c.e(j4) == 0.0f) {
            fH = 0.0f;
        } else if (G.g(g4.f9766d)) {
            fH = k(j4);
            if (!G.g(g4.f9766d)) {
                g4.e().onRelease();
            }
        } else if (G.g(g4.f9767e)) {
            fH = h(j4);
            if (!G.g(g4.f9767e)) {
                g4.b().onRelease();
            }
        } else {
            fH = 0.0f;
        }
        if (c.d(j4) == 0.0f) {
            fJ = 0.0f;
        } else if (G.g(g4.f9768f)) {
            fJ = i(j4);
            if (!G.g(g4.f9768f)) {
                g4.c().onRelease();
            }
        } else if (G.g(g4.f9769g)) {
            fJ = j(j4);
            if (!G.g(g4.f9769g)) {
                g4.d().onRelease();
            }
        } else {
            fJ = 0.0f;
        }
        long jP = a.P(fJ, fH);
        if (!c.b(jP, 0L)) {
            g();
        }
        long jG = c.g(j4, jP);
        j5.getClass();
        C0744w0 c0744w1 = (C0744w0) j5.f46f;
        long j6 = new c(C0744w0.a(c0744w1, c0744w1.f10516h, jG, c0744w1.f10515g)).f7060a;
        long jG2 = c.g(jG, j6);
        if (i4 != 1) {
            z3 = false;
        } else {
            if (c.d(jG2) > 0.5f) {
                i(jG2);
            } else {
                if (c.d(jG2) < -0.5f) {
                    j(jG2);
                } else {
                    z5 = false;
                }
                if (c.e(jG2) > 0.5f) {
                    k(jG2);
                } else {
                    if (c.e(jG2) < -0.5f) {
                        h(jG2);
                    } else {
                        z6 = false;
                    }
                    if (!z5 || z6) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                z6 = true;
                if (z5) {
                }
                z3 = true;
            }
            z5 = true;
            if (c.e(jG2) > 0.5f) {
                k(jG2);
            } else {
                if (c.e(jG2) < -0.5f) {
                    h(jG2);
                } else {
                    z6 = false;
                }
                if (z5) {
                }
                z3 = true;
            }
            z6 = true;
            if (z5) {
            }
            z3 = true;
        }
        if (!G.f(g4.f9768f) || c.d(j4) >= 0.0f) {
            z4 = false;
        } else {
            EdgeEffect edgeEffectC = g4.c();
            float fD = c.d(j4);
            if (edgeEffectC instanceof Q) {
                Q q4 = (Q) edgeEffectC;
                float f4 = q4.f9796b + fD;
                q4.f9796b = f4;
                if (Math.abs(f4) > q4.f9795a) {
                    q4.onRelease();
                }
            } else {
                edgeEffectC.onRelease();
            }
            z4 = !G.f(g4.f9768f);
        }
        if (G.f(g4.f9769g) && c.d(j4) > 0.0f) {
            EdgeEffect edgeEffectD = g4.d();
            float fD2 = c.d(j4);
            if (edgeEffectD instanceof Q) {
                Q q5 = (Q) edgeEffectD;
                float f5 = q5.f9796b + fD2;
                q5.f9796b = f5;
                if (Math.abs(f5) > q5.f9795a) {
                    q5.onRelease();
                }
            } else {
                edgeEffectD.onRelease();
            }
            z4 = z4 || !G.f(g4.f9769g);
        }
        if (G.f(g4.f9766d) && c.e(j4) < 0.0f) {
            EdgeEffect edgeEffectE = g4.e();
            float fE = c.e(j4);
            if (edgeEffectE instanceof Q) {
                Q q6 = (Q) edgeEffectE;
                float f6 = q6.f9796b + fE;
                q6.f9796b = f6;
                if (Math.abs(f6) > q6.f9795a) {
                    q6.onRelease();
                }
            } else {
                edgeEffectE.onRelease();
            }
            z4 = z4 || !G.f(g4.f9766d);
        }
        if (G.f(g4.f9767e) && c.e(j4) > 0.0f) {
            EdgeEffect edgeEffectB = g4.b();
            float fE2 = c.e(j4);
            if (edgeEffectB instanceof Q) {
                Q q7 = (Q) edgeEffectB;
                float f7 = q7.f9796b + fE2;
                q7.f9796b = f7;
                if (Math.abs(f7) > q7.f9795a) {
                    q7.onRelease();
                }
            } else {
                edgeEffectB.onRelease();
            }
            z4 = z4 || !G.f(g4.f9767e);
        }
        if (!z4 && !z3) {
            z8 = false;
        }
        if (z8) {
            g();
        }
        return c.h(jP, j6);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:112:0x0212  */
    /* JADX WARN: Code duplicated, block: B:78:0x017a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6  */
    @Override // p057p.q0
    public final Object f(long j4, C0740u0 c0740u0, p079u2.d dVar) {
        C0685k c0685k;
        float fB;
        float fC;
        long jD;
        C0688n c0688n;
        long jD2;
        float fB2;
        G g4;
        EdgeEffect edgeEffectD;
        int i4;
        EdgeEffect edgeEffectB;
        int i5;
        EdgeEffect edgeEffectE;
        int iH;
        EdgeEffect edgeEffectC;
        int iH2;
        if (dVar instanceof C0685k) {
            c0685k = (C0685k) dVar;
            int i6 = c0685k.f9899h;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c0685k.f9899h = i6 - Integer.MIN_VALUE;
            } else {
                c0685k = new C0685k(this, (w2.c) dVar);
            }
        } else {
            c0685k = new C0685k(this, (w2.c) dVar);
        }
        Object objInvokeSuspend = c0685k.f9897f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i7 = c0685k.f9899h;
        y yVar = y.f10150a;
        if (i7 != 0) {
            if (i7 == 1) {
                p064q2.a.e(objInvokeSuspend);
            }
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jD = c0685k.f9896e;
            c0688n = c0685k.f9895d;
            p064q2.a.e(objInvokeSuspend);
            jD2 = o.d(jD, ((o) objInvokeSuspend).f2779a);
            c0688n.f9924h = false;
            fB2 = o.b(jD2);
            g4 = c0688n.f9921e;
            if (fB2 > 0.0f) {
                edgeEffectC = g4.c();
                iH2 = G2.a.H(o.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectC.isFinished()) {
                    edgeEffectC.onAbsorb(iH2);
                }
            } else if (o.b(jD2) < 0.0f) {
                edgeEffectD = g4.d();
                i4 = -G2.a.H(o.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD.isFinished()) {
                    edgeEffectD.onAbsorb(i4);
                }
            }
            if (o.c(jD2) > 0.0f) {
                edgeEffectE = g4.e();
                iH = G2.a.H(o.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectE.isFinished()) {
                    edgeEffectE.onAbsorb(iH);
                }
            } else if (o.c(jD2) < 0.0f) {
                edgeEffectB = g4.b();
                i5 = -G2.a.H(o.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB.isFinished()) {
                    edgeEffectB.onAbsorb(i5);
                }
            }
            if (jD2 != 0) {
                c0688n.g();
            }
            c0688n.b();
            return yVar;
        }
        p064q2.a.e(objInvokeSuspend);
        if (f.f(this.f9925i)) {
            c0685k.f9899h = 1;
            c0740u0.getClass();
            C0740u0 c0740u1 = new C0740u0(c0740u0.f10500g, c0685k);
            c0740u1.f10499f = j4;
            return c0740u1.invokeSuspend(yVar) == aVar ? aVar : yVar;
        }
        float fB3 = o.b(j4);
        G g5 = this.f9921e;
        if (fB3 > 0.0f && G.g(g5.f9768f)) {
            EdgeEffect edgeEffectC2 = g5.c();
            int iH3 = G2.a.H(o.b(j4));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectC2.isFinished()) {
                edgeEffectC2.onAbsorb(iH3);
            }
            fB = o.b(j4);
        } else if (o.b(j4) >= 0.0f || !G.g(g5.f9769g)) {
            fB = 0.0f;
        } else {
            EdgeEffect edgeEffectD2 = g5.d();
            int i8 = -G2.a.H(o.b(j4));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD2.isFinished()) {
                edgeEffectD2.onAbsorb(i8);
            }
            fB = o.b(j4);
        }
        if (o.c(j4) > 0.0f && G.g(g5.f9766d)) {
            EdgeEffect edgeEffectE2 = g5.e();
            int iH4 = G2.a.H(o.c(j4));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectE2.isFinished()) {
                edgeEffectE2.onAbsorb(iH4);
            }
            fC = o.c(j4);
        } else if (o.c(j4) >= 0.0f || !G.g(g5.f9767e)) {
            fC = 0.0f;
        } else {
            EdgeEffect edgeEffectB2 = g5.b();
            int i9 = -G2.a.H(o.c(j4));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB2.isFinished()) {
                edgeEffectB2.onAbsorb(i9);
            }
            fC = o.c(j4);
        }
        long jM = b.m(fB, fC);
        if (jM != 0) {
            g();
        }
        jD = o.d(j4, jM);
        c0685k.f9895d = this;
        c0685k.f9896e = jD;
        c0685k.f9899h = 2;
        c0740u0.getClass();
        C0740u0 c0740u2 = new C0740u0(c0740u0.f10500g, c0685k);
        c0740u2.f10499f = jD;
        objInvokeSuspend = c0740u2.invokeSuspend(yVar);
        if (objInvokeSuspend == aVar) {
            return aVar;
        }
        c0688n = this;
        jD2 = o.d(jD, ((o) objInvokeSuspend).f2779a);
        c0688n.f9924h = false;
        fB2 = o.b(jD2);
        g4 = c0688n.f9921e;
        if (fB2 > 0.0f) {
            edgeEffectC = g4.c();
            iH2 = G2.a.H(o.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectC.onAbsorb(iH2);
            } else {
                edgeEffectC.onAbsorb(iH2);
            }
        } else if (o.b(jD2) < 0.0f) {
            edgeEffectD = g4.d();
            i4 = -G2.a.H(o.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD.onAbsorb(i4);
            } else {
                edgeEffectD.onAbsorb(i4);
            }
        }
        if (o.c(jD2) > 0.0f) {
            edgeEffectE = g4.e();
            iH = G2.a.H(o.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectE.onAbsorb(iH);
            } else {
                edgeEffectE.onAbsorb(iH);
            }
        } else if (o.c(jD2) < 0.0f) {
            edgeEffectB = g4.b();
            i5 = -G2.a.H(o.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB.onAbsorb(i5);
            } else {
                edgeEffectB.onAbsorb(i5);
            }
        }
        if (jD2 != 0) {
            c0688n.g();
        }
        c0688n.b();
        return yVar;
    }

    public final void g() {
        if (this.f9923g) {
            this.f9922f.setValue(y.f10150a);
        }
    }

    public final float h(long j4) {
        float fD = c.d(c());
        float fE = c.e(j4) / f.b(this.f9925i);
        EdgeEffect edgeEffectB = this.f9921e.b();
        float fC = -fE;
        float f4 = 1 - fD;
        int i4 = Build.VERSION.SDK_INT;
        C0689o c0689o = C0689o.f9931a;
        if (i4 >= 31) {
            fC = c0689o.c(edgeEffectB, fC, f4);
        } else {
            edgeEffectB.onPull(fC, f4);
        }
        return (i4 >= 31 ? c0689o.b(edgeEffectB) : 0.0f) == 0.0f ? f.b(this.f9925i) * (-fC) : c.e(j4);
    }

    public final float i(long j4) {
        float fE = c.e(c());
        float fD = c.d(j4) / f.e(this.f9925i);
        EdgeEffect edgeEffectC = this.f9921e.c();
        float f4 = 1 - fE;
        int i4 = Build.VERSION.SDK_INT;
        C0689o c0689o = C0689o.f9931a;
        if (i4 >= 31) {
            fD = c0689o.c(edgeEffectC, fD, f4);
        } else {
            edgeEffectC.onPull(fD, f4);
        }
        return (i4 >= 31 ? c0689o.b(edgeEffectC) : 0.0f) == 0.0f ? f.e(this.f9925i) * fD : c.d(j4);
    }

    public final float j(long j4) {
        float fE = c.e(c());
        float fD = c.d(j4) / f.e(this.f9925i);
        EdgeEffect edgeEffectD = this.f9921e.d();
        float fC = -fD;
        int i4 = Build.VERSION.SDK_INT;
        C0689o c0689o = C0689o.f9931a;
        if (i4 >= 31) {
            fC = c0689o.c(edgeEffectD, fC, fE);
        } else {
            edgeEffectD.onPull(fC, fE);
        }
        return (i4 >= 31 ? c0689o.b(edgeEffectD) : 0.0f) == 0.0f ? f.e(this.f9925i) * (-fC) : c.d(j4);
    }

    public final float k(long j4) {
        float fD = c.d(c());
        float fE = c.e(j4) / f.b(this.f9925i);
        EdgeEffect edgeEffectE = this.f9921e.e();
        int i4 = Build.VERSION.SDK_INT;
        C0689o c0689o = C0689o.f9931a;
        if (i4 >= 31) {
            fE = c0689o.c(edgeEffectE, fE, fD);
        } else {
            edgeEffectE.onPull(fE, fD);
        }
        return (i4 >= 31 ? c0689o.b(edgeEffectE) : 0.0f) == 0.0f ? f.b(this.f9925i) * fE : c.e(j4);
    }

    public final void l(long j4) {
        boolean zA = f.a(this.f9925i, 0L);
        boolean zA2 = f.a(j4, this.f9925i);
        this.f9925i = j4;
        if (!zA2) {
            long jF = d.f(G2.a.H(f.e(j4)), G2.a.H(f.b(j4)));
            G g4 = this.f9921e;
            g4.f9765c = jF;
            EdgeEffect edgeEffect = g4.f9766d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jF >> 32), (int) (jF & 4294967295L));
            }
            EdgeEffect edgeEffect2 = g4.f9767e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jF >> 32), (int) (jF & 4294967295L));
            }
            EdgeEffect edgeEffect3 = g4.f9768f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jF & 4294967295L), (int) (jF >> 32));
            }
            EdgeEffect edgeEffect4 = g4.f9769g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jF & 4294967295L), (int) (jF >> 32));
            }
            EdgeEffect edgeEffect5 = g4.f9770h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jF >> 32), (int) (jF & 4294967295L));
            }
            EdgeEffect edgeEffect6 = g4.f9771i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jF >> 32), (int) (jF & 4294967295L));
            }
            EdgeEffect edgeEffect7 = g4.f9772j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jF & 4294967295L), (int) (jF >> 32));
            }
            EdgeEffect edgeEffect8 = g4.f9773k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jF & 4294967295L), (int) (jF >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        g();
        b();
    }
}
