package Q;

import B.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2889a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f2889a == ((a) obj).f2889a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2889a);
    }

    public final String toString() {
        return j.l(new StringBuilder("DeltaCounter(count="), this.f2889a, ')');
    }
}
