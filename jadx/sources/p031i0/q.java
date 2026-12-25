package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class q extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8541d;

    public q(float f4, float f5) {
        super(false, 1, true);
        this.f8540c = f4;
        this.f8541d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Float.compare(this.f8540c, qVar.f8540c) == 0 && Float.compare(this.f8541d, qVar.f8541d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8541d) + (Float.hashCode(this.f8540c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f8540c);
        sb.append(", y=");
        return a.f(sb, this.f8541d, ')');
    }
}
