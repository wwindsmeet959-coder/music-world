package p081v0;

import D0.G;
import E2.l;
import O0.f;
import java.text.BreakIterator;

/* JADX INFO: renamed from: v0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0864c extends AbstractC0862b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0864c f11875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C0864c f11876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0864c f11877g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11879d;

    @Override // p081v0.AbstractC0862b
    public final int[] a(int i4) {
        int iE;
        switch (this.f11878c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i4 >= length) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f11879d;
                    if (breakIterator == null) {
                        l.i("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f11879d;
                        if (breakIterator2 == null) {
                            l.i("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i4);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i4, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f11879d;
                    if (breakIterator3 == null) {
                        l.i("impl");
                        throw null;
                    }
                    i4 = breakIterator3.following(i4);
                } while (i4 != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i4 >= c().length()) {
                    return null;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                while (!h(i4) && (!h(i4) || (i4 != 0 && h(i4 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f11879d;
                    if (breakIterator4 == null) {
                        l.i("impl");
                        throw null;
                    }
                    i4 = breakIterator4.following(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f11879d;
                if (breakIterator5 == null) {
                    l.i("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i4);
                if (iFollowing2 == -1 || !g(iFollowing2)) {
                    return null;
                }
                return b(i4, iFollowing2);
            default:
                if (c().length() <= 0 || i4 >= c().length()) {
                    return null;
                }
                f fVar = f.f2693e;
                if (i4 < 0) {
                    G g4 = (G) this.f11879d;
                    if (g4 == null) {
                        l.i("layoutResult");
                        throw null;
                    }
                    iE = g4.e(0);
                } else {
                    G g5 = (G) this.f11879d;
                    if (g5 == null) {
                        l.i("layoutResult");
                        throw null;
                    }
                    int iE2 = g5.e(i4);
                    iE = e(iE2, fVar) == i4 ? iE2 : iE2 + 1;
                }
                G g6 = (G) this.f11879d;
                if (g6 == null) {
                    l.i("layoutResult");
                    throw null;
                }
                if (iE >= g6.f616b.f682f) {
                    return null;
                }
                return b(e(iE, fVar), e(iE, f.f2692d) + 1);
        }
    }

    @Override // p081v0.AbstractC0862b
    public final int[] d(int i4) {
        int iE;
        switch (this.f11878c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length) {
                    i4 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f11879d;
                    if (breakIterator == null) {
                        l.i("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i4)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f11879d;
                        if (breakIterator2 == null) {
                            l.i("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i4);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i4);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f11879d;
                    if (breakIterator3 == null) {
                        l.i("impl");
                        throw null;
                    }
                    i4 = breakIterator3.preceding(i4);
                } while (i4 != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i4 <= 0) {
                    return null;
                }
                if (i4 > length2) {
                    i4 = length2;
                }
                while (i4 > 0 && !h(i4 - 1) && !g(i4)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f11879d;
                    if (breakIterator4 == null) {
                        l.i("impl");
                        throw null;
                    }
                    i4 = breakIterator4.preceding(i4);
                    if (i4 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f11879d;
                if (breakIterator5 == null) {
                    l.i("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i4);
                if (iPreceding2 == -1 || !h(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !h(iPreceding2 - 1)) {
                    return b(iPreceding2, i4);
                }
                return null;
            default:
                if (c().length() <= 0 || i4 <= 0) {
                    return null;
                }
                int length3 = c().length();
                f fVar = f.f2692d;
                if (i4 > length3) {
                    G g4 = (G) this.f11879d;
                    if (g4 == null) {
                        l.i("layoutResult");
                        throw null;
                    }
                    iE = g4.e(c().length());
                } else {
                    G g5 = (G) this.f11879d;
                    if (g5 == null) {
                        l.i("layoutResult");
                        throw null;
                    }
                    int iE2 = g5.e(i4);
                    iE = e(iE2, fVar) + 1 == i4 ? iE2 : iE2 - 1;
                }
                if (iE < 0) {
                    return null;
                }
                return b(e(iE, f.f2693e), e(iE, fVar) + 1);
        }
    }

    public int e(int i4, f fVar) {
        G g4 = (G) this.f11879d;
        if (g4 == null) {
            l.i("layoutResult");
            throw null;
        }
        int iH = g4.h(i4);
        G g5 = (G) this.f11879d;
        if (g5 == null) {
            l.i("layoutResult");
            throw null;
        }
        if (fVar != g5.i(iH)) {
            G g6 = (G) this.f11879d;
            if (g6 != null) {
                return g6.h(i4);
            }
            l.i("layoutResult");
            throw null;
        }
        G g7 = (G) this.f11879d;
        if (g7 != null) {
            return g7.d(i4, false) - 1;
        }
        l.i("layoutResult");
        throw null;
    }

    public void f(String str) {
        switch (this.f11878c) {
            case 0:
                this.f11864a = str;
                BreakIterator breakIterator = (BreakIterator) this.f11879d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    l.i("impl");
                    throw null;
                }
            default:
                this.f11864a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f11879d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    l.i("impl");
                    throw null;
                }
        }
    }

    public boolean g(int i4) {
        return i4 > 0 && h(i4 + (-1)) && (i4 == c().length() || !h(i4));
    }

    public boolean h(int i4) {
        if (i4 < 0 || i4 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i4));
    }
}
