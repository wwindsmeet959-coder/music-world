package K2;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f2469g = new d(1, 0, 1);

    @Override // K2.b
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f2462d == dVar.f2462d) {
                    if (this.f2463e == dVar.f2463e) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // K2.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f2462d * 31) + this.f2463e;
    }

    @Override // K2.b
    public final boolean isEmpty() {
        return this.f2462d > this.f2463e;
    }

    @Override // K2.b
    public final String toString() {
        return this.f2462d + ".." + this.f2463e;
    }
}
