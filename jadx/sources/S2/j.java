package S2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f3227a;

    public j(Throwable th) {
        this.f3227a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            if (E2.l.a(this.f3227a, ((j) obj).f3227a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f3227a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // S2.k
    public final String toString() {
        return "Closed(" + this.f3227a + ')';
    }
}
