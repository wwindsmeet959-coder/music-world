package V;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3682b;

    public i(float f4, float f5) {
        this.f3681a = f4;
        this.f3682b = f5;
    }

    @Override // V.d
    public final long a(long j4, long j5, P0.k kVar) {
        float f4 = (((int) (j5 >> 32)) - ((int) (j4 >> 32))) / 2.0f;
        float f5 = (((int) (j5 & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f;
        P0.k kVar2 = P0.k.f2771d;
        float f6 = this.f3681a;
        if (kVar != kVar2) {
            f6 *= -1;
        }
        float f7 = 1;
        return android.support.v4.media.session.b.d(Math.round((f6 + f7) * f4), Math.round((f7 + this.f3682b) * f5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f3681a, iVar.f3681a) == 0 && Float.compare(this.f3682b, iVar.f3682b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3682b) + (Float.hashCode(this.f3681a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.f3681a);
        sb.append(", verticalBias=");
        return p046m0.a.f(sb, this.f3682b, ')');
    }
}
