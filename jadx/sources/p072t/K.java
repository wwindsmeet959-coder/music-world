package p072t;

import B.j;
import B1.c;
import P0.a;
import p041l.C0634i;
import p053o.AbstractC0649j;
import p069s0.G;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f10766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q f10767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public G f10768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f10769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0634i f10770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0634i f10771h;

    public K(int i4, int i5) {
        this.f10764a = i4;
        this.f10765b = i5;
    }

    public final C0634i a(int i4, int i5, boolean z3) {
        int iB = AbstractC0649j.b(2);
        if (iB == 0 || iB == 1) {
            return null;
        }
        if (iB == 2) {
            if (z3) {
                return this.f10770g;
            }
            return null;
        }
        if (iB != 3) {
            throw new c();
        }
        if (z3) {
            return this.f10770g;
        }
        if (i4 + 1 < this.f10764a || i5 < this.f10765b) {
            return null;
        }
        return this.f10771h;
    }

    public final void b(G g4, G g5, long j4) {
        long jD = AbstractC0778b.d(1, j4);
        if (g4 != null) {
            int iF0 = g4.f0(a.g(jD));
            this.f10770g = new C0634i(C0634i.a(iF0, g4.j0(iF0)));
            this.f10766c = g4;
            this.f10767d = null;
        }
        if (g5 != null) {
            int iF1 = g5.f0(a.g(jD));
            this.f10771h = new C0634i(C0634i.a(iF1, g5.j0(iF1)));
            this.f10768e = g5;
            this.f10769f = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k4 = (K) obj;
        k4.getClass();
        return this.f10764a == k4.f10764a && this.f10765b == k4.f10765b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10765b) + AbstractC0649j.a(this.f10764a, AbstractC0649j.b(2) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlowLayoutOverflowState(type=");
        sb.append("Clip");
        sb.append(", minLinesToShowCollapse=");
        sb.append(this.f10764a);
        sb.append(", minCrossAxisSizeToShowCollapse=");
        return j.l(sb, this.f10765b, ')');
    }
}
