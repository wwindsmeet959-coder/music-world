package O0;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f2704c = new m(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2706b;

    public m(float f4, float f5) {
        this.f2705a = f4;
        this.f2706b = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f2705a == mVar.f2705a && this.f2706b == mVar.f2706b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2706b) + (Float.hashCode(this.f2705a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f2705a);
        sb.append(", skewX=");
        return p046m0.a.f(sb, this.f2706b, ')');
    }
}
