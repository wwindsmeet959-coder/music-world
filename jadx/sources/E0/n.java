package E0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f798d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f799e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f801g;

    public n(CharSequence charSequence, TextPaint textPaint, int i4) {
        this.f795a = charSequence;
        this.f796b = textPaint;
        this.f797c = i4;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f801g) {
            TextDirectionHeuristic textDirectionHeuristicA = B.a(this.f797c);
            int i4 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f795a;
            TextPaint textPaint = this.f796b;
            this.f800f = i4 >= 33 ? c.b(charSequence, textPaint, textDirectionHeuristicA) : d.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f801g = true;
        }
        return this.f800f;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    public final float b() {
        if (!Float.isNaN(this.f798d)) {
            return this.f798d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.f796b;
        CharSequence charSequence = this.f795a;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (v.e(spanned, G0.f.class) || v.e(spanned, G0.e.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f798d = fCeil;
        return fCeil;
    }
}
