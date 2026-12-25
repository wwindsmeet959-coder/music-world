package I0;

/* JADX INFO: renamed from: I0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0089f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1741a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0089f) {
            return E2.l.a(this.f1741a, ((C0089f) obj).f1741a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f1741a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f1741a + ')';
    }
}
