package p053o;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class T implements InterfaceC0651l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0664z f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9221b;

    public T(InterfaceC0664z interfaceC0664z, long j4) {
        this.f9220a = interfaceC0664z;
        this.f9221b = j4;
    }

    @Override // p053o.InterfaceC0651l
    public final p0 a(n0 n0Var) {
        return new U(this.f9220a.a(n0Var), this.f9221b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T)) {
            return false;
        }
        T t4 = (T) obj;
        return t4.f9221b == this.f9221b && l.a(t4.f9220a, this.f9220a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9221b) + (this.f9220a.hashCode() * 31);
    }
}
