package G1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P1.i f1381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f1382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F1.l f1383c;

    public u(P1.i iVar, A a3, F1.l lVar) {
        this.f1381a = iVar;
        this.f1382b = a3;
        this.f1383c = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            P1.i iVar = uVar.f1381a;
            this.f1382b.getClass();
            P1.i iVar2 = this.f1381a;
            if ((iVar2 == iVar || (E2.l.a(iVar2.f2832a, iVar.f2832a) && iVar2.f2833b.equals(iVar.f2833b) && E2.l.a(null, null) && E2.l.a(iVar2.f2835d, iVar.f2835d) && E2.l.a(iVar2.f2836e, iVar.f2836e) && iVar2.f2837f == iVar.f2837f && E2.l.a(null, null) && E2.l.a(iVar2.f2839h, iVar.f2839h) && E2.l.a(iVar2.f2841j, iVar.f2841j) && iVar2.f2843l == iVar.f2843l && iVar2.f2844m == iVar.f2844m && iVar2.f2845n == iVar.f2845n && iVar2.f2846o == iVar.f2846o && iVar2.f2847p == iVar.f2847p && iVar2.f2848q == iVar.f2848q && iVar2.f2849r == iVar.f2849r && iVar2.f2855x.equals(iVar.f2855x) && iVar2.f2856y == iVar.f2856y && iVar2.f2838g == iVar.f2838g && iVar2.f2857z.equals(iVar.f2857z))) && this.f1383c.equals(uVar.f1383c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        this.f1382b.getClass();
        P1.i iVar = this.f1381a;
        int iHashCode = (iVar.f2833b.hashCode() + (iVar.f2832a.hashCode() * 31)) * 961;
        N1.b bVar = iVar.f2835d;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = iVar.f2836e;
        int iHashCode3 = (iVar.f2837f.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31)) * 961;
        iVar.f2839h.getClass();
        return this.f1383c.hashCode() + ((iVar.f2857z.f2876d.hashCode() + ((iVar.f2838g.hashCode() + ((iVar.f2856y.hashCode() + ((iVar.f2855x.hashCode() + ((iVar.f2849r.hashCode() + ((iVar.f2848q.hashCode() + ((iVar.f2847p.hashCode() + p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b((((1 + iHashCode3) * 31) + Arrays.hashCode(iVar.f2841j.f8252d)) * 31, 31, iVar.f2843l), 31, iVar.f2844m), 31, iVar.f2845n), 31, iVar.f2846o)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
