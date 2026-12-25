package p053o;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s0 f9403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9406g;

    public r0(s0 s0Var, int i4, long j4) {
        this.f9403d = s0Var;
        this.f9404e = i4;
        this.f9405f = ((long) (s0Var.c() + s0Var.b())) * 1000000;
        this.f9406g = j4 * 1000000;
    }

    @Override // p053o.p0
    public final boolean a() {
        return true;
    }

    public final long b(long j4) {
        long j5 = j4 + this.f9406g;
        if (j5 <= 0) {
            return 0L;
        }
        long j6 = this.f9405f;
        long j7 = j5 / j6;
        return (this.f9404e == 1 || j7 % ((long) 2) == 0) ? j5 - (j7 * j6) : ((j7 + 1) * j6) - j5;
    }

    public final r c(long j4, r rVar, r rVar2, r rVar3) {
        long j5 = this.f9406g;
        long j6 = j4 + j5;
        long j7 = this.f9405f;
        return j6 > j7 ? this.f9403d.e(j7 - j5, rVar, rVar3, rVar2) : rVar2;
    }

    @Override // p053o.p0
    public final r e(long j4, r rVar, r rVar2, r rVar3) {
        return this.f9403d.e(b(j4), rVar, rVar2, c(j4, rVar, rVar3, rVar2));
    }

    @Override // p053o.p0
    public final r f(long j4, r rVar, r rVar2, r rVar3) {
        return this.f9403d.f(b(j4), rVar, rVar2, c(j4, rVar, rVar3, rVar2));
    }

    @Override // p053o.p0
    public final long g(r rVar, r rVar2, r rVar3) {
        return Long.MAX_VALUE;
    }
}
