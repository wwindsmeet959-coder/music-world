package G0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1285b;

    public /* synthetic */ a(float f4, int i4) {
        this.f1284a = i4;
        this.f1285b = f4;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f1284a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f1285b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f1285b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f1284a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f1285b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f1285b);
                break;
        }
    }
}
