package p049n;

import p046m0.a;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0635a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9030b;

    public C0635a(float f4, float f5) {
        this.f9029a = f4;
        this.f9030b = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0635a)) {
            return false;
        }
        C0635a c0635a = (C0635a) obj;
        return Float.compare(this.f9029a, c0635a.f9029a) == 0 && Float.compare(this.f9030b, c0635a.f9030b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9030b) + (Float.hashCode(this.f9029a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f9029a);
        sb.append(", velocityCoefficient=");
        return a.f(sb, this.f9030b, ')');
    }
}
