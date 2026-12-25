package p090y;

import D0.G;
import p000a.a;
import p005b0.c;
import p005b0.d;
import p069s0.r;

/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f12288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f12289b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f12290c;

    public D0(G g4, r rVar) {
        this.f12288a = g4;
        this.f12290c = rVar;
    }

    public final long a(long j4) {
        d dVarU;
        r rVar = this.f12289b;
        d dVar = d.f7061e;
        if (rVar != null) {
            if (rVar.U()) {
                r rVar2 = this.f12290c;
                dVarU = rVar2 != null ? rVar2.u(rVar, true) : null;
            } else {
                dVarU = dVar;
            }
            if (dVarU != null) {
                dVar = dVarU;
            }
        }
        float fD = c.d(j4);
        float fD2 = dVar.f7062a;
        if (fD >= fD2) {
            float fD3 = c.d(j4);
            fD2 = dVar.f7064c;
            if (fD3 <= fD2) {
                fD2 = c.d(j4);
            }
        }
        float fE = c.e(j4);
        float fE2 = dVar.f7063b;
        if (fE >= fE2) {
            float fE3 = c.e(j4);
            fE2 = dVar.f7065d;
            if (fE3 <= fE2) {
                fE2 = c.e(j4);
            }
        }
        return a.P(fD2, fE2);
    }

    public final int b(long j4, boolean z3) {
        if (z3) {
            j4 = a(j4);
        }
        return this.f12288a.f616b.e(d(j4));
    }

    public final boolean c(long j4) {
        long jD = d(a(j4));
        float fE = c.e(jD);
        G g4 = this.f12288a;
        int iC = g4.f616b.c(fE);
        return c.d(jD) >= g4.f(iC) && c.d(jD) <= g4.g(iC);
    }

    public final long d(long j4) {
        r rVar;
        r rVar2 = this.f12289b;
        if (rVar2 == null) {
            return j4;
        }
        if (!rVar2.U()) {
            rVar2 = null;
        }
        if (rVar2 == null || (rVar = this.f12290c) == null) {
            return j4;
        }
        r rVar3 = rVar.U() ? rVar : null;
        return rVar3 == null ? j4 : rVar2.h(rVar3, j4);
    }

    public final long e(long j4) {
        r rVar;
        r rVar2 = this.f12289b;
        if (rVar2 == null) {
            return j4;
        }
        if (!rVar2.U()) {
            rVar2 = null;
        }
        if (rVar2 == null || (rVar = this.f12290c) == null) {
            return j4;
        }
        r rVar3 = rVar.U() ? rVar : null;
        return rVar3 == null ? j4 : rVar3.h(rVar2, j4);
    }
}
