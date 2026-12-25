package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class v extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8559d;

    public v(float f4, float f5) {
        super(false, 3, false);
        this.f8558c = f4;
        this.f8559d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(this.f8558c, vVar.f8558c) == 0 && Float.compare(this.f8559d, vVar.f8559d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8559d) + (Float.hashCode(this.f8558c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f8558c);
        sb.append(", dy=");
        return a.f(sb, this.f8559d, ')');
    }
}
