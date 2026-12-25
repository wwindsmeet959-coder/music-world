package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class n extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8531d;

    public n(float f4, float f5) {
        super(false, 3, false);
        this.f8530c = f4;
        this.f8531d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Float.compare(this.f8530c, nVar.f8530c) == 0 && Float.compare(this.f8531d, nVar.f8531d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8531d) + (Float.hashCode(this.f8530c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f8530c);
        sb.append(", y=");
        return a.f(sb, this.f8531d, ')');
    }
}
