package E0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f763b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F0.f f766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout f767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final G0.g[] f776o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public D0.p f778q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f764c = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f777p = new Rect();

    /* JADX WARN: Code duplicated, block: B:88:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01dd  */
    public A(CharSequence charSequence, float f4, TextPaint textPaint, int i4, TextUtils.TruncateAt truncateAt, int i5, boolean z3, int i6, int i7, int i8, int i9, int i10, int i11, n nVar) {
        boolean z4;
        q qVar;
        Layout layoutA;
        long j4;
        G0.g[] gVarArr;
        int i12;
        Paint.FontMetricsInt fontMetricsInt;
        boolean zA;
        BoringLayout boringLayoutA;
        this.f762a = textPaint;
        this.f763b = z3;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = B.a(i5);
        Layout.Alignment alignment = y.f825a;
        Layout.Alignment alignment2 = i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? Layout.Alignment.ALIGN_NORMAL : y.f826b : y.f825a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z5 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, G0.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = nVar.a();
            double d4 = f4;
            int iCeil = (int) Math.ceil(d4);
            q qVar2 = v.f803a;
            if (metricsA == null || nVar.b() > f4 || z5) {
                z4 = true;
                this.f773l = false;
                qVar = qVar2;
                layoutA = qVar.a(new x(charSequence, 0, charSequence.length(), textPaint, iCeil, textDirectionHeuristicA, alignment2, i6, truncateAt, (int) Math.ceil(d4), 1.0f, 0.0f, i11, z3, true, i7, i8, i9, i10, null, null));
            } else {
                this.f773l = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    z4 = true;
                    boringLayoutA = c.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z3, true, truncateAt, iCeil);
                } else {
                    z4 = true;
                    boringLayoutA = d.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z3, truncateAt, iCeil);
                }
                layoutA = boringLayoutA;
                qVar = qVar2;
            }
            this.f767f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i6);
            this.f768g = iMin;
            int i13 = iMin - 1;
            this.f765d = iMin >= i6 && (layoutA.getEllipsisCount(i13) > 0 || layoutA.getLineEnd(i13) != charSequence.length());
            long j5 = B.f780b;
            if (z3) {
                j4 = j5;
            } else {
                if (this.f773l) {
                    zA = Build.VERSION.SDK_INT >= 33 ? c.c((BoringLayout) layoutA) : false;
                } else {
                    StaticLayout staticLayout = (StaticLayout) layoutA;
                    int i14 = Build.VERSION.SDK_INT;
                    zA = i14 >= 33 ? u.a(staticLayout) : i14 >= 28 ? z4 : false;
                }
                if (zA) {
                    j4 = j5;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    Rect rectA = v.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    int i15 = rectA.top;
                    int topPadding = i15 < lineAscent ? lineAscent - i15 : layoutA.getTopPadding();
                    rectA = iMin != 1 ? v.a(paint, text, layoutA.getLineStart(i13), layoutA.getLineEnd(i13)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i13);
                    int i16 = rectA.bottom;
                    int bottomPadding = i16 > lineDescent ? i16 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        j4 = j5;
                    } else {
                        j4 = (((long) bottomPadding) & 4294967295L) | (((long) topPadding) << 32);
                    }
                }
            }
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text2 = layoutA.getText();
                E2.l.c("null cannot be cast to non-null type android.text.Spanned", text2);
                if (v.e((Spanned) text2, G0.g.class) || layoutA.getText().length() <= 0) {
                    CharSequence text3 = layoutA.getText();
                    E2.l.c("null cannot be cast to non-null type android.text.Spanned", text3);
                    gVarArr = (G0.g[]) ((Spanned) text3).getSpans(0, layoutA.getText().length(), G0.g.class);
                } else {
                    gVarArr = null;
                }
            } else {
                gVarArr = null;
            }
            this.f776o = gVarArr;
            if (gVarArr != null) {
                int iMax = 0;
                int iMax2 = 0;
                for (G0.g gVar : gVarArr) {
                    int i17 = gVar.f1300j;
                    iMax = i17 < 0 ? Math.max(iMax, Math.abs(i17)) : iMax;
                    int i18 = gVar.f1301k;
                    if (i18 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i18));
                    }
                }
                j5 = (iMax == 0 && iMax2 == 0) ? B.f780b : (((long) iMax) << 32) | (((long) iMax2) & 4294967295L);
            }
            this.f769h = Math.max((int) (j4 >> 32), (int) (j5 >> 32));
            this.f770i = Math.max((int) (j4 & 4294967295L), (int) (j5 & 4294967295L));
            TextPaint textPaint2 = this.f762a;
            G0.g[] gVarArr2 = this.f776o;
            int i19 = this.f768g - 1;
            Layout layout = this.f767f;
            if (layout.getLineStart(i19) != layout.getLineEnd(i19) || gVarArr2 == null || gVarArr2.length == 0) {
                i12 = 0;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (gVarArr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                G0.g gVar2 = gVarArr2[0];
                spannableString.setSpan(new G0.g(gVar2.f1291a, spannableString.length(), (i19 == 0 || !gVar2.f1294d) ? gVar2.f1294d : false, gVar2.f1294d, gVar2.f1295e), 0, spannableString.length(), 33);
                i12 = 0;
                StaticLayout staticLayoutA = qVar.a(new x(spannableString, 0, spannableString.length(), textPaint2, Log.LOG_LEVEL_OFF, textDirectionHeuristicA, l.f791a, Log.LOG_LEVEL_OFF, null, Log.LOG_LEVEL_OFF, 1.0f, 0.0f, 0, this.f763b, this.f764c, 0, 0, 0, 0, null, null));
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
                fontMetricsInt.top = staticLayoutA.getLineTop(0);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
            }
            this.f775n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i13) - g(i13))) : i12;
            this.f774m = fontMetricsInt;
            Layout layout2 = this.f767f;
            this.f771j = p046m0.d.N(layout2, i13, layout2.getPaint());
            Layout layout3 = this.f767f;
            this.f772k = p046m0.d.O(layout3, i13, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z3 = this.f765d;
        Layout layout = this.f767f;
        return (z3 ? layout.getLineBottom(this.f768g - 1) : layout.getHeight()) + this.f769h + this.f770i + this.f775n;
    }

    public final float b(int i4) {
        if (i4 == this.f768g - 1) {
            return this.f771j + this.f772k;
        }
        return 0.0f;
    }

    public final D0.p c() {
        D0.p pVar = this.f778q;
        if (pVar != null) {
            return pVar;
        }
        Layout layout = this.f767f;
        D0.p pVar2 = new D0.p();
        pVar2.f688e = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iD0 = N2.o.D0(((Layout) pVar2.f688e).getText(), '\n', length, false, 4);
            length = iD0 < 0 ? ((Layout) pVar2.f688e).getText().length() : iD0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) pVar2.f688e).getText().length());
        pVar2.f687d = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(null);
        }
        pVar2.f689f = arrayList2;
        pVar2.f690g = new boolean[((ArrayList) pVar2.f687d).size()];
        ((ArrayList) pVar2.f687d).size();
        this.f778q = pVar2;
        return pVar2;
    }

    public final float d(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f769h + ((i4 != this.f768g + (-1) || (fontMetricsInt = this.f774m) == null) ? this.f767f.getLineBaseline(i4) : g(i4) - fontMetricsInt.ascent);
    }

    public final float e(int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        int i5 = this.f768g;
        int i6 = i5 - 1;
        Layout layout = this.f767f;
        if (i4 != i6 || (fontMetricsInt = this.f774m) == null) {
            return this.f769h + layout.getLineBottom(i4) + (i4 == i5 + (-1) ? this.f770i : 0);
        }
        return layout.getLineBottom(i4 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i4) {
        Layout layout = this.f767f;
        return layout.getEllipsisStart(i4) == 0 ? layout.getLineEnd(i4) : layout.getText().length();
    }

    public final float g(int i4) {
        return this.f767f.getLineTop(i4) + (i4 == 0 ? 0 : this.f769h);
    }

    public final float h(int i4, boolean z3) {
        return b(this.f767f.getLineForOffset(i4)) + c().k(true, i4, z3);
    }

    public final float i(int i4, boolean z3) {
        return b(this.f767f.getLineForOffset(i4)) + c().k(false, i4, z3);
    }

    public final F0.f j() {
        F0.f fVar = this.f766e;
        if (fVar != null) {
            return fVar;
        }
        Layout layout = this.f767f;
        F0.f fVar2 = new F0.f(layout.getText(), layout.getText().length(), this.f762a.getTextLocale());
        this.f766e = fVar2;
        return fVar2;
    }
}
