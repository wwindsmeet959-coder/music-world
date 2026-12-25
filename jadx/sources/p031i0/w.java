package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class w extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8563f;

    public w(float f4, float f5, float f6, float f7) {
        super(false, 1, true);
        this.f8560c = f4;
        this.f8561d = f5;
        this.f8562e = f6;
        this.f8563f = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Float.compare(this.f8560c, wVar.f8560c) == 0 && Float.compare(this.f8561d, wVar.f8561d) == 0 && Float.compare(this.f8562e, wVar.f8562e) == 0 && Float.compare(this.f8563f, wVar.f8563f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8563f) + a.a(this.f8562e, a.a(this.f8561d, Float.hashCode(this.f8560c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.f8560c);
        sb.append(", dy1=");
        sb.append(this.f8561d);
        sb.append(", dx2=");
        sb.append(this.f8562e);
        sb.append(", dy2=");
        return a.f(sb, this.f8563f, ')');
    }
}
