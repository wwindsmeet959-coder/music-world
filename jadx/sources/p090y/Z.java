package p090y;

import D2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Z f12374g = new Z(null, null, 63);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f12375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f12376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f12377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f12378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f12379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f12380f;

    public Z(c cVar, c cVar2, int i4) {
        cVar = (i4 & 1) != 0 ? null : cVar;
        cVar2 = (i4 & 16) != 0 ? null : cVar2;
        this.f12375a = cVar;
        this.f12376b = null;
        this.f12377c = null;
        this.f12378d = null;
        this.f12379e = cVar2;
        this.f12380f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z3 = (Z) obj;
        return this.f12375a == z3.f12375a && this.f12376b == z3.f12376b && this.f12377c == z3.f12377c && this.f12378d == z3.f12378d && this.f12379e == z3.f12379e && this.f12380f == z3.f12380f;
    }

    public final int hashCode() {
        c cVar = this.f12375a;
        int iHashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        c cVar2 = this.f12376b;
        int iHashCode2 = (iHashCode + (cVar2 != null ? cVar2.hashCode() : 0)) * 31;
        c cVar3 = this.f12377c;
        int iHashCode3 = (iHashCode2 + (cVar3 != null ? cVar3.hashCode() : 0)) * 31;
        c cVar4 = this.f12378d;
        int iHashCode4 = (iHashCode3 + (cVar4 != null ? cVar4.hashCode() : 0)) * 31;
        c cVar5 = this.f12379e;
        int iHashCode5 = (iHashCode4 + (cVar5 != null ? cVar5.hashCode() : 0)) * 31;
        c cVar6 = this.f12380f;
        return iHashCode5 + (cVar6 != null ? cVar6.hashCode() : 0);
    }
}
