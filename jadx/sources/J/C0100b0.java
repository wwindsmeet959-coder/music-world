package J;

/* JADX INFO: renamed from: J.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0100b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p041l.A f1988a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0100b0) {
            return E2.l.a(this.f1988a, ((C0100b0) obj).f1988a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1988a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f1988a + ')';
    }
}
