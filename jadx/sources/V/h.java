package V;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3680a;

    public h(float f4) {
        this.f3680a = f4;
    }

    public final int a(int i4, int i5) {
        return Math.round((1 + this.f3680a) * ((i5 - i4) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Float.compare(this.f3680a, ((h) obj).f3680a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3680a);
    }

    public final String toString() {
        return p046m0.a.f(new StringBuilder("Vertical(bias="), this.f3680a, ')');
    }
}
