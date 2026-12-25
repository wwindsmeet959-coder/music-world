package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class k extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8526h;

    public k(float f4, float f5, float f6, float f7, float f8, float f9) {
        super(true, 2, false);
        this.f8521c = f4;
        this.f8522d = f5;
        this.f8523e = f6;
        this.f8524f = f7;
        this.f8525g = f8;
        this.f8526h = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f8521c, kVar.f8521c) == 0 && Float.compare(this.f8522d, kVar.f8522d) == 0 && Float.compare(this.f8523e, kVar.f8523e) == 0 && Float.compare(this.f8524f, kVar.f8524f) == 0 && Float.compare(this.f8525g, kVar.f8525g) == 0 && Float.compare(this.f8526h, kVar.f8526h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8526h) + a.a(this.f8525g, a.a(this.f8524f, a.a(this.f8523e, a.a(this.f8522d, Float.hashCode(this.f8521c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CurveTo(x1=");
        sb.append(this.f8521c);
        sb.append(", y1=");
        sb.append(this.f8522d);
        sb.append(", x2=");
        sb.append(this.f8523e);
        sb.append(", y2=");
        sb.append(this.f8524f);
        sb.append(", x3=");
        sb.append(this.f8525g);
        sb.append(", y3=");
        return a.f(sb, this.f8526h, ')');
    }
}
