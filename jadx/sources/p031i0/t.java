package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class t extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8555c;

    public t(float f4) {
        super(false, 3, false);
        this.f8555c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Float.compare(this.f8555c, ((t) obj).f8555c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8555c);
    }

    public final String toString() {
        return a.f(new StringBuilder("RelativeHorizontalTo(dx="), this.f8555c, ')');
    }
}
