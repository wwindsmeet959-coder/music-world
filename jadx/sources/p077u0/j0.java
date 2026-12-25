package p077u0;

import E2.l;
import p069s0.I;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I f11353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N f11354e;

    public j0(I i4, N n4) {
        this.f11353d = i4;
        this.f11354e = n4;
    }

    @Override // p077u0.g0
    public final boolean F() {
        return this.f11354e.B0().U();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return l.a(this.f11353d, j0Var.f11353d) && l.a(this.f11354e, j0Var.f11354e);
    }

    public final int hashCode() {
        return this.f11354e.hashCode() + (this.f11353d.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f11353d + ", placeable=" + this.f11354e + ')';
    }
}
