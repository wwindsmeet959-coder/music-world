package G0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class i extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1309d;

    public i(float f4, float f5, float f6, int i4) {
        this.f1306a = i4;
        this.f1307b = f4;
        this.f1308c = f5;
        this.f1309d = f6;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f1309d, this.f1307b, this.f1308c, this.f1306a);
    }
}
