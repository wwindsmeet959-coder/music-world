package p072t;

import P0.e;
import P0.k;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10831d;

    public Z(float f4, float f5, float f6, float f7) {
        this.f10828a = f4;
        this.f10829b = f5;
        this.f10830c = f6;
        this.f10831d = f7;
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    public final float a(k kVar) {
        return kVar == k.f2771d ? this.f10828a : this.f10830c;
    }

    public final float b(k kVar) {
        return kVar == k.f2771d ? this.f10830c : this.f10828a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z3 = (Z) obj;
        return e.a(this.f10828a, z3.f10828a) && e.a(this.f10829b, z3.f10829b) && e.a(this.f10830c, z3.f10830c) && e.a(this.f10831d, z3.f10831d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f10831d) + a.a(this.f10830c, a.a(this.f10829b, Float.hashCode(this.f10828a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) e.b(this.f10828a)) + ", top=" + ((Object) e.b(this.f10829b)) + ", end=" + ((Object) e.b(this.f10830c)) + ", bottom=" + ((Object) e.b(this.f10831d)) + ')';
    }
}
