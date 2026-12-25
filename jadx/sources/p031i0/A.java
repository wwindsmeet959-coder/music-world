package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class A extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8383c;

    public A(float f4) {
        super(false, 3, false);
        this.f8383c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && Float.compare(this.f8383c, ((A) obj).f8383c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8383c);
    }

    public final String toString() {
        return a.f(new StringBuilder("VerticalTo(y="), this.f8383c, ')');
    }
}
