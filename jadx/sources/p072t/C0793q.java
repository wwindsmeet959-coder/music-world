package p072t;

import E2.l;
import P0.a;
import V.d;
import java.util.List;
import p067r2.u;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.J;
import p069s0.Q;

/* JADX INFO: renamed from: t.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0793q implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10922b;

    public C0793q(d dVar, boolean z3) {
        this.f10921a = dVar;
        this.f10922b = z3;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        boolean zIsEmpty = list.isEmpty();
        u uVar = u.f10571d;
        if (zIsEmpty) {
            return j4.R(a.j(j5), a.i(j5), uVar, C0788l.f10875g);
        }
        long jA = this.f10922b ? j5 : a.a(j5, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            G g4 = (G) list.get(0);
            boolean z3 = g4.j() instanceof C0787k;
            Q qC = g4.c(jA);
            int iMax = Math.max(a.j(j5), qC.f10624d);
            int iMax2 = Math.max(a.i(j5), qC.f10625e);
            return j4.R(iMax, iMax2, uVar, new C0791o(qC, g4, j4, iMax, iMax2, this));
        }
        Q[] qArr = new Q[list.size()];
        E2.u uVar2 = new E2.u();
        uVar2.f879d = a.j(j5);
        E2.u uVar3 = new E2.u();
        uVar3.f879d = a.i(j5);
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            G g5 = (G) list.get(i4);
            boolean z4 = g5.j() instanceof C0787k;
            Q qC2 = g5.c(jA);
            qArr[i4] = qC2;
            uVar2.f879d = Math.max(uVar2.f879d, qC2.f10624d);
            uVar3.f879d = Math.max(uVar3.f879d, qC2.f10625e);
        }
        return j4.R(uVar2.f879d, uVar3.f879d, uVar, new C0792p(qArr, list, j4, uVar2, uVar3, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0793q)) {
            return false;
        }
        C0793q c0793q = (C0793q) obj;
        return l.a(this.f10921a, c0793q.f10921a) && this.f10922b == c0793q.f10922b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10922b) + (this.f10921a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f10921a + ", propagateMinConstraints=" + this.f10922b + ')';
    }
}
