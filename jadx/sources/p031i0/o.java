package p031i0;

import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class o extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8535f;

    public o(float f4, float f5, float f6, float f7) {
        super(false, 1, true);
        this.f8532c = f4;
        this.f8533d = f5;
        this.f8534e = f6;
        this.f8535f = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Float.compare(this.f8532c, oVar.f8532c) == 0 && Float.compare(this.f8533d, oVar.f8533d) == 0 && Float.compare(this.f8534e, oVar.f8534e) == 0 && Float.compare(this.f8535f, oVar.f8535f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8535f) + a.a(this.f8534e, a.a(this.f8533d, Float.hashCode(this.f8532c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f8532c);
        sb.append(", y1=");
        sb.append(this.f8533d);
        sb.append(", x2=");
        sb.append(this.f8534e);
        sb.append(", y2=");
        return a.f(sb, this.f8535f, ')');
    }
}
