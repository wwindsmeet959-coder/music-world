package A;

import C.X;
import D0.C0048g;
import J0.C0148a;
import android.graphics.PointF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p009c0.AbstractC0514p;
import p081v0.N0;
import p090y.C0914b0;
import p090y.D0;
import p090y.P;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f107a = new x();

    private final void C(M m4, SelectGesture selectGesture, L l4) {
        AbstractC0514p.H(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final void D(C0914b0 c0914b0, SelectGesture selectGesture, X x3) {
        if (x3 != null) {
            long jQ = E1.b.Q(c0914b0, AbstractC0514p.H(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
            C0914b0 c0914b1 = x3.f424d;
            if (c0914b1 != null) {
                c0914b1.f(jQ);
            }
            C0914b0 c0914b2 = x3.f424d;
            if (c0914b2 != null) {
                c0914b2.e(D0.I.f625b);
            }
            if (D0.I.b(jQ)) {
                return;
            }
            x3.p(false);
            x3.n(P.f12354d);
        }
    }

    private final void E(M m4, SelectRangeGesture selectRangeGesture, L l4) {
        AbstractC0514p.H(selectRangeGesture.getSelectionStartArea());
        AbstractC0514p.H(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final void F(C0914b0 c0914b0, SelectRangeGesture selectRangeGesture, X x3) {
        if (x3 != null) {
            long jO = E1.b.o(c0914b0, AbstractC0514p.H(selectRangeGesture.getSelectionStartArea()), AbstractC0514p.H(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
            C0914b0 c0914b1 = x3.f424d;
            if (c0914b1 != null) {
                c0914b1.f(jO);
            }
            C0914b0 c0914b2 = x3.f424d;
            if (c0914b2 != null) {
                c0914b2.e(D0.I.f625b);
            }
            if (D0.I.b(jO)) {
                return;
            }
            x3.p(false);
            x3.n(P.f12354d);
        }
    }

    private final int G(int i4) {
        return i4 != 1 ? 0 : 1;
    }

    private final int a(M m4, HandwritingGesture handwritingGesture) {
        throw null;
    }

    private final int b(HandwritingGesture handwritingGesture, D2.c cVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        cVar.invoke(new C0148a(fallbackText, 1));
        return 5;
    }

    private final int c(M m4, DeleteGesture deleteGesture, L l4) {
        G(deleteGesture.getGranularity());
        AbstractC0514p.H(deleteGesture.getDeletionArea());
        throw null;
    }

    private final int d(C0914b0 c0914b0, DeleteGesture deleteGesture, C0048g c0048g, D2.c cVar) {
        int iG = G(deleteGesture.getGranularity());
        long jQ = E1.b.Q(c0914b0, AbstractC0514p.H(deleteGesture.getDeletionArea()), iG);
        if (D0.I.b(jQ)) {
            return f107a.b(t.n(deleteGesture), cVar);
        }
        h(jQ, c0048g, iG == 1, cVar);
        return 1;
    }

    private final int e(M m4, DeleteRangeGesture deleteRangeGesture, L l4) {
        G(deleteRangeGesture.getGranularity());
        AbstractC0514p.H(deleteRangeGesture.getDeletionStartArea());
        AbstractC0514p.H(deleteRangeGesture.getDeletionEndArea());
        throw null;
    }

    private final int f(C0914b0 c0914b0, DeleteRangeGesture deleteRangeGesture, C0048g c0048g, D2.c cVar) {
        int iG = G(deleteRangeGesture.getGranularity());
        long jO = E1.b.o(c0914b0, AbstractC0514p.H(deleteRangeGesture.getDeletionStartArea()), AbstractC0514p.H(deleteRangeGesture.getDeletionEndArea()), iG);
        if (D0.I.b(jO)) {
            return f107a.b(t.n(deleteRangeGesture), cVar);
        }
        h(jO, c0048g, iG == 1, cVar);
        return 1;
    }

    private final void g(M m4, long j4, boolean z3) {
        if (!z3) {
            throw null;
        }
        throw null;
    }

    private final void h(long j4, C0048g c0048g, boolean z3, D2.c cVar) {
        if (z3) {
            int i4 = D0.I.f626c;
            int iCharCount = (int) (j4 >> 32);
            int iCharCount2 = (int) (j4 & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(c0048g, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < c0048g.f655a.length() ? Character.codePointAt(c0048g, iCharCount2) : 10;
            if (E1.b.W(iCodePointBefore) && (E1.b.V(iCodePointAt) || E1.b.U(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(c0048g, iCharCount);
                    }
                } while (E1.b.W(iCodePointBefore));
                j4 = p046m0.d.p(iCharCount, iCharCount2);
            } else if (E1.b.W(iCodePointAt) && (E1.b.V(iCodePointBefore) || E1.b.U(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == c0048g.f655a.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(c0048g, iCharCount2);
                    }
                } while (E1.b.W(iCodePointAt));
                j4 = p046m0.d.p(iCharCount, iCharCount2);
            }
        }
        int i5 = (int) (4294967295L & j4);
        cVar.invoke(new y(new J0.i[]{new J0.v(i5, i5), new J0.g(D0.I.c(j4), 0)}));
    }

    private final int k(M m4, InsertGesture insertGesture, L l4, N0 n4) {
        PointF insertionPoint = insertGesture.getInsertionPoint();
        p000a.a.P(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    private final int l(C0914b0 c0914b0, InsertGesture insertGesture, N0 n4, D2.c cVar) {
        int iE;
        D0 d0D;
        long jM;
        int iM;
        if (n4 == null) {
            return b(t.n(insertGesture), cVar);
        }
        PointF insertionPoint = insertGesture.getInsertionPoint();
        long jP = p000a.a.P(insertionPoint.x, insertionPoint.y);
        D0 d0D2 = c0914b0.d();
        if (d0D2 != null) {
            D0.n nVar = d0D2.f12288a.f616b;
            p069s0.r rVarC = c0914b0.c();
            if (rVarC == null || (iM = E1.b.M(nVar, (jM = rVarC.M(jP)), n4)) == -1) {
                iE = -1;
            } else {
                iE = nVar.e(p005b0.c.a(1, jM, (nVar.b(iM) + nVar.d(iM)) / 2.0f));
            }
        } else {
            iE = -1;
        }
        if (iE == -1 || ((d0D = c0914b0.d()) != null && E1.b.p(d0D.f12288a, iE))) {
            return b(t.n(insertGesture), cVar);
        }
        m(iE, insertGesture.getTextToInsert(), cVar);
        return 1;
    }

    private final void m(int i4, String str, D2.c cVar) {
        cVar.invoke(new y(new J0.i[]{new J0.v(i4, i4), new C0148a(str, 1)}));
    }

    private final int n(M m4, JoinOrSplitGesture joinOrSplitGesture, L l4, N0 n4) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049  */
    private final int o(C0914b0 c0914b0, JoinOrSplitGesture joinOrSplitGesture, C0048g c0048g, N0 n4, D2.c cVar) {
        int iCharCount;
        D0 d0D;
        long jM;
        int iM;
        if (n4 == null) {
            return b(t.n(joinOrSplitGesture), cVar);
        }
        PointF joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long jP = p000a.a.P(joinOrSplitPoint.x, joinOrSplitPoint.y);
        D0 d0D2 = c0914b0.d();
        if (d0D2 != null) {
            D0.n nVar = d0D2.f12288a.f616b;
            p069s0.r rVarC = c0914b0.c();
            if (rVarC == null || (iM = E1.b.M(nVar, (jM = rVarC.M(jP)), n4)) == -1) {
                iCharCount = -1;
            } else {
                iCharCount = nVar.e(p005b0.c.a(1, jM, (nVar.b(iM) + nVar.d(iM)) / 2.0f));
            }
        } else {
            iCharCount = -1;
        }
        if (iCharCount == -1 || ((d0D = c0914b0.d()) != null && E1.b.p(d0D.f12288a, iCharCount))) {
            return b(t.n(joinOrSplitGesture), cVar);
        }
        int iCharCount2 = iCharCount;
        while (iCharCount2 > 0) {
            int iCodePointBefore = Character.codePointBefore(c0048g, iCharCount2);
            if (!E1.b.V(iCodePointBefore)) {
                break;
            }
            iCharCount2 -= Character.charCount(iCodePointBefore);
        }
        while (iCharCount < c0048g.f655a.length()) {
            int iCodePointAt = Character.codePointAt(c0048g, iCharCount);
            if (!E1.b.V(iCodePointAt)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        long jP2 = p046m0.d.p(iCharCount2, iCharCount);
        if (D0.I.b(jP2)) {
            m((int) (jP2 >> 32), " ", cVar);
        } else {
            h(jP2, c0048g, false, cVar);
        }
        return 1;
    }

    private final int p(M m4, RemoveSpaceGesture removeSpaceGesture, L l4, N0 n4) {
        throw null;
    }

    private final int q(C0914b0 c0914b0, RemoveSpaceGesture removeSpaceGesture, C0048g c0048g, N0 n4, D2.c cVar) throws Throwable {
        long jF;
        String string;
        int i4;
        int i5 = 0;
        D0 d0D = c0914b0.d();
        D0.G g4 = d0D != null ? d0D.f12288a : null;
        PointF startPoint = removeSpaceGesture.getStartPoint();
        long jP = p000a.a.P(startPoint.x, startPoint.y);
        PointF endPoint = removeSpaceGesture.getEndPoint();
        long jP2 = p000a.a.P(endPoint.x, endPoint.y);
        p069s0.r rVarC = c0914b0.c();
        if (g4 == null || rVarC == null) {
            jF = D0.I.f625b;
        } else {
            long jM = rVarC.M(jP);
            long jM2 = rVarC.M(jP2);
            D0.n nVar = g4.f616b;
            int iM = E1.b.M(nVar, jM, n4);
            int iM2 = E1.b.M(nVar, jM2, n4);
            if (iM != -1) {
                if (iM2 != -1) {
                    iM = Math.min(iM, iM2);
                }
                iM2 = iM;
            } else if (iM2 == -1) {
                jF = D0.I.f625b;
            }
            float fB = (nVar.b(iM2) + nVar.d(iM2)) / 2;
            jF = nVar.f(new p005b0.d(Math.min(p005b0.c.d(jM), p005b0.c.d(jM2)), fB - 0.1f, Math.max(p005b0.c.d(jM), p005b0.c.d(jM2)), fB + 0.1f), 0, D0.E.f603a);
        }
        if (D0.I.b(jF)) {
            return f107a.b(t.n(removeSpaceGesture), cVar);
        }
        E2.u uVar = new E2.u();
        uVar.f879d = -1;
        E2.u uVar2 = new E2.u();
        uVar2.f879d = -1;
        C0048g c0048gSubSequence = c0048g.subSequence(D0.I.e(jF), D0.I.d(jF));
        Pattern patternCompile = Pattern.compile("\\s+");
        E2.l.d("compile(...)", patternCompile);
        w wVar = new w(uVar, uVar2, i5);
        String str = c0048gSubSequence.f655a;
        E2.l.e("input", str);
        Matcher matcher = patternCompile.matcher(str);
        E2.l.d("matcher(...)", matcher);
        N2.i iVar = matcher.find(0) ? new N2.i(matcher, str) : null;
        if (iVar == null) {
            string = str.toString();
        } else {
            int length = str.length();
            StringBuilder sb = new StringBuilder(length);
            int i6 = 0;
            do {
                sb.append((CharSequence) str, i6, iVar.b().f2462d);
                wVar.invoke(iVar);
                sb.append((CharSequence) "");
                i6 = iVar.b().f2463e + 1;
                iVar = iVar.c();
                if (i6 >= length) {
                    break;
                }
            } while (iVar != null);
            if (i6 < length) {
                sb.append((CharSequence) str, i6, length);
            }
            string = sb.toString();
            E2.l.d("toString(...)", string);
        }
        int i7 = uVar.f879d;
        if (i7 == -1 || (i4 = uVar2.f879d) == -1) {
            return b(t.n(removeSpaceGesture), cVar);
        }
        int i8 = (int) (jF >> 32);
        String strSubstring = string.substring(i7, string.length() - (D0.I.c(jF) - uVar2.f879d));
        E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        cVar.invoke(new y(new J0.i[]{new J0.v(i8 + i7, i8 + i4), new C0148a(strSubstring, 1)}));
        return 1;
    }

    private final int r(M m4, SelectGesture selectGesture, L l4) {
        AbstractC0514p.H(selectGesture.getSelectionArea());
        G(selectGesture.getGranularity());
        throw null;
    }

    private final int s(C0914b0 c0914b0, SelectGesture selectGesture, X x3, D2.c cVar) {
        long jQ = E1.b.Q(c0914b0, AbstractC0514p.H(selectGesture.getSelectionArea()), G(selectGesture.getGranularity()));
        if (D0.I.b(jQ)) {
            return f107a.b(t.n(selectGesture), cVar);
        }
        v(jQ, x3, cVar);
        return 1;
    }

    private final int t(M m4, SelectRangeGesture selectRangeGesture, L l4) {
        AbstractC0514p.H(selectRangeGesture.getSelectionStartArea());
        AbstractC0514p.H(selectRangeGesture.getSelectionEndArea());
        G(selectRangeGesture.getGranularity());
        throw null;
    }

    private final int u(C0914b0 c0914b0, SelectRangeGesture selectRangeGesture, X x3, D2.c cVar) {
        long jO = E1.b.o(c0914b0, AbstractC0514p.H(selectRangeGesture.getSelectionStartArea()), AbstractC0514p.H(selectRangeGesture.getSelectionEndArea()), G(selectRangeGesture.getGranularity()));
        if (D0.I.b(jO)) {
            return f107a.b(t.n(selectRangeGesture), cVar);
        }
        v(jO, x3, cVar);
        return 1;
    }

    private final void v(long j4, X x3, D2.c cVar) {
        int i4 = D0.I.f626c;
        cVar.invoke(new J0.v((int) (j4 >> 32), (int) (j4 & 4294967295L)));
        if (x3 != null) {
            x3.f(true);
        }
    }

    private final void w(M m4, DeleteGesture deleteGesture, L l4) {
        AbstractC0514p.H(deleteGesture.getDeletionArea());
        G(deleteGesture.getGranularity());
        throw null;
    }

    private final void x(C0914b0 c0914b0, DeleteGesture deleteGesture, X x3) {
        if (x3 != null) {
            long jQ = E1.b.Q(c0914b0, AbstractC0514p.H(deleteGesture.getDeletionArea()), G(deleteGesture.getGranularity()));
            C0914b0 c0914b1 = x3.f424d;
            if (c0914b1 != null) {
                c0914b1.e(jQ);
            }
            C0914b0 c0914b2 = x3.f424d;
            if (c0914b2 != null) {
                c0914b2.f(D0.I.f625b);
            }
            if (D0.I.b(jQ)) {
                return;
            }
            x3.p(false);
            x3.n(P.f12354d);
        }
    }

    private final void y(M m4, DeleteRangeGesture deleteRangeGesture, L l4) {
        AbstractC0514p.H(deleteRangeGesture.getDeletionStartArea());
        AbstractC0514p.H(deleteRangeGesture.getDeletionEndArea());
        G(deleteRangeGesture.getGranularity());
        throw null;
    }

    private final void z(C0914b0 c0914b0, DeleteRangeGesture deleteRangeGesture, X x3) {
        if (x3 != null) {
            long jO = E1.b.o(c0914b0, AbstractC0514p.H(deleteRangeGesture.getDeletionStartArea()), AbstractC0514p.H(deleteRangeGesture.getDeletionEndArea()), G(deleteRangeGesture.getGranularity()));
            C0914b0 c0914b1 = x3.f424d;
            if (c0914b1 != null) {
                c0914b1.e(jO);
            }
            C0914b0 c0914b2 = x3.f424d;
            if (c0914b2 != null) {
                c0914b2.f(D0.I.f625b);
            }
            if (D0.I.b(jO)) {
                return;
            }
            x3.p(false);
            x3.n(P.f12354d);
        }
    }

    public final boolean A(M m4, PreviewableHandwritingGesture previewableHandwritingGesture, L l4, CancellationSignal cancellationSignal) {
        if (t.x(previewableHandwritingGesture)) {
            C(m4, t.o(previewableHandwritingGesture), l4);
        } else if (n.r(previewableHandwritingGesture)) {
            w(m4, n.g(previewableHandwritingGesture), l4);
        } else if (n.u(previewableHandwritingGesture)) {
            E(m4, n.l(previewableHandwritingGesture), l4);
        } else {
            if (!n.w(previewableHandwritingGesture)) {
                return false;
            }
            y(m4, n.h(previewableHandwritingGesture), l4);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new v());
        return true;
    }

    public final boolean B(C0914b0 c0914b0, PreviewableHandwritingGesture previewableHandwritingGesture, X x3, CancellationSignal cancellationSignal) {
        D0.F f4;
        C0048g c0048g = c0914b0.f12403j;
        if (c0048g == null) {
            return false;
        }
        D0 d0D = c0914b0.d();
        if (!c0048g.equals((d0D == null || (f4 = d0D.f12288a.f615a) == null) ? null : f4.f605a)) {
            return false;
        }
        if (t.x(previewableHandwritingGesture)) {
            D(c0914b0, t.o(previewableHandwritingGesture), x3);
        } else if (n.r(previewableHandwritingGesture)) {
            x(c0914b0, n.g(previewableHandwritingGesture), x3);
        } else if (n.u(previewableHandwritingGesture)) {
            F(c0914b0, n.l(previewableHandwritingGesture), x3);
        } else {
            if (!n.w(previewableHandwritingGesture)) {
                return false;
            }
            z(c0914b0, n.h(previewableHandwritingGesture), x3);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new u(0, x3));
        return true;
    }

    public final int i(M m4, HandwritingGesture handwritingGesture, L l4, N0 n4) {
        if (t.x(handwritingGesture)) {
            return r(m4, t.o(handwritingGesture), l4);
        }
        if (n.r(handwritingGesture)) {
            return c(m4, n.g(handwritingGesture), l4);
        }
        if (n.u(handwritingGesture)) {
            return t(m4, n.l(handwritingGesture), l4);
        }
        if (n.w(handwritingGesture)) {
            return e(m4, n.h(handwritingGesture), l4);
        }
        if (n.C(handwritingGesture)) {
            return n(m4, n.j(handwritingGesture), l4, n4);
        }
        if (n.y(handwritingGesture)) {
            return k(m4, n.i(handwritingGesture), l4, n4);
        }
        if (n.A(handwritingGesture)) {
            return p(m4, n.k(handwritingGesture), l4, n4);
        }
        return 2;
    }

    public final int j(C0914b0 c0914b0, HandwritingGesture handwritingGesture, X x3, N0 n4, D2.c cVar) {
        D0.F f4;
        C0048g c0048g = c0914b0.f12403j;
        if (c0048g == null) {
            return 3;
        }
        D0 d0D = c0914b0.d();
        if (!c0048g.equals((d0D == null || (f4 = d0D.f12288a.f615a) == null) ? null : f4.f605a)) {
            return 3;
        }
        if (t.x(handwritingGesture)) {
            return s(c0914b0, t.o(handwritingGesture), x3, cVar);
        }
        if (n.r(handwritingGesture)) {
            return d(c0914b0, n.g(handwritingGesture), c0048g, cVar);
        }
        if (n.u(handwritingGesture)) {
            return u(c0914b0, n.l(handwritingGesture), x3, cVar);
        }
        if (n.w(handwritingGesture)) {
            return f(c0914b0, n.h(handwritingGesture), c0048g, cVar);
        }
        if (n.C(handwritingGesture)) {
            return o(c0914b0, n.j(handwritingGesture), c0048g, n4, cVar);
        }
        if (n.y(handwritingGesture)) {
            return l(c0914b0, n.i(handwritingGesture), n4, cVar);
        }
        if (n.A(handwritingGesture)) {
            return q(c0914b0, n.k(handwritingGesture), c0048g, n4, cVar);
        }
        return 2;
    }
}
