package T2;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3442b;

    public N(long j4, long j5) {
        this.f3441a = j4;
        this.f3442b = j5;
        if (j4 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j4 + " ms) cannot be negative").toString());
        }
        if (j5 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j5 + " ms) cannot be negative").toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof N) {
            N n4 = (N) obj;
            if (this.f3441a == n4.f3441a && this.f3442b == n4.f3442b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3442b) + (Long.hashCode(this.f3441a) * 31);
    }

    public final String toString() {
        p071s2.b bVar = new p071s2.b(2);
        long j4 = this.f3441a;
        if (j4 > 0) {
            bVar.add("stopTimeout=" + j4 + "ms");
        }
        long j5 = this.f3442b;
        if (j5 < Long.MAX_VALUE) {
            bVar.add("replayExpiration=" + j5 + "ms");
        }
        return B.j.m(new StringBuilder("SharingStarted.WhileSubscribed("), p067r2.l.M(p016e1.f.f(bVar), null, null, null, null, 63), ')');
    }
}
