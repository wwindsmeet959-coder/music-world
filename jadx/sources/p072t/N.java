package p072t;

import E2.l;
import E2.m;
import P0.e;
import p046m0.a;
import p053o.AbstractC0649j;
import p067r2.u;
import p069s0.I;
import p069s0.J;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class N implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0781e f10785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0783g f10786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0801z f10788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K f10792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f10793i = M.f10781f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f10794j = M.f10782g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f10795k = M.f10783h;

    public N(InterfaceC0781e interfaceC0781e, InterfaceC0783g interfaceC0783g, float f4, C0801z c0801z, float f5, int i4, int i5, K k4) {
        this.f10785a = interfaceC0781e;
        this.f10786b = interfaceC0783g;
        this.f10787c = f4;
        this.f10788d = c0801z;
        this.f10789e = f5;
        this.f10790f = i4;
        this.f10791g = i5;
        this.f10792h = k4;
    }

    @Override // p072t.b0
    public final long c(boolean z3, int i4, int i5, int i6) {
        return d0.a(z3, i4, i5, i6);
    }

    @Override // p072t.b0
    public final int d(Q q4) {
        return q4.m0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n4 = (N) obj;
        n4.getClass();
        return this.f10785a.equals(n4.f10785a) && this.f10786b.equals(n4.f10786b) && e.a(this.f10787c, n4.f10787c) && l.a(this.f10788d, n4.f10788d) && e.a(this.f10789e, n4.f10789e) && this.f10790f == n4.f10790f && this.f10791g == n4.f10791g && l.a(this.f10792h, n4.f10792h);
    }

    @Override // p072t.b0
    public final void g(int i4, J j4, int[] iArr, int[] iArr2) {
        this.f10785a.b(j4, i4, iArr, j4.getLayoutDirection(), iArr2);
    }

    @Override // p072t.b0
    public final I h(Q[] qArr, J j4, int[] iArr, int i4, int i5, int[] iArr2, int i6, int i7, int i8) {
        return j4.R(i4, i5, u.f10571d, new L(iArr2, i6, i7, i8, qArr, this, i5, j4, iArr));
    }

    public final int hashCode() {
        int iA = a.a(this.f10787c, (this.f10786b.hashCode() + ((this.f10785a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31);
        this.f10788d.getClass();
        return this.f10792h.hashCode() + AbstractC0649j.a(this.f10791g, AbstractC0649j.a(this.f10790f, a.a(this.f10789e, (Float.hashCode(-1.0f) + iA) * 31, 31), 31), 31);
    }

    @Override // p072t.b0
    public final int i(Q q4) {
        return q4.n0();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f10785a + ", verticalArrangement=" + this.f10786b + ", mainAxisSpacing=" + ((Object) e.b(this.f10787c)) + ", crossAxisAlignment=" + this.f10788d + ", crossAxisArrangementSpacing=" + ((Object) e.b(this.f10789e)) + ", maxItemsInMainAxis=" + this.f10790f + ", maxLines=" + this.f10791g + ", overflow=" + this.f10792h + ')';
    }
}
