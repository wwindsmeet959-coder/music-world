package p012d0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7488b;

    public s(float f4, float f5) {
        this.f7487a = f4;
        this.f7488b = f5;
    }

    public final float[] a() {
        float f4 = this.f7487a;
        float f5 = this.f7488b;
        return new float[]{f4 / f5, 1.0f, ((1.0f - f4) - f5) / f5};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Float.compare(this.f7487a, sVar.f7487a) == 0 && Float.compare(this.f7488b, sVar.f7488b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7488b) + (Float.hashCode(this.f7487a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f7487a);
        sb.append(", y=");
        return a.f(sb, this.f7488b, ')');
    }
}
