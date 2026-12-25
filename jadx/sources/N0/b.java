package N0;

import A.z;
import J.C0103d;
import J.C0116j0;
import J.G;
import J.W;
import L0.k;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p005b0.f;
import p009c0.N;

/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f2588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0116j0 f2590c = C0103d.N(new f(9205357640488583168L), W.f1975i);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f2591d = C0103d.F(new z(13, this));

    public b(N n4, float f4) {
        this.f2588a = n4;
        this.f2589b = f4;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        k.b(textPaint, this.f2589b);
        textPaint.setShader((Shader) this.f2591d.getValue());
    }
}
