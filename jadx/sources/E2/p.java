package E2;

/* JADX INFO: loaded from: classes.dex */
public final class p implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f875a;

    public p(Class cls) {
        this.f875a = cls;
    }

    @Override // E2.e
    public final Class a() {
        return this.f875a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            if (l.a(this.f875a, ((p) obj).f875a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f875a.hashCode();
    }

    public final String toString() {
        return this.f875a.toString() + " (Kotlin reflection is not available)";
    }
}
