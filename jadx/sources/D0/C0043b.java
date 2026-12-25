package D0;

import E0.C0055b;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import p009c0.AbstractC0502d;
import p009c0.AbstractC0514p;
import p009c0.O;

/* JADX INFO: renamed from: D0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0043b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0.d f636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E0.A f639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f641f;

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    public C0043b(L0.d dVar, int i4, boolean z3, long j4) {
        int i5;
        int i6;
        N0.b[] bVarArr;
        Object obj;
        p005b0.d dVar2;
        float fH;
        this.f636a = dVar;
        this.f637b = i4;
        this.f638c = j4;
        if (P0.a.i(j4) != 0 || P0.a.j(j4) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i4 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        J j5 = dVar.f2494e;
        CharSequence charSequence = dVar.f2500k;
        CharSequence charSequence2 = charSequence;
        if (z3) {
            charSequence2 = charSequence;
            if (!P0.m.a(j5.f629a.f590h, p3.l.M(0))) {
                charSequence2 = charSequence;
                if (!P0.m.a(j5.f629a.f590h, P0.m.f2776c)) {
                    t tVar = j5.f630b;
                    charSequence2 = charSequence;
                    if (!O0.g.a(tVar.f702a, Integer.MIN_VALUE)) {
                        int i7 = tVar.f702a;
                        charSequence2 = charSequence;
                        if (!O0.g.a(i7, 5)) {
                            charSequence2 = charSequence;
                            if (!O0.g.a(i7, 4)) {
                                int length = charSequence.length();
                                charSequence2 = charSequence;
                                if (length != 0) {
                                    Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
                                    spannableString.setSpan(new G0.c(), spannableString.length() - 1, spannableString.length() - 1, 33);
                                    charSequence2 = spannableString;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.f640e = charSequence2;
        int i8 = j5.f630b.f702a;
        int i9 = O0.g.a(i8, 1) ? 3 : O0.g.a(i8, 2) ? 4 : O0.g.a(i8, 3) ? 2 : (!O0.g.a(i8, 5) && O0.g.a(i8, 6)) ? 1 : 0;
        t tVar2 = j5.f630b;
        boolean zA = O0.g.a(tVar2.f702a, 4);
        int i10 = android.support.v4.media.session.b.J(tVar2.f709h, 2) ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : 0;
        int i11 = tVar2.f708g;
        int i12 = i11 & 255;
        if (p046m0.d.I(i12, 1)) {
            i5 = 0;
        } else if (p046m0.d.I(i12, 2)) {
            i5 = 1;
        } else if (p046m0.d.I(i12, 3)) {
            i5 = 2;
        } else {
            i5 = 0;
        }
        int i13 = (i11 >> 8) & 255;
        if (p3.d.w(i13, 1)) {
            i6 = 0;
        } else if (p3.d.w(i13, 2)) {
            i6 = 1;
        } else if (p3.d.w(i13, 3)) {
            i6 = 2;
        } else if (p3.d.w(i13, 4)) {
            i6 = 3;
        } else {
            i6 = 0;
        }
        int i14 = (i11 >> 16) & 255;
        int i15 = (i14 != 1 && i14 == 2) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z3 ? TextUtils.TruncateAt.END : null;
        E0.A a3 = a(i9, zA ? 1 : 0, truncateAt, i4, i10, i5, i6, i15);
        if (!z3 || a3.a() <= P0.a.g(j4) || i4 <= 1) {
            this.f639d = a3;
        } else {
            int iG = P0.a.g(j4);
            int i16 = 0;
            while (true) {
                int i17 = a3.f768g;
                if (i16 >= i17) {
                    i16 = i17;
                    break;
                } else if (a3.e(i16) > iG) {
                    break;
                } else {
                    i16++;
                }
            }
            if (i16 >= 0 && i16 != this.f637b) {
                a3 = a(i9, zA ? 1 : 0, truncateAt, i16 < 1 ? 1 : i16, i10, i5, i6, i15);
            }
            this.f639d = a3;
        }
        L0.d dVar3 = this.f636a;
        B b4 = j5.f629a;
        dVar3.f2499j.c(b4.f583a.c(), p3.d.m(d(), b()), b4.f583a.a());
        E0.A a4 = this.f639d;
        if (a4.f767f.getText() instanceof Spanned) {
            Layout layout = a4.f767f;
            CharSequence text = layout.getText();
            E2.l.c("null cannot be cast to non-null type android.text.Spanned", text);
            Spanned spanned = (Spanned) text;
            if (spanned.nextSpanTransition(-1, spanned.length(), N0.b.class) != spanned.length()) {
                CharSequence text2 = layout.getText();
                E2.l.c("null cannot be cast to non-null type android.text.Spanned", text2);
                bVarArr = (N0.b[]) ((Spanned) text2).getSpans(0, layout.getText().length(), N0.b.class);
            } else {
                bVarArr = null;
            }
        } else {
            bVarArr = null;
        }
        if (bVarArr != null) {
            E2.b bVarG = E2.l.g(bVarArr);
            while (bVarG.hasNext()) {
                ((N0.b) bVarG.next()).f2590c.setValue(new p005b0.f(p3.d.m(d(), b())));
            }
        }
        CharSequence charSequence3 = this.f640e;
        if (charSequence3 instanceof Spanned) {
            Spanned spanned2 = (Spanned) charSequence3;
            Object[] spans = spanned2.getSpans(0, charSequence3.length(), G0.h.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj2 : spans) {
                G0.h hVar = (G0.h) obj2;
                int spanStart = spanned2.getSpanStart(hVar);
                int spanEnd = spanned2.getSpanEnd(hVar);
                int lineForOffset = this.f639d.f767f.getLineForOffset(spanStart);
                boolean z4 = lineForOffset >= this.f637b;
                boolean z5 = this.f639d.f767f.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.f639d.f767f.getEllipsisStart(lineForOffset);
                boolean z6 = spanEnd > this.f639d.f(lineForOffset);
                if (z5 || z6 || z4) {
                    dVar2 = null;
                } else {
                    int iOrdinal = (this.f639d.f767f.isRtlCharAt(spanStart) ? O0.f.f2693e : O0.f.f2692d).ordinal();
                    if (iOrdinal == 0) {
                        fH = this.f639d.h(spanStart, false);
                    } else {
                        if (iOrdinal != 1) {
                            throw new B1.c();
                        }
                        float fH2 = this.f639d.h(spanStart, false);
                        if (!hVar.f1305d) {
                            throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                        }
                        fH = fH2 - hVar.f1303b;
                    }
                    if (!hVar.f1305d) {
                        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
                    }
                    float f4 = hVar.f1303b + fH;
                    float fD = this.f639d.d(lineForOffset) - hVar.b();
                    dVar2 = new p005b0.d(fH, fD, f4, hVar.b() + fD);
                }
                arrayList.add(dVar2);
            }
            obj = arrayList;
        } else {
            obj = p067r2.t.f10570d;
        }
        this.f641f = obj;
    }

    public final E0.A a(int i4, int i5, TextUtils.TruncateAt truncateAt, int i6, int i7, int i8, int i9, int i10) {
        float fD = d();
        L0.d dVar = this.f636a;
        L0.a aVar = L0.b.f2490a;
        w wVar = dVar.f2494e.f631c;
        return new E0.A(this.f640e, fD, dVar.f2499j, i4, truncateAt, dVar.f2504o, false, i6, i8, i9, i10, i7, i5, dVar.f2501l);
    }

    public final float b() {
        return this.f639d.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    public final long c(p005b0.d dVar, int i4, C.r rVar) {
        F0.e cVar;
        int i5;
        char c4;
        int[] iArrA;
        RectF rectFD = AbstractC0514p.D(dVar);
        int i6 = (!(i4 == 0) && i4 == 1) ? 1 : 0;
        C0042a c0042a = new C0042a(0, rVar);
        int i7 = Build.VERSION.SDK_INT;
        E0.A a3 = this.f639d;
        if (i7 >= 34) {
            a3.getClass();
            iArrA = C0055b.f782a.a(a3, rectFD, i6, c0042a);
            c4 = 1;
        } else {
            p pVarC = a3.c();
            Layout layout = a3.f767f;
            if (i6 == 1) {
                cVar = new A.A(layout.getText(), a3.j(), 2);
            } else {
                CharSequence text = layout.getText();
                cVar = i7 >= 29 ? new F0.c(text, a3.f762a) : new F0.d(text);
            }
            F0.e eVar = cVar;
            int lineForVertical = layout.getLineForVertical((int) rectFD.top);
            if (rectFD.top <= a3.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < a3.f768g) {
                int i8 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFD.bottom);
                if (lineForVertical2 != 0 || rectFD.bottom >= a3.g(0)) {
                    int iD = E0.v.d(a3, layout, pVarC, i8, rectFD, eVar, c0042a, true);
                    while (true) {
                        i5 = i8;
                        if (iD != -1 || i5 >= lineForVertical2) {
                            break;
                        }
                        i8 = i5 + 1;
                        iD = E0.v.d(a3, layout, pVarC, i8, rectFD, eVar, c0042a, true);
                    }
                    if (iD == -1) {
                        c4 = 1;
                        iArrA = null;
                    } else {
                        int i9 = i5;
                        int i10 = iD;
                        int iD2 = E0.v.d(a3, layout, pVarC, lineForVertical2, rectFD, eVar, c0042a, false);
                        int i11 = lineForVertical2;
                        while (iD2 == -1) {
                            int i12 = i9;
                            if (i12 >= i11) {
                                break;
                            }
                            int i13 = i11 - 1;
                            iD2 = E0.v.d(a3, layout, pVarC, i13, rectFD, eVar, c0042a, false);
                            i9 = i12;
                            i11 = i13;
                        }
                        if (iD2 == -1) {
                            iArrA = null;
                            c4 = 1;
                        } else {
                            c4 = 1;
                            iArrA = new int[]{eVar.n(i10 + 1), eVar.p(iD2 - 1)};
                        }
                    }
                } else {
                    c4 = 1;
                    iArrA = null;
                }
            } else {
                c4 = 1;
                iArrA = null;
            }
        }
        return iArrA == null ? I.f625b : p046m0.d.p(iArrA[0], iArrA[c4]);
    }

    public final float d() {
        return P0.a.h(this.f638c);
    }

    public final void e(p009c0.r rVar) {
        Canvas canvasA = AbstractC0502d.a(rVar);
        E0.A a3 = this.f639d;
        if (a3.f765d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, d(), b());
        }
        if (canvasA.getClipBounds(a3.f777p)) {
            int i4 = a3.f769h;
            if (i4 != 0) {
                canvasA.translate(0.0f, i4);
            }
            E0.z zVar = E0.B.f779a;
            zVar.f827a = canvasA;
            a3.f767f.draw(zVar);
            if (i4 != 0) {
                canvasA.translate(0.0f, (-1) * i4);
            }
        }
        if (a3.f765d) {
            canvasA.restore();
        }
    }

    public final void f(p009c0.r rVar, long j4, O o4, O0.h hVar, p015e0.c cVar, int i4) {
        L0.d dVar = this.f636a;
        L0.f fVar = dVar.f2499j;
        int i5 = fVar.f2510c;
        fVar.d(j4);
        fVar.f(o4);
        fVar.g(hVar);
        fVar.e(cVar);
        fVar.b(i4);
        e(rVar);
        dVar.f2499j.b(i5);
    }

    public final void g(p009c0.r rVar, AbstractC0514p abstractC0514p, float f4, O o4, O0.h hVar, p015e0.c cVar, int i4) {
        L0.f fVar = this.f636a.f2499j;
        int i5 = fVar.f2510c;
        fVar.c(abstractC0514p, p3.d.m(d(), b()), f4);
        fVar.f(o4);
        fVar.g(hVar);
        fVar.e(cVar);
        fVar.b(i4);
        e(rVar);
        fVar.b(i5);
    }
}
