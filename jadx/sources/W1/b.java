package W1;

import B.j;
import D0.J;
import I0.AbstractC0095l;
import I0.o;
import I0.y;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f5195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f5196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f5197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f5198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J f5199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J f5200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J f5201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J f5202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J f5203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final J f5204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final J f5205l;

    public b(o oVar, o oVar2, o oVar3) {
        this.f5194a = oVar;
        this.f5195b = oVar2;
        this.f5196c = oVar3;
        long jL = l.L(10.5d);
        long jL2 = l.L(1.7d);
        y yVar = y.f1773i;
        this.f5197d = new J(0L, jL, yVar, null, oVar3, jL2, 0, 0L, 16777049);
        this.f5198e = new J(0L, l.M(11), yVar, null, oVar3, l.L(1.4d), 0, 0L, 16777049);
        long jM = l.M(44);
        long jM2 = l.M(46);
        y yVar2 = y.f1772h;
        this.f5199f = new J(0L, jM, yVar2, null, oVar, l.L(-0.6d), 0, jM2, 16645977);
        this.f5200g = new J(0L, l.M(34), yVar2, null, oVar, l.L(-0.3d), 0, l.M(37), 16645977);
        this.f5201h = new J(0L, l.M(27), yVar2, null, oVar, l.L(-0.2d), 0, l.M(31), 16645977);
        long jM3 = l.M(17);
        long jM4 = l.M(22);
        y yVar3 = y.f1774j;
        this.f5202i = new J(0L, jM3, yVar3, null, oVar2, l.L(-0.2d), 0, jM4, 16645977);
        this.f5203j = new J(0L, l.M(14), yVar2, null, oVar2, l.L(-0.1d), 0, l.M(21), 16645977);
        this.f5204k = new J(0L, l.L(12.5d), yVar2, null, oVar2, 0L, 0, l.M(18), 16646105);
        this.f5205l = new J(0L, l.L(13.5d), yVar3, null, oVar2, l.L(-0.1d), 0, l.M(18), 16645977);
    }

    public final J a() {
        return this.f5203j;
    }

    public final J b() {
        return this.f5204k;
    }

    public final J c() {
        return this.f5201h;
    }

    public final J d() {
        return this.f5198e;
    }

    public final AbstractC0095l e() {
        return this.f5195b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5194a.equals(bVar.f5194a) && this.f5195b.equals(bVar.f5195b) && this.f5196c.equals(bVar.f5196c);
    }

    public final int hashCode() {
        return this.f5196c.f1757f.hashCode() + j.c(this.f5195b.f1757f, this.f5194a.f1757f.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ArTypography(serif=" + this.f5194a + ", sans=" + this.f5195b + ", mono=" + this.f5196c + ")";
    }
}
