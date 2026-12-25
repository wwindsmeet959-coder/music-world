package p080v;

import B.j;

/* JADX INFO: renamed from: v.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0852m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11639b;

    public C0852m(int i4, int i5) {
        this.f11638a = i4;
        this.f11639b = i5;
        if (i4 < 0) {
            throw new IllegalArgumentException("negative start index");
        }
        if (i5 < i4) {
            throw new IllegalArgumentException("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0852m)) {
            return false;
        }
        C0852m c0852m = (C0852m) obj;
        return this.f11638a == c0852m.f11638a && this.f11639b == c0852m.f11639b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11639b) + (Integer.hashCode(this.f11638a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f11638a);
        sb.append(", end=");
        return j.l(sb, this.f11639b, ')');
    }
}
