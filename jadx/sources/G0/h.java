package G0;

import E2.l;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint.FontMetricsInt f1302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1305d;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f1302a;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        l.i("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.f1305d) {
            return this.f1304c;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i4, int i5, float f4, int i6, int i7, int i8, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        this.f1305d = true;
        paint.getTextSize();
        this.f1302a = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        this.f1303b = (int) Math.ceil(0.0f);
        this.f1304c = (int) Math.ceil(0.0f);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            if (fontMetricsInt.ascent > (-b())) {
                fontMetricsInt.ascent = -b();
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        if (this.f1305d) {
            return this.f1303b;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }
}
