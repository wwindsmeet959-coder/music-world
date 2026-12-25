package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class x extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8567f;

    public x(float f4, float f5, float f6, float f7) {
        super(true, 2, false);
        this.f8564c = f4;
        this.f8565d = f5;
        this.f8566e = f6;
        this.f8567f = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f8564c, xVar.f8564c) == 0 && Float.compare(this.f8565d, xVar.f8565d) == 0 && Float.compare(this.f8566e, xVar.f8566e) == 0 && Float.compare(this.f8567f, xVar.f8567f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8567f) + a.a(this.f8566e, a.a(this.f8565d, Float.hashCode(this.f8564c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        sb.append(this.f8564c);
        sb.append(", dy1=");
        sb.append(this.f8565d);
        sb.append(", dx2=");
        sb.append(this.f8566e);
        sb.append(", dy2=");
        return a.f(sb, this.f8567f, ')');
    }
}
