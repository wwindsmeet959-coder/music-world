package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class l extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8527c;

    public l(float f4) {
        super(false, 3, false);
        this.f8527c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f8527c, ((l) obj).f8527c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8527c);
    }

    public final String toString() {
        return a.f(new StringBuilder("HorizontalTo(x="), this.f8527c, ')');
    }
}
