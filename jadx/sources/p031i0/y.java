package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class y extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8569d;

    public y(float f4, float f5) {
        super(false, 1, true);
        this.f8568c = f4;
        this.f8569d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Float.compare(this.f8568c, yVar.f8568c) == 0 && Float.compare(this.f8569d, yVar.f8569d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8569d) + (Float.hashCode(this.f8568c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        sb.append(this.f8568c);
        sb.append(", dy=");
        return a.f(sb, this.f8569d, ')');
    }
}
