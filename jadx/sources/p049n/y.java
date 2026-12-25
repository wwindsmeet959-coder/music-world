package p049n;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9110c;

    public y(float f4, float f5, long j4) {
        this.f9108a = f4;
        this.f9109b = f5;
        this.f9110c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Float.compare(this.f9108a, yVar.f9108a) == 0 && Float.compare(this.f9109b, yVar.f9109b) == 0 && this.f9110c == yVar.f9110c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9110c) + a.a(this.f9109b, Float.hashCode(this.f9108a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f9108a + ", distance=" + this.f9109b + ", duration=" + this.f9110c + ')';
    }
}
