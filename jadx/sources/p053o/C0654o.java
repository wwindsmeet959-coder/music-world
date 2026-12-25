package p053o;

/* JADX INFO: renamed from: o.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0654o extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9386b;

    public C0654o(float f4, float f5) {
        this.f9385a = f4;
        this.f9386b = f5;
    }

    @Override // p053o.r
    public final float a(int i4) {
        if (i4 == 0) {
            return this.f9385a;
        }
        if (i4 != 1) {
            return 0.0f;
        }
        return this.f9386b;
    }

    @Override // p053o.r
    public final int b() {
        return 2;
    }

    @Override // p053o.r
    public final r c() {
        return new C0654o(0.0f, 0.0f);
    }

    @Override // p053o.r
    public final void d() {
        this.f9385a = 0.0f;
        this.f9386b = 0.0f;
    }

    @Override // p053o.r
    public final void e(float f4, int i4) {
        if (i4 == 0) {
            this.f9385a = f4;
        } else {
            if (i4 != 1) {
                return;
            }
            this.f9386b = f4;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0654o) {
            C0654o c0654o = (C0654o) obj;
            if (c0654o.f9385a == this.f9385a && c0654o.f9386b == this.f9386b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9386b) + (Float.hashCode(this.f9385a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f9385a + ", v2 = " + this.f9386b;
    }
}
