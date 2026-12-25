package p053o;

import p046m0.a;

/* JADX INFO: renamed from: o.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0655p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9398c;

    public C0655p(float f4, float f5, float f6) {
        this.f9396a = f4;
        this.f9397b = f5;
        this.f9398c = f6;
    }

    @Override // p053o.r
    public final float a(int i4) {
        if (i4 == 0) {
            return this.f9396a;
        }
        if (i4 == 1) {
            return this.f9397b;
        }
        if (i4 != 2) {
            return 0.0f;
        }
        return this.f9398c;
    }

    @Override // p053o.r
    public final int b() {
        return 3;
    }

    @Override // p053o.r
    public final r c() {
        return new C0655p(0.0f, 0.0f, 0.0f);
    }

    @Override // p053o.r
    public final void d() {
        this.f9396a = 0.0f;
        this.f9397b = 0.0f;
        this.f9398c = 0.0f;
    }

    @Override // p053o.r
    public final void e(float f4, int i4) {
        if (i4 == 0) {
            this.f9396a = f4;
        } else if (i4 == 1) {
            this.f9397b = f4;
        } else {
            if (i4 != 2) {
                return;
            }
            this.f9398c = f4;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0655p) {
            C0655p c0655p = (C0655p) obj;
            if (c0655p.f9396a == this.f9396a && c0655p.f9397b == this.f9397b && c0655p.f9398c == this.f9398c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9398c) + a.a(this.f9397b, Float.hashCode(this.f9396a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f9396a + ", v2 = " + this.f9397b + ", v3 = " + this.f9398c;
    }
}
