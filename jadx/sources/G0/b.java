package G0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1287b;

    public /* synthetic */ b(int i4, Object obj) {
        this.f1286a = i4;
        this.f1287b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f1286a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f1287b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f1287b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f1286a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f1287b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f1287b);
                break;
        }
    }
}
