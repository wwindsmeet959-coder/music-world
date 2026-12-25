package p053o;

/* JADX INFO: renamed from: o.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0653n extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9382a;

    public C0653n(float f4) {
        this.f9382a = f4;
    }

    @Override // p053o.r
    public final float a(int i4) {
        if (i4 == 0) {
            return this.f9382a;
        }
        return 0.0f;
    }

    @Override // p053o.r
    public final int b() {
        return 1;
    }

    @Override // p053o.r
    public final r c() {
        return new C0653n(0.0f);
    }

    @Override // p053o.r
    public final void d() {
        this.f9382a = 0.0f;
    }

    @Override // p053o.r
    public final void e(float f4, int i4) {
        if (i4 == 0) {
            this.f9382a = f4;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0653n) && ((C0653n) obj).f9382a == this.f9382a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9382a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f9382a;
    }
}
