package p053o;

import E1.b;

/* JADX INFO: loaded from: classes.dex */
public final class C implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0662x f9159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9161e;

    public C(int i4, int i5, InterfaceC0662x interfaceC0662x) {
        this.f9157a = i4;
        this.f9158b = i5;
        this.f9159c = interfaceC0662x;
        this.f9160d = ((long) i4) * 1000000;
        this.f9161e = ((long) i5) * 1000000;
    }

    @Override // p053o.A
    public final float b(long j4, float f4, float f5, float f6) {
        float fD = this.f9157a == 0 ? 1.0f : b.D(j4 - this.f9161e, 0L, this.f9160d) / this.f9160d;
        if (fD < 0.0f) {
            fD = 0.0f;
        }
        float fA = this.f9159c.a(fD <= 1.0f ? fD : 1.0f);
        n0 n0Var = o0.f9387a;
        return (f5 * fA) + ((1 - fA) * f4);
    }

    @Override // p053o.A
    public final float c(long j4, float f4, float f5, float f6) {
        long jD = b.D(j4 - this.f9161e, 0L, this.f9160d);
        if (jD < 0) {
            return 0.0f;
        }
        if (jD == 0) {
            return f6;
        }
        return (b(jD, f4, f5, f6) - b(jD - 1000000, f4, f5, f6)) * 1000.0f;
    }

    @Override // p053o.A
    public final long d(float f4, float f5, float f6) {
        return ((long) (this.f9158b + this.f9157a)) * 1000000;
    }
}
