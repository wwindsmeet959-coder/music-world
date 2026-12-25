package C;

import D0.C0048g;
import J0.C0148a;
import java.util.List;
import p090y.D0;
import p090y.J0;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0.G f408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J0 f409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g0 f410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0048g f412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J0.w f413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D0 f414i;

    public T(J0.w wVar, J0 j4, D0 d4, g0 g0Var) {
        C0048g c0048g = wVar.f2271a;
        D0.G g4 = d4 != null ? d4.f12288a : null;
        long j5 = wVar.f2272b;
        this.f406a = c0048g;
        this.f407b = j5;
        this.f408c = g4;
        this.f409d = j4;
        this.f410e = g0Var;
        this.f411f = j5;
        this.f412g = c0048g;
        this.f413h = wVar;
        this.f414i = d4;
    }

    public final List a(D2.c cVar) {
        if (!D0.I.b(this.f411f)) {
            return p067r2.m.u(new C0148a("", 0), new J0.v(D0.I.e(this.f411f), D0.I.e(this.f411f)));
        }
        J0.i iVar = (J0.i) cVar.invoke(this);
        if (iVar != null) {
            return p016e1.f.l(iVar);
        }
        return null;
    }

    public final Integer b() {
        D0.G g4 = this.f408c;
        if (g4 == null) {
            return null;
        }
        int iD = D0.I.d(this.f411f);
        J0 j4 = this.f409d;
        j4.a(iD);
        int iD2 = g4.d(g4.e(iD), true);
        j4.b(iD2);
        return Integer.valueOf(iD2);
    }

    public final Integer c() {
        D0.G g4 = this.f408c;
        if (g4 == null) {
            return null;
        }
        int iE = D0.I.e(this.f411f);
        J0 j4 = this.f409d;
        j4.a(iE);
        int iH = g4.h(g4.e(iE));
        j4.b(iH);
        return Integer.valueOf(iH);
    }

    public final Integer d() {
        int length;
        D0.G g4 = this.f408c;
        if (g4 == null) {
            return null;
        }
        int iQ = q();
        while (true) {
            C0048g c0048g = this.f406a;
            if (iQ < c0048g.f655a.length()) {
                int length2 = this.f412g.f655a.length() - 1;
                if (iQ <= length2) {
                    length2 = iQ;
                }
                long jK = g4.k(length2);
                int i4 = D0.I.f626c;
                int i5 = (int) (jK & 4294967295L);
                if (i5 > iQ) {
                    this.f409d.b(i5);
                    length = i5;
                    break;
                }
                iQ++;
            } else {
                length = c0048g.f655a.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int i4;
        D0.G g4 = this.f408c;
        if (g4 == null) {
            return null;
        }
        for (int iQ = q(); iQ > 0; iQ--) {
            int length = this.f412g.f655a.length() - 1;
            if (iQ <= length) {
                length = iQ;
            }
            long jK = g4.k(length);
            int i5 = D0.I.f626c;
            int i6 = (int) (jK >> 32);
            if (i6 < iQ) {
                this.f409d.b(i6);
                i4 = i6;
                return Integer.valueOf(i4);
            }
        }
        i4 = 0;
        return Integer.valueOf(i4);
    }

    public final boolean f() {
        D0.G g4 = this.f408c;
        return (g4 != null ? g4.i(q()) : null) != O0.f.f2693e;
    }

    public final int g(D0.G g4, int i4) {
        int iQ = q();
        g0 g0Var = this.f410e;
        if (g0Var.f492a == null) {
            g0Var.f492a = Float.valueOf(g4.c(iQ).f7062a);
        }
        int iE = g4.e(iQ) + i4;
        if (iE < 0) {
            return 0;
        }
        D0.n nVar = g4.f616b;
        if (iE >= nVar.f682f) {
            return this.f412g.f655a.length();
        }
        float fB = nVar.b(iE) - 1;
        Float f4 = g0Var.f492a;
        E2.l.b(f4);
        float fFloatValue = f4.floatValue();
        if ((f() && fFloatValue >= g4.g(iE)) || (!f() && fFloatValue <= g4.f(iE))) {
            return g4.d(iE, true);
        }
        int iE2 = nVar.e(p000a.a.P(f4.floatValue(), fB));
        this.f409d.b(iE2);
        return iE2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final int h(D0 d4, int i4) {
        p005b0.d dVarU;
        p069s0.r rVar = d4.f12289b;
        if (rVar == null) {
            dVarU = p005b0.d.f7061e;
        } else {
            p069s0.r rVar2 = d4.f12290c;
            dVarU = rVar2 != null ? rVar2.u(rVar, true) : null;
            if (dVarU == null) {
                dVarU = p005b0.d.f7061e;
            }
        }
        long j4 = this.f413h.f2272b;
        int i5 = D0.I.f626c;
        int i6 = (int) (j4 & 4294967295L);
        J0 j5 = this.f409d;
        j5.a(i6);
        D0.G g4 = d4.f12288a;
        p005b0.d dVarC = g4.c(i6);
        int iE = g4.f616b.e(p000a.a.P(dVarC.f7062a, (p005b0.f.b(p3.d.m(dVarU.c(), dVarU.b())) * i4) + dVarC.f7063b));
        j5.b(iE);
        return iE;
    }

    public final void i() {
        C0048g c0048g = this.f412g;
        g0 g0Var = this.f410e;
        g0Var.f492a = null;
        if (c0048g.f655a.length() > 0) {
            if (f()) {
                g0Var.f492a = null;
                if (c0048g.f655a.length() > 0) {
                    String str = c0048g.f655a;
                    long j4 = this.f411f;
                    int i4 = D0.I.f626c;
                    int iS = p090y.X.s((int) (j4 & 4294967295L), str);
                    if (iS != -1) {
                        p(iS, iS);
                        return;
                    }
                    return;
                }
                return;
            }
            g0Var.f492a = null;
            if (c0048g.f655a.length() > 0) {
                String str2 = c0048g.f655a;
                long j5 = this.f411f;
                int i5 = D0.I.f626c;
                int iP = p090y.X.p((int) (j5 & 4294967295L), str2);
                if (iP != -1) {
                    p(iP, iP);
                }
            }
        }
    }

    public final void j() {
        this.f410e.f492a = null;
        C0048g c0048g = this.f412g;
        if (c0048g.f655a.length() > 0) {
            int iD = D0.I.d(this.f411f);
            String str = c0048g.f655a;
            int iQ = p090y.X.q(str, iD);
            if (iQ == D0.I.d(this.f411f) && iQ != str.length()) {
                iQ = p090y.X.q(str, iQ + 1);
            }
            p(iQ, iQ);
        }
    }

    public final void k() {
        this.f410e.f492a = null;
        C0048g c0048g = this.f412g;
        if (c0048g.f655a.length() > 0) {
            int iE = D0.I.e(this.f411f);
            String str = c0048g.f655a;
            int iR = p090y.X.r(str, iE);
            if (iR == D0.I.e(this.f411f) && iR != 0) {
                iR = p090y.X.r(str, iR - 1);
            }
            p(iR, iR);
        }
    }

    public final void l() {
        C0048g c0048g = this.f412g;
        g0 g0Var = this.f410e;
        g0Var.f492a = null;
        if (c0048g.f655a.length() > 0) {
            if (f()) {
                g0Var.f492a = null;
                if (c0048g.f655a.length() > 0) {
                    String str = c0048g.f655a;
                    long j4 = this.f411f;
                    int i4 = D0.I.f626c;
                    int iP = p090y.X.p((int) (j4 & 4294967295L), str);
                    if (iP != -1) {
                        p(iP, iP);
                        return;
                    }
                    return;
                }
                return;
            }
            g0Var.f492a = null;
            if (c0048g.f655a.length() > 0) {
                String str2 = c0048g.f655a;
                long j5 = this.f411f;
                int i5 = D0.I.f626c;
                int iS = p090y.X.s((int) (j5 & 4294967295L), str2);
                if (iS != -1) {
                    p(iS, iS);
                }
            }
        }
    }

    public final void m() {
        Integer numB;
        this.f410e.f492a = null;
        if (this.f412g.f655a.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        p(iIntValue, iIntValue);
    }

    public final void n() {
        Integer numC;
        this.f410e.f492a = null;
        if (this.f412g.f655a.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        p(iIntValue, iIntValue);
    }

    public final void o() {
        if (this.f412g.f655a.length() > 0) {
            int i4 = D0.I.f626c;
            this.f411f = p046m0.d.p((int) (this.f407b >> 32), (int) (this.f411f & 4294967295L));
        }
    }

    public final void p(int i4, int i5) {
        this.f411f = p046m0.d.p(i4, i5);
    }

    public final int q() {
        long j4 = this.f411f;
        int i4 = D0.I.f626c;
        int i5 = (int) (j4 & 4294967295L);
        this.f409d.a(i5);
        return i5;
    }
}
