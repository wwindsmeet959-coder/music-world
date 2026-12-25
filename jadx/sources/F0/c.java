package F0;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p000a.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextPaint f999m;

    public c(CharSequence charSequence, TextPaint textPaint) {
        this.f998l = charSequence;
        this.f999m = textPaint;
    }

    @Override // p000a.a
    public final int v0(int i4) {
        CharSequence charSequence = this.f998l;
        return this.f999m.getTextRunCursor(charSequence, 0, charSequence.length(), false, i4, 0);
    }

    @Override // p000a.a
    public final int w0(int i4) {
        CharSequence charSequence = this.f998l;
        return this.f999m.getTextRunCursor(charSequence, 0, charSequence.length(), false, i4, 2);
    }
}
