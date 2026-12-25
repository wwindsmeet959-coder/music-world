package D0;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f633a;

    public L(String str) {
        this.f633a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            return E2.l.a(this.f633a, ((L) obj).f633a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f633a.hashCode();
    }

    public final String toString() {
        return B.j.m(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f633a, ')');
    }
}
