package K2;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2461b;

    public a(float f4, float f5) {
        this.f2460a = f4;
        this.f2461b = f5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            float f4 = this.f2460a;
            float f5 = this.f2461b;
            if (f4 > f5) {
                a aVar = (a) obj;
                if (aVar.f2460a <= aVar.f2461b) {
                }
                return true;
            }
            a aVar2 = (a) obj;
            if (f4 == aVar2.f2460a && f5 == aVar2.f2461b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        float f4 = this.f2460a;
        float f5 = this.f2461b;
        if (f4 > f5) {
            return -1;
        }
        return (Float.hashCode(f4) * 31) + Float.hashCode(f5);
    }

    public final String toString() {
        return this.f2460a + ".." + this.f2461b;
    }
}
