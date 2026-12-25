package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class p extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8539f;

    public p(float f4, float f5, float f6, float f7) {
        super(true, 2, false);
        this.f8536c = f4;
        this.f8537d = f5;
        this.f8538e = f6;
        this.f8539f = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f8536c, pVar.f8536c) == 0 && Float.compare(this.f8537d, pVar.f8537d) == 0 && Float.compare(this.f8538e, pVar.f8538e) == 0 && Float.compare(this.f8539f, pVar.f8539f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8539f) + a.a(this.f8538e, a.a(this.f8537d, Float.hashCode(this.f8536c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveCurveTo(x1=");
        sb.append(this.f8536c);
        sb.append(", y1=");
        sb.append(this.f8537d);
        sb.append(", x2=");
        sb.append(this.f8538e);
        sb.append(", y2=");
        return a.f(sb, this.f8539f, ')');
    }
}
