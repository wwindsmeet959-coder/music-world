package p009c0;

import E2.l;
import p046m0.a;

/* JADX INFO: renamed from: c0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0513o extends K {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7285d;

    public C0513o(float f4, float f5, int i4) {
        this.f7283b = f4;
        this.f7284c = f5;
        this.f7285d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0513o)) {
            return false;
        }
        C0513o c0513o = (C0513o) obj;
        return this.f7283b == c0513o.f7283b && this.f7284c == c0513o.f7284c && AbstractC0514p.t(this.f7285d, c0513o.f7285d) && l.a(null, null);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7285d) + a.a(this.f7284c, Float.hashCode(this.f7283b) * 31, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.f7283b + ", radiusY=" + this.f7284c + ", edgeTreatment=" + ((Object) AbstractC0514p.J(this.f7285d)) + ')';
    }
}
