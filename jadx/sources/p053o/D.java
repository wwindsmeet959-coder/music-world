package p053o;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0651l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f9162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9164c;

    public D(m0 m0Var, int i4, long j4) {
        this.f9162a = m0Var;
        this.f9163b = i4;
        this.f9164c = j4;
    }

    @Override // p053o.InterfaceC0651l
    public final p0 a(n0 n0Var) {
        m0 m0Var = this.f9162a;
        return new r0(new s0(m0Var.f9379a, m0Var.f9380b, m0Var.f9381c), this.f9163b, this.f9164c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof D)) {
            return false;
        }
        D d4 = (D) obj;
        if (d4.f9162a.equals(this.f9162a) && d4.f9163b == this.f9163b) {
            return d4.f9164c == this.f9164c;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9164c) + ((AbstractC0649j.b(this.f9163b) + (this.f9162a.hashCode() * 31)) * 31);
    }
}
