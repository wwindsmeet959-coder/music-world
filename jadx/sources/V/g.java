package V;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3679a;

    public g(float f4) {
        this.f3679a = f4;
    }

    @Override // V.c
    public final int a(int i4, int i5, P0.k kVar) {
        float f4 = (i5 - i4) / 2.0f;
        P0.k kVar2 = P0.k.f2771d;
        float f5 = this.f3679a;
        if (kVar != kVar2) {
            f5 *= -1;
        }
        return Math.round((1 + f5) * f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Float.compare(this.f3679a, ((g) obj).f3679a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3679a);
    }

    public final String toString() {
        return p046m0.a.f(new StringBuilder("Horizontal(bias="), this.f3679a, ')');
    }
}
