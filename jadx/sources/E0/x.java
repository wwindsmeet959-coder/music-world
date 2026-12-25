package E0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f824u;

    public x(CharSequence charSequence, int i4, int i5, TextPaint textPaint, int i6, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i7, TextUtils.TruncateAt truncateAt, int i8, float f4, float f5, int i9, boolean z3, boolean z4, int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2) {
        this.f804a = charSequence;
        this.f805b = i4;
        this.f806c = i5;
        this.f807d = textPaint;
        this.f808e = i6;
        this.f809f = textDirectionHeuristic;
        this.f810g = alignment;
        this.f811h = i7;
        this.f812i = truncateAt;
        this.f813j = i8;
        this.f814k = f4;
        this.f815l = f5;
        this.f816m = i9;
        this.f817n = z3;
        this.f818o = z4;
        this.f819p = i10;
        this.f820q = i11;
        this.f821r = i12;
        this.f822s = i13;
        this.f823t = iArr;
        this.f824u = iArr2;
        if (i4 < 0 || i4 > i5) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i5 < 0 || i5 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("invalid lineSpacingMultiplier value");
        }
    }
}
