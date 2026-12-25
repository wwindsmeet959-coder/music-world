package P0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Q0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2774a;

    public l(float f4) {
        this.f2774a = f4;
    }

    @Override // Q0.a
    public final float a(float f4) {
        return f4 / this.f2774a;
    }

    @Override // Q0.a
    public final float b(float f4) {
        return f4 * this.f2774a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Float.compare(this.f2774a, ((l) obj).f2774a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2774a);
    }

    public final String toString() {
        return p046m0.a.f(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f2774a, ')');
    }
}
