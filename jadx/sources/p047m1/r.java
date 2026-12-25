package p047m1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import p028h1.C0603m;
import p051n1.a;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class r extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f8999b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextPaint f9002e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f8998a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f9000c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9001d = 1.0f;

    public r(q qVar) {
        l.w("rasterizer cannot be null", qVar);
        this.f8999b = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f4, int i6, int i7, int i8, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i4, i5, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f9002e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f9002e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint2);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint2 instanceof TextPaint) {
                    textPaint = (TextPaint) paint2;
                }
            } else if (paint2 instanceof TextPaint) {
                textPaint = (TextPaint) paint2;
            }
        } else if (paint2 instanceof TextPaint) {
            textPaint = (TextPaint) paint2;
        }
        if (textPaint != null && textPaint.bgColor != 0) {
            int color = textPaint.getColor();
            Paint.Style style = textPaint.getStyle();
            textPaint.setColor(textPaint.bgColor);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawRect(f4, i6, f4 + this.f9000c, i8, textPaint);
            textPaint.setStyle(style);
            textPaint.setColor(color);
        }
        h.a().getClass();
        float f5 = i7;
        if (textPaint != null) {
            paint2 = textPaint;
        }
        q qVar = this.f8999b;
        C0603m c0603m = qVar.f8996b;
        Typeface typeface = (Typeface) c0603m.f8136g;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c0603m.f8134e, qVar.f8995a * 2, 2, f4, f5, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f8998a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        q qVar = this.f8999b;
        a aVarC = qVar.c();
        int iA = aVarC.a(14);
        this.f9001d = fAbs / (iA != 0 ? ((ByteBuffer) aVarC.f9136g).getShort(iA + aVarC.f9133d) : (short) 0);
        a aVarC2 = qVar.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) aVarC2.f9136g).getShort(iA2 + aVarC2.f9133d);
        }
        a aVarC3 = qVar.c();
        int iA3 = aVarC3.a(12);
        short s3 = (short) ((iA3 != 0 ? ((ByteBuffer) aVarC3.f9136g).getShort(iA3 + aVarC3.f9133d) : (short) 0) * this.f9001d);
        this.f9000c = s3;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s3;
    }
}
