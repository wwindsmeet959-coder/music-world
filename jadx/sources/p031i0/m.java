package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class m extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8529d;

    public m(float f4, float f5) {
        super(false, 3, false);
        this.f8528c = f4;
        this.f8529d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f8528c, mVar.f8528c) == 0 && Float.compare(this.f8529d, mVar.f8529d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8529d) + (Float.hashCode(this.f8528c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f8528c);
        sb.append(", y=");
        return a.f(sb, this.f8529d, ')');
    }
}
