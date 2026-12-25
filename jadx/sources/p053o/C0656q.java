package p053o;

import p046m0.a;

/* JADX INFO: renamed from: o.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0656q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9402d;

    public C0656q(float f4, float f5, float f6, float f7) {
        this.f9399a = f4;
        this.f9400b = f5;
        this.f9401c = f6;
        this.f9402d = f7;
    }

    @Override // p053o.r
    public final float a(int i4) {
        if (i4 == 0) {
            return this.f9399a;
        }
        if (i4 == 1) {
            return this.f9400b;
        }
        if (i4 == 2) {
            return this.f9401c;
        }
        if (i4 != 3) {
            return 0.0f;
        }
        return this.f9402d;
    }

    @Override // p053o.r
    public final int b() {
        return 4;
    }

    @Override // p053o.r
    public final r c() {
        return new C0656q(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p053o.r
    public final void d() {
        this.f9399a = 0.0f;
        this.f9400b = 0.0f;
        this.f9401c = 0.0f;
        this.f9402d = 0.0f;
    }

    @Override // p053o.r
    public final void e(float f4, int i4) {
        if (i4 == 0) {
            this.f9399a = f4;
            return;
        }
        if (i4 == 1) {
            this.f9400b = f4;
        } else if (i4 == 2) {
            this.f9401c = f4;
        } else {
            if (i4 != 3) {
                return;
            }
            this.f9402d = f4;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0656q) {
            C0656q c0656q = (C0656q) obj;
            if (c0656q.f9399a == this.f9399a && c0656q.f9400b == this.f9400b && c0656q.f9401c == this.f9401c && c0656q.f9402d == this.f9402d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9402d) + a.a(this.f9401c, a.a(this.f9400b, Float.hashCode(this.f9399a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f9399a + ", v2 = " + this.f9400b + ", v3 = " + this.f9401c + ", v4 = " + this.f9402d;
    }
}
