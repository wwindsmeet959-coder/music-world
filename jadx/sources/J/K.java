package J;

/* JADX INFO: loaded from: classes.dex */
public final class K implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0116j0 f1910a;

    public K(C0116j0 c0116j0) {
        this.f1910a = c0116j0;
    }

    @Override // J.a1
    public final Object a(InterfaceC0124n0 interfaceC0124n0) {
        return this.f1910a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K) && this.f1910a.equals(((K) obj).f1910a);
    }

    public final int hashCode() {
        return this.f1910a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f1910a + ')';
    }
}
