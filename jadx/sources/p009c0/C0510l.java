package p009c0;

import android.graphics.ColorFilter;
import p046m0.a;

/* JADX INFO: renamed from: c0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0510l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorFilter f7278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7280c;

    public C0510l(long j4, int i4, ColorFilter colorFilter) {
        this.f7278a = colorFilter;
        this.f7279b = j4;
        this.f7280c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0510l)) {
            return false;
        }
        C0510l c0510l = (C0510l) obj;
        return C0518u.d(this.f7279b, c0510l.f7279b) && AbstractC0514p.o(this.f7280c, c0510l.f7280c);
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Integer.hashCode(this.f7280c) + (Long.hashCode(this.f7279b) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        a.i(this.f7279b, ", blendMode=", sb);
        int i4 = this.f7280c;
        if (AbstractC0514p.o(i4, 0)) {
            str = "Clear";
        } else if (AbstractC0514p.o(i4, 1)) {
            str = "Src";
        } else if (AbstractC0514p.o(i4, 2)) {
            str = "Dst";
        } else if (AbstractC0514p.o(i4, 3)) {
            str = "SrcOver";
        } else if (AbstractC0514p.o(i4, 4)) {
            str = "DstOver";
        } else if (AbstractC0514p.o(i4, 5)) {
            str = "SrcIn";
        } else if (AbstractC0514p.o(i4, 6)) {
            str = "DstIn";
        } else if (AbstractC0514p.o(i4, 7)) {
            str = "SrcOut";
        } else if (AbstractC0514p.o(i4, 8)) {
            str = "DstOut";
        } else if (AbstractC0514p.o(i4, 9)) {
            str = "SrcAtop";
        } else if (AbstractC0514p.o(i4, 10)) {
            str = "DstAtop";
        } else if (AbstractC0514p.o(i4, 11)) {
            str = "Xor";
        } else if (AbstractC0514p.o(i4, 12)) {
            str = "Plus";
        } else if (AbstractC0514p.o(i4, 13)) {
            str = "Modulate";
        } else if (AbstractC0514p.o(i4, 14)) {
            str = "Screen";
        } else if (AbstractC0514p.o(i4, 15)) {
            str = "Overlay";
        } else if (AbstractC0514p.o(i4, 16)) {
            str = "Darken";
        } else if (AbstractC0514p.o(i4, 17)) {
            str = "Lighten";
        } else if (AbstractC0514p.o(i4, 18)) {
            str = "ColorDodge";
        } else if (AbstractC0514p.o(i4, 19)) {
            str = "ColorBurn";
        } else if (AbstractC0514p.o(i4, 20)) {
            str = "HardLight";
        } else if (AbstractC0514p.o(i4, 21)) {
            str = "Softlight";
        } else if (AbstractC0514p.o(i4, 22)) {
            str = "Difference";
        } else if (AbstractC0514p.o(i4, 23)) {
            str = "Exclusion";
        } else if (AbstractC0514p.o(i4, 24)) {
            str = "Multiply";
        } else if (AbstractC0514p.o(i4, 25)) {
            str = "Hue";
        } else if (AbstractC0514p.o(i4, 26)) {
            str = "Saturation";
        } else if (AbstractC0514p.o(i4, 27)) {
            str = "Color";
        } else {
            str = AbstractC0514p.o(i4, 28) ? "Luminosity" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
