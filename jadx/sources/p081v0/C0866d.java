package p081v0;

import B0.n;
import D0.G;
import E2.l;
import O0.f;

/* JADX INFO: renamed from: v0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0866d extends AbstractC0862b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0866d f11885e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f11886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f11887d;

    @Override // p081v0.AbstractC0862b
    public final int[] a(int i4) {
        int iC;
        if (c().length() <= 0 || i4 >= c().length()) {
            return null;
        }
        try {
            n nVar = this.f11887d;
            if (nVar == null) {
                l.i("node");
                throw null;
            }
            int iRound = Math.round(nVar.e().b());
            if (i4 <= 0) {
                i4 = 0;
            }
            G g4 = this.f11886c;
            if (g4 == null) {
                l.i("layoutResult");
                throw null;
            }
            int iE = g4.e(i4);
            G g5 = this.f11886c;
            if (g5 == null) {
                l.i("layoutResult");
                throw null;
            }
            float fD = g5.f616b.d(iE) + iRound;
            G g6 = this.f11886c;
            if (g6 == null) {
                l.i("layoutResult");
                throw null;
            }
            if (g6 == null) {
                l.i("layoutResult");
                throw null;
            }
            D0.n nVar2 = g6.f616b;
            if (fD < nVar2.d(nVar2.f682f - 1)) {
                G g7 = this.f11886c;
                if (g7 == null) {
                    l.i("layoutResult");
                    throw null;
                }
                iC = g7.f616b.c(fD);
            } else {
                G g8 = this.f11886c;
                if (g8 == null) {
                    l.i("layoutResult");
                    throw null;
                }
                iC = g8.f616b.f682f;
            }
            return b(i4, e(iC - 1, f.f2692d) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p081v0.AbstractC0862b
    public final int[] d(int i4) {
        int iC;
        if (c().length() <= 0 || i4 <= 0) {
            return null;
        }
        try {
            n nVar = this.f11887d;
            if (nVar == null) {
                l.i("node");
                throw null;
            }
            int iRound = Math.round(nVar.e().b());
            int length = c().length();
            if (length <= i4) {
                i4 = length;
            }
            G g4 = this.f11886c;
            if (g4 == null) {
                l.i("layoutResult");
                throw null;
            }
            int iE = g4.e(i4);
            G g5 = this.f11886c;
            if (g5 == null) {
                l.i("layoutResult");
                throw null;
            }
            float fD = g5.f616b.d(iE) - iRound;
            if (fD > 0.0f) {
                G g6 = this.f11886c;
                if (g6 == null) {
                    l.i("layoutResult");
                    throw null;
                }
                iC = g6.f616b.c(fD);
            } else {
                iC = 0;
            }
            if (i4 == c().length() && iC < iE) {
                iC++;
            }
            return b(e(iC, f.f2693e), i4);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i4, f fVar) {
        G g4 = this.f11886c;
        if (g4 == null) {
            l.i("layoutResult");
            throw null;
        }
        int iH = g4.h(i4);
        G g5 = this.f11886c;
        if (g5 == null) {
            l.i("layoutResult");
            throw null;
        }
        if (fVar != g5.i(iH)) {
            G g6 = this.f11886c;
            if (g6 != null) {
                return g6.h(i4);
            }
            l.i("layoutResult");
            throw null;
        }
        G g7 = this.f11886c;
        if (g7 != null) {
            return g7.d(i4, false) - 1;
        }
        l.i("layoutResult");
        throw null;
    }
}
