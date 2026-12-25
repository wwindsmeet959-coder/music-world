package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class u extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8557d;

    public u(float f4, float f5) {
        super(false, 3, false);
        this.f8556c = f4;
        this.f8557d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f8556c, uVar.f8556c) == 0 && Float.compare(this.f8557d, uVar.f8557d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8557d) + (Float.hashCode(this.f8556c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeLineTo(dx=");
        sb.append(this.f8556c);
        sb.append(", dy=");
        return a.f(sb, this.f8557d, ')');
    }
}
