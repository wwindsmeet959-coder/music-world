package G0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class g implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1296f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1297g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1298h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1299i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1301k;

    public g(float f4, int i4, boolean z3, boolean z4, float f5) {
        this.f1291a = f4;
        this.f1292b = i4;
        this.f1293c = z3;
        this.f1294d = z4;
        this.f1295e = f5;
        if ((0.0f > f5 || f5 > 1.0f) && f5 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i4, int i5, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        int i8 = fontMetricsInt.descent;
        int i9 = fontMetricsInt.ascent;
        if (i8 - i9 <= 0) {
            return;
        }
        boolean z3 = i4 == 0;
        boolean z4 = i5 == this.f1292b;
        boolean z5 = this.f1294d;
        boolean z6 = this.f1293c;
        if (z3 && z4 && z6 && z5) {
            return;
        }
        if (this.f1296f == Integer.MIN_VALUE) {
            int i10 = i8 - i9;
            int iCeil = (int) Math.ceil(this.f1291a);
            int i11 = iCeil - i10;
            float fAbs = this.f1295e;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i11 <= 0 ? Math.ceil(i11 * fAbs) : Math.ceil((1.0f - fAbs) * i11));
            int i12 = fontMetricsInt.descent;
            int i13 = iCeil2 + i12;
            this.f1298h = i13;
            int i14 = i13 - iCeil;
            this.f1297g = i14;
            if (z6) {
                i14 = fontMetricsInt.ascent;
            }
            this.f1296f = i14;
            if (z5) {
                i13 = i12;
            }
            this.f1299i = i13;
            this.f1300j = fontMetricsInt.ascent - i14;
            this.f1301k = i13 - i12;
        }
        fontMetricsInt.ascent = z3 ? this.f1296f : this.f1297g;
        fontMetricsInt.descent = z4 ? this.f1299i : this.f1298h;
    }
}
