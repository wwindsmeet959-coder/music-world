package J;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1982a;

    public Z0(Object obj) {
        this.f1982a = obj;
    }

    @Override // J.a1
    public final Object a(InterfaceC0124n0 interfaceC0124n0) {
        return this.f1982a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Z0) && E2.l.a(this.f1982a, ((Z0) obj).f1982a);
    }

    public final int hashCode() {
        Object obj = this.f1982a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f1982a + ')';
    }
}
