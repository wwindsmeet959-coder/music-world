package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class z extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8570c;

    public z(float f4) {
        super(false, 3, false);
        this.f8570c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Float.compare(this.f8570c, ((z) obj).f8570c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8570c);
    }

    public final String toString() {
        return a.f(new StringBuilder("RelativeVerticalTo(dy="), this.f8570c, ')');
    }
}
