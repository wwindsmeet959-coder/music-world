package D0;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f632a;

    public K(String str) {
        this.f632a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof K) {
            return E2.l.a(this.f632a, ((K) obj).f632a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f632a.hashCode();
    }

    public final String toString() {
        return B.j.m(new StringBuilder("UrlAnnotation(url="), this.f632a, ')');
    }
}
