package p031i0;

import E2.l;
import java.util.List;
import p009c0.AbstractC0514p;
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class J extends H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0514p f8422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC0514p f8424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f8425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f8426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f8429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f8430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f8431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f8432q;

    public J(String str, List list, int i4, AbstractC0514p abstractC0514p, float f4, AbstractC0514p abstractC0514p2, float f5, float f6, int i5, int i6, float f7, float f8, float f9, float f10) {
        this.f8419d = str;
        this.f8420e = list;
        this.f8421f = i4;
        this.f8422g = abstractC0514p;
        this.f8423h = f4;
        this.f8424i = abstractC0514p2;
        this.f8425j = f5;
        this.f8426k = f6;
        this.f8427l = i5;
        this.f8428m = i6;
        this.f8429n = f7;
        this.f8430o = f8;
        this.f8431p = f9;
        this.f8432q = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j4 = (J) obj;
            return l.a(this.f8419d, j4.f8419d) && l.a(this.f8422g, j4.f8422g) && this.f8423h == j4.f8423h && l.a(this.f8424i, j4.f8424i) && this.f8425j == j4.f8425j && this.f8426k == j4.f8426k && AbstractC0514p.r(this.f8427l, j4.f8427l) && AbstractC0514p.s(this.f8428m, j4.f8428m) && this.f8429n == j4.f8429n && this.f8430o == j4.f8430o && this.f8431p == j4.f8431p && this.f8432q == j4.f8432q && this.f8421f == j4.f8421f && l.a(this.f8420e, j4.f8420e);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f8420e.hashCode() + (this.f8419d.hashCode() * 31)) * 31;
        AbstractC0514p abstractC0514p = this.f8422g;
        int iA = a.a(this.f8423h, (iHashCode + (abstractC0514p != null ? abstractC0514p.hashCode() : 0)) * 31, 31);
        AbstractC0514p abstractC0514p2 = this.f8424i;
        return Integer.hashCode(this.f8421f) + a.a(this.f8432q, a.a(this.f8431p, a.a(this.f8430o, a.a(this.f8429n, AbstractC0649j.a(this.f8428m, AbstractC0649j.a(this.f8427l, a.a(this.f8426k, a.a(this.f8425j, (iA + (abstractC0514p2 != null ? abstractC0514p2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
