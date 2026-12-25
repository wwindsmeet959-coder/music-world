package p053o;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements InterfaceC0664z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0662x f9381c;

    public m0(int i4, int i5, InterfaceC0662x interfaceC0662x) {
        this.f9379a = i4;
        this.f9380b = i5;
        this.f9381c = interfaceC0662x;
    }

    @Override // p053o.InterfaceC0651l
    public final p0 a(n0 n0Var) {
        return new s0(this.f9379a, this.f9380b, this.f9381c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return m0Var.f9379a == this.f9379a && m0Var.f9380b == this.f9380b && l.a(m0Var.f9381c, this.f9381c);
    }

    public final int hashCode() {
        return ((this.f9381c.hashCode() + (this.f9379a * 31)) * 31) + this.f9380b;
    }
}
