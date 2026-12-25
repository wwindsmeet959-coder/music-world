package V;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3677a;

    public e(float f4) {
        this.f3677a = f4;
    }

    @Override // V.c
    public final int a(int i4, int i5, P0.k kVar) {
        return Math.round((1 + this.f3677a) * ((i5 - i4) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f3677a, ((e) obj).f3677a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3677a);
    }

    public final String toString() {
        return p046m0.a.f(new StringBuilder("Horizontal(bias="), this.f3677a, ')');
    }
}
