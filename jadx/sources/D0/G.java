package D0;

import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p057p.D0;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f620f;

    public G(F f4, n nVar, long j4) {
        this.f615a = f4;
        this.f616b = nVar;
        this.f617c = j4;
        ArrayList arrayList = nVar.f684h;
        float fD = 0.0f;
        this.f618d = arrayList.isEmpty() ? 0.0f : ((q) arrayList.get(0)).f692a.f639d.d(0);
        if (!arrayList.isEmpty()) {
            q qVar = (q) p067r2.l.N(arrayList);
            E0.A a3 = qVar.f692a.f639d;
            fD = a3.d(a3.f768g - 1) + qVar.f697f;
        }
        this.f619e = fD;
        this.f620f = nVar.f683g;
    }

    public final O0.f a(int i4) {
        n nVar = this.f616b;
        nVar.j(i4);
        int length = ((C0048g) nVar.f677a.f688e).f655a.length();
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(i4 == length ? p067r2.m.t(arrayList) : p000a.a.h0(i4, arrayList));
        return qVar.f692a.f639d.f767f.isRtlCharAt(qVar.b(i4)) ? O0.f.f2693e : O0.f.f2692d;
    }

    public final p005b0.d b(int i4) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        n nVar = this.f616b;
        nVar.i(i4);
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(p000a.a.h0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int iB = qVar.b(i4);
        CharSequence charSequence = c0043b.f640e;
        if (iB < 0 || iB >= charSequence.length()) {
            StringBuilder sbP = B.j.p("offset(", ") is out of bounds [0,", iB);
            sbP.append(charSequence.length());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        E0.A a3 = c0043b.f639d;
        Layout layout = a3.f767f;
        int lineForOffset = layout.getLineForOffset(iB);
        float fG = a3.g(lineForOffset);
        float fE = a3.e(lineForOffset);
        boolean z3 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iB);
        if (!z3 || zIsRtlCharAt) {
            if (z3 && zIsRtlCharAt) {
                fH = a3.i(iB, false);
                fH2 = a3.i(iB + 1, true);
            } else if (zIsRtlCharAt) {
                fH = a3.h(iB, false);
                fH2 = a3.h(iB + 1, true);
            } else {
                fI = a3.i(iB, false);
                fI2 = a3.i(iB + 1, true);
            }
            float f4 = fH;
            fI = fH2;
            fI2 = f4;
        } else {
            fI = a3.h(iB, false);
            fI2 = a3.h(iB + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        float f5 = rectF.left;
        float f6 = rectF.top;
        float f7 = rectF.right;
        float f8 = rectF.bottom;
        long jP = p000a.a.P(0.0f, qVar.f697f);
        return new p005b0.d(p005b0.c.d(jP) + f5, p005b0.c.e(jP) + f6, p005b0.c.d(jP) + f7, p005b0.c.e(jP) + f8);
    }

    public final p005b0.d c(int i4) {
        n nVar = this.f616b;
        nVar.j(i4);
        int length = ((C0048g) nVar.f677a.f688e).f655a.length();
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(i4 == length ? p067r2.m.t(arrayList) : p000a.a.h0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int iB = qVar.b(i4);
        CharSequence charSequence = c0043b.f640e;
        if (iB < 0 || iB > charSequence.length()) {
            StringBuilder sbP = B.j.p("offset(", ") is out of bounds [0,", iB);
            sbP.append(charSequence.length());
            sbP.append(']');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        E0.A a3 = c0043b.f639d;
        float fH = a3.h(iB, false);
        int lineForOffset = a3.f767f.getLineForOffset(iB);
        float fG = a3.g(lineForOffset);
        float fE = a3.e(lineForOffset);
        long jP = p000a.a.P(0.0f, qVar.f697f);
        return new p005b0.d(p005b0.c.d(jP) + fH, p005b0.c.e(jP) + fG, p005b0.c.d(jP) + fH, p005b0.c.e(jP) + fE);
    }

    public final int d(int i4, boolean z3) {
        int iF;
        n nVar = this.f616b;
        nVar.k(i4);
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(p000a.a.i0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int i5 = i4 - qVar.f695d;
        E0.A a3 = c0043b.f639d;
        if (z3) {
            Layout layout = a3.f767f;
            if (layout.getEllipsisStart(i5) == 0) {
                p pVarC = a3.c();
                Layout layout2 = (Layout) pVarC.f688e;
                iF = pVarC.o(layout2.getLineEnd(i5), layout2.getLineStart(i5));
            } else {
                iF = layout.getEllipsisStart(i5) + layout.getLineStart(i5);
            }
        } else {
            iF = a3.f(i5);
        }
        return iF + qVar.f693b;
    }

    public final int e(int i4) {
        int iH0;
        n nVar = this.f616b;
        int length = ((C0048g) nVar.f677a.f688e).f655a.length();
        ArrayList arrayList = nVar.f684h;
        if (i4 >= length) {
            iH0 = p067r2.m.t(arrayList);
        } else {
            iH0 = i4 < 0 ? 0 : p000a.a.h0(i4, arrayList);
        }
        q qVar = (q) arrayList.get(iH0);
        return qVar.f692a.f639d.f767f.getLineForOffset(qVar.b(i4)) + qVar.f695d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g4 = (G) obj;
        return E2.l.a(this.f615a, g4.f615a) && this.f616b.equals(g4.f616b) && P0.j.a(this.f617c, g4.f617c) && this.f618d == g4.f618d && this.f619e == g4.f619e && E2.l.a(this.f620f, g4.f620f);
    }

    public final float f(int i4) {
        n nVar = this.f616b;
        nVar.k(i4);
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(p000a.a.i0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int i5 = i4 - qVar.f695d;
        E0.A a3 = c0043b.f639d;
        return a3.f767f.getLineLeft(i5) + (i5 == a3.f768g + (-1) ? a3.f771j : 0.0f);
    }

    public final float g(int i4) {
        n nVar = this.f616b;
        nVar.k(i4);
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(p000a.a.i0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int i5 = i4 - qVar.f695d;
        E0.A a3 = c0043b.f639d;
        return a3.f767f.getLineRight(i5) + (i5 == a3.f768g + (-1) ? a3.f772k : 0.0f);
    }

    public final int h(int i4) {
        n nVar = this.f616b;
        nVar.k(i4);
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(p000a.a.i0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        return c0043b.f639d.f767f.getLineStart(i4 - qVar.f695d) + qVar.f693b;
    }

    public final int hashCode() {
        return this.f620f.hashCode() + p046m0.a.a(this.f619e, p046m0.a.a(this.f618d, p046m0.a.c((this.f616b.hashCode() + (this.f615a.hashCode() * 31)) * 31, this.f617c, 31), 31), 31);
    }

    public final O0.f i(int i4) {
        n nVar = this.f616b;
        nVar.j(i4);
        int length = ((C0048g) nVar.f677a.f688e).f655a.length();
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(i4 == length ? p067r2.m.t(arrayList) : p000a.a.h0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int iB = qVar.b(i4);
        E0.A a3 = c0043b.f639d;
        return a3.f767f.getParagraphDirection(a3.f767f.getLineForOffset(iB)) == 1 ? O0.f.f2692d : O0.f.f2693e;
    }

    public final C0507i j(int i4, int i5) {
        n nVar = this.f616b;
        C0048g c0048g = (C0048g) nVar.f677a.f688e;
        if (i4 >= 0 && i4 <= i5 && i5 <= c0048g.f655a.length()) {
            if (i4 == i5) {
                return AbstractC0514p.h();
            }
            C0507i c0507iH = AbstractC0514p.h();
            p000a.a.k0(nVar.f684h, p046m0.d.p(i4, i5), new D0(i4, i5, 3, c0507iH));
            return c0507iH;
        }
        throw new IllegalArgumentException(("Start(" + i4 + ") or End(" + i5 + ") is out of range [0.." + c0048g.f655a.length() + "), or start > end!").toString());
    }

    public final long k(int i4) {
        int iPreceding;
        int iFollowing;
        int iFollowing2;
        n nVar = this.f616b;
        nVar.j(i4);
        int length = ((C0048g) nVar.f677a.f688e).f655a.length();
        ArrayList arrayList = nVar.f684h;
        q qVar = (q) arrayList.get(i4 == length ? p067r2.m.t(arrayList) : p000a.a.h0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        int iB = qVar.b(i4);
        F0.f fVarJ = c0043b.f639d.j();
        fVarJ.a(iB);
        BreakIterator breakIterator = (BreakIterator) fVarJ.f1005e;
        if (fVarJ.f(breakIterator.preceding(iB))) {
            fVarJ.a(iB);
            iPreceding = iB;
            while (iPreceding != -1 && (!fVarJ.f(iPreceding) || fVarJ.d(iPreceding))) {
                fVarJ.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            fVarJ.a(iB);
            if (fVarJ.e(iB)) {
                iPreceding = (!breakIterator.isBoundary(iB) || fVarJ.c(iB)) ? breakIterator.preceding(iB) : iB;
            } else {
                iPreceding = fVarJ.c(iB) ? breakIterator.preceding(iB) : -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iB;
        }
        fVarJ.a(iB);
        if (fVarJ.d(breakIterator.following(iB))) {
            fVarJ.a(iB);
            iFollowing = iB;
            while (iFollowing != -1 && (fVarJ.f(iFollowing) || !fVarJ.d(iFollowing))) {
                fVarJ.a(iFollowing);
                iFollowing = breakIterator.following(iFollowing);
            }
        } else {
            fVarJ.a(iB);
            if (fVarJ.c(iB)) {
                iFollowing2 = (!breakIterator.isBoundary(iB) || fVarJ.e(iB)) ? breakIterator.following(iB) : iB;
            } else if (fVarJ.e(iB)) {
                iFollowing2 = breakIterator.following(iB);
            } else {
                iFollowing = -1;
            }
            iFollowing = iFollowing2;
        }
        if (iFollowing != -1) {
            iB = iFollowing;
        }
        return qVar.a(p046m0.d.p(iPreceding, iB), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f615a + ", multiParagraph=" + this.f616b + ", size=" + ((Object) P0.j.d(this.f617c)) + ", firstBaseline=" + this.f618d + ", lastBaseline=" + this.f619e + ", placeholderRects=" + this.f620f + ')';
    }
}
