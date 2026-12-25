package E0;

import D0.C0042a;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.text.Bidi;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f803a = new q();

    public static final Rect a(TextPaint textPaint, CharSequence charSequence, int i4, int i5) {
        int i6 = i4;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i6 - 1, i5, MetricAffectingSpan.class) != i5) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i6 < i5) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i6, i5, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i6, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        p.a(textPaint2, charSequence, i6, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i6, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i6 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            p.a(textPaint, charSequence, i6, i5, rect3);
        } else {
            textPaint.getTextBounds(charSequence.toString(), i6, i5, rect3);
        }
        return rect3;
    }

    public static final float b(int i4, int i5, float[] fArr) {
        return fArr[((i4 - i5) * 2) + 1];
    }

    public static final int c(Layout layout, int i4, boolean z3) {
        if (i4 <= 0) {
            return 0;
        }
        if (i4 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i4);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart != i4 && lineEnd != i4) {
            return lineForOffset;
        }
        if (lineStart == i4) {
            return z3 ? lineForOffset - 1 : lineForOffset;
        }
        return z3 ? lineForOffset : lineForOffset + 1;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0262 A[EDGE_INSN: B:143:0x0262->B:170:0x02bf BREAK  A[LOOP:5: B:153:0x027e->B:204:0x027e]] */
    public static final int d(A a3, Layout layout, D0.p pVar, int i4, RectF rectF, F0.e eVar, C0042a c0042a, boolean z3) {
        m[] mVarArr;
        int i5;
        m[] mVarArr2;
        int i6;
        int i7;
        int iP;
        int i8;
        int iN;
        Bidi bidiCreateLineBidi;
        boolean z4;
        float fA;
        float fA2;
        int lineTop = layout.getLineTop(i4);
        int lineBottom = layout.getLineBottom(i4);
        int lineStart = layout.getLineStart(i4);
        int lineEnd = layout.getLineEnd(i4);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i9 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i9];
        Layout layout2 = a3.f767f;
        int lineStart2 = layout2.getLineStart(i4);
        int iF = a3.f(i4);
        if (i9 < (iF - lineStart2) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        A0.k kVar = new A0.k(a3);
        boolean z5 = false;
        boolean z6 = layout2.getParagraphDirection(i4) == 1;
        int i10 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z6 && !zIsRtlCharAt) {
                fA = kVar.a(lineStart2, z5, z5, true);
                fA2 = kVar.a(lineStart2 + 1, true, true, true);
                z4 = z6;
            } else if (z6 && zIsRtlCharAt) {
                z4 = z6;
                fA2 = kVar.a(lineStart2, false, false, false);
                fA = kVar.a(lineStart2 + 1, true, true, false);
            } else {
                z4 = z6;
                if (zIsRtlCharAt) {
                    float fA3 = kVar.a(lineStart2, false, false, true);
                    fA = kVar.a(lineStart2 + 1, true, true, true);
                    fA2 = fA3;
                } else {
                    fA = kVar.a(lineStart2, false, false, false);
                    fA2 = kVar.a(lineStart2 + 1, true, true, false);
                }
            }
            fArr[i10] = fA;
            fArr[i10 + 1] = fA2;
            i10 += 2;
            lineStart2++;
            z6 = z4;
            z5 = false;
        }
        Layout layout3 = (Layout) pVar.f688e;
        int lineStart3 = layout3.getLineStart(i4);
        int lineEnd2 = layout3.getLineEnd(i4);
        int iL = pVar.l(lineStart3, false);
        int iM = pVar.m(iL);
        int i11 = lineStart3 - iM;
        int i12 = lineEnd2 - iM;
        Bidi bidiF = pVar.f(iL);
        if (bidiF == null || (bidiCreateLineBidi = bidiF.createLineBidi(i11, i12)) == null) {
            mVarArr = new m[]{new m(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            mVarArr = new m[runCount];
            int i13 = 0;
            while (i13 < runCount) {
                int i14 = runCount;
                mVarArr[i13] = new m(bidiCreateLineBidi.getRunStart(i13) + lineStart3, bidiCreateLineBidi.getRunLimit(i13) + lineStart3, bidiCreateLineBidi.getRunLevel(i13) % 2 == 1);
                i13++;
                runCount = i14;
            }
        }
        K2.b dVar = z3 ? new K2.d(0, mVarArr.length - 1, 1) : new K2.b(mVarArr.length - 1, 0, -1);
        int i15 = dVar.f2462d;
        int i16 = dVar.f2463e;
        int i17 = dVar.f2464f;
        if ((i17 <= 0 || i15 > i16) && (i17 >= 0 || i16 > i15)) {
            return -1;
        }
        while (true) {
            m mVar = mVarArr[i15];
            boolean z7 = mVar.f794c;
            int iD = mVar.f792a;
            int iF2 = mVar.f793b;
            float f4 = z7 ? fArr[((iF2 - 1) - lineStart) * 2] : fArr[(iD - lineStart) * 2];
            float fB = z7 ? b(iD, lineStart, fArr) : b(iF2 - 1, lineStart, fArr);
            boolean z8 = mVar.f794c;
            if (z3) {
                float f5 = rectF.left;
                if (fB >= f5) {
                    mVarArr2 = mVarArr;
                    float f6 = rectF.right;
                    if (f4 <= f6) {
                        if ((z8 || f5 > f4) && (!z8 || f6 < fB)) {
                            int i18 = iD;
                            i8 = iF2;
                            while (true) {
                                i5 = i17;
                                if (i8 - i18 <= 1) {
                                    break;
                                }
                                int i19 = (i8 + i18) / 2;
                                float f7 = fArr[(i19 - lineStart) * 2];
                                if ((z8 || f7 <= rectF.left) && (!z8 || f7 >= rectF.right)) {
                                    i18 = i19;
                                } else {
                                    i8 = i19;
                                }
                                i17 = i5;
                            }
                            if (!z8) {
                                i8 = i18;
                            }
                        } else {
                            i5 = i17;
                            i8 = iD;
                        }
                        int iP2 = eVar.p(i8);
                        if (iP2 != -1 && (iN = eVar.n(iP2)) < iF2) {
                            if (iN >= iD) {
                                iD = iN;
                            }
                            if (iP2 > iF2) {
                                iP2 = iF2;
                            }
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int iP3 = iP2;
                            while (true) {
                                rectF2.left = z8 ? fArr[((iP3 - 1) - lineStart) * 2] : fArr[(iD - lineStart) * 2];
                                rectF2.right = z8 ? b(iD, lineStart, fArr) : b(iP3 - 1, lineStart, fArr);
                                if (((Boolean) c0042a.invoke(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iD = eVar.D(iD);
                                if (iD != -1 && iD < iF2) {
                                    iP3 = eVar.p(iD);
                                    if (iP3 > iF2) {
                                        iP3 = iF2;
                                    }
                                }
                            }
                        }
                    } else {
                        i5 = i17;
                    }
                } else {
                    i5 = i17;
                    mVarArr2 = mVarArr;
                }
                iD = -1;
                break;
            } else {
                i5 = i17;
                mVarArr2 = mVarArr;
                float f8 = rectF.left;
                if (fB < f8) {
                    i6 = -1;
                    break;
                }
                float f9 = rectF.right;
                if (f4 <= f9) {
                    if ((z8 || f9 < fB) && (!z8 || f8 > f4)) {
                        int i20 = iD;
                        int i21 = iF2;
                        while (i21 - i20 > 1) {
                            int i22 = (i21 + i20) / 2;
                            float f10 = fArr[(i22 - lineStart) * 2];
                            int i23 = i21;
                            if ((z8 || f10 <= rectF.right) && (!z8 || f10 >= rectF.left)) {
                                i21 = i23;
                                i20 = i22;
                            } else {
                                i21 = i22;
                            }
                        }
                        i7 = z8 ? i21 : i20;
                    } else {
                        i7 = iF2 - 1;
                    }
                    int iN2 = eVar.n(i7 + 1);
                    if (iN2 == -1 || (iP = eVar.p(iN2)) <= iD) {
                        i6 = -1;
                        break;
                    }
                    if (iN2 < iD) {
                        iN2 = iD;
                    }
                    if (iP <= iF2) {
                        iF2 = iP;
                    }
                    RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iN3 = iN2;
                    while (true) {
                        rectF3.left = z8 ? fArr[((iF2 - 1) - lineStart) * 2] : fArr[(iN3 - lineStart) * 2];
                        rectF3.right = z8 ? b(iN3, lineStart, fArr) : b(iF2 - 1, lineStart, fArr);
                        if (((Boolean) c0042a.invoke(rectF3, rectF)).booleanValue()) {
                            i6 = iF2;
                            break;
                        }
                        iF2 = eVar.F(iF2);
                        if (iF2 == -1 || iF2 <= iD) {
                            i6 = -1;
                            break;
                        }
                        iN3 = eVar.n(iF2);
                        if (iN3 < iD) {
                            iN3 = iD;
                        }
                    }
                } else {
                    i6 = -1;
                    break;
                }
                iD = i6;
            }
            if (iD >= 0) {
                return iD;
            }
            if (i15 == i16) {
                return -1;
            }
            i15 += i5;
            mVarArr = mVarArr2;
            i17 = i5;
        }
    }

    public static final boolean e(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
