package O0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f2689c = new e(d.f2687b, 17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2691b;

    public e(float f4, int i4) {
        this.f2690a = f4;
        this.f2691b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        float f4 = eVar.f2690a;
        float f5 = d.f2686a;
        return Float.compare(this.f2690a, f4) == 0 && this.f2691b == eVar.f2691b;
    }

    public final int hashCode() {
        float f4 = d.f2686a;
        return Integer.hashCode(this.f2691b) + (Float.hashCode(this.f2690a) * 31);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f4 = this.f2690a;
        if (f4 == 0.0f) {
            float f5 = d.f2686a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f4 == d.f2686a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f4 == d.f2687b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f4 == d.f2688c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f4 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i4 = this.f2691b;
        if (i4 == 1) {
            str2 = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i4 == 16) {
            str2 = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i4 == 17) {
            str2 = "LineHeightStyle.Trim.Both";
        } else {
            str2 = i4 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }
        sb.append((Object) str2);
        sb.append(')');
        return sb.toString();
    }
}
