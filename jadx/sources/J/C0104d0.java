package J;

/* JADX INFO: renamed from: J.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0104d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1998a;

    public C0104d0(String str) {
        this.f1998a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0104d0) && E2.l.a(this.f1998a, ((C0104d0) obj).f1998a);
    }

    public final int hashCode() {
        return this.f1998a.hashCode();
    }

    public final String toString() {
        return B.j.m(new StringBuilder("OpaqueKey(key="), this.f1998a, ')');
    }
}
