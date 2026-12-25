package p053o;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class U implements p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f9222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9223e;

    public U(p0 p0Var, long j4) {
        this.f9222d = p0Var;
        this.f9223e = j4;
    }

    @Override // p053o.p0
    public final boolean a() {
        return this.f9222d.a();
    }

    @Override // p053o.p0
    public final r e(long j4, r rVar, r rVar2, r rVar3) {
        long j5 = this.f9223e;
        return j4 < j5 ? rVar3 : this.f9222d.e(j4 - j5, rVar, rVar2, rVar3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof U)) {
            return false;
        }
        U u4 = (U) obj;
        return u4.f9223e == this.f9223e && l.a(u4.f9222d, this.f9222d);
    }

    @Override // p053o.p0
    public final r f(long j4, r rVar, r rVar2, r rVar3) {
        long j5 = this.f9223e;
        return j4 < j5 ? rVar : this.f9222d.f(j4 - j5, rVar, rVar2, rVar3);
    }

    @Override // p053o.p0
    public final long g(r rVar, r rVar2, r rVar3) {
        return this.f9222d.g(rVar, rVar2, rVar3) + this.f9223e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9223e) + (this.f9222d.hashCode() * 31);
    }
}
