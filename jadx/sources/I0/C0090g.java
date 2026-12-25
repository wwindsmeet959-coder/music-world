package I0;

/* JADX INFO: renamed from: I0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0090g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0084a f1742a;

    public C0090g(C0084a c0084a) {
        this.f1742a = c0084a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0090g) {
            return E2.l.a(this.f1742a, ((C0090g) obj).f1742a) && E2.l.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1742a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f1742a + ", loaderKey=null)";
    }
}
