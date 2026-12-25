package K;

import C.C0031o;
import I0.C0091h;
import J.B0;
import J.C0101c;
import J.C0133s0;
import J.C0134t;
import J.H0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f2365e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f2367g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f2364d = new m(1, 2, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f2366f = new m(1, 2, 2);

    static {
        int i4 = 1;
        f2365e = new m(i4, i4, 1);
        int i5 = 1;
        f2367g = new m(i5, i5, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i4, int i5, int i6) {
        super(i4, i5);
        this.f2368c = i6;
    }

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        int iC;
        int iO;
        switch (this.f2368c) {
            case 0:
                Object objA = ((D2.a) c0031o.e(0)).a();
                C0101c c0101c = (C0101c) c0031o.e(1);
                c0031o.d(0);
                E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>", c0091h);
                c0101c.getClass();
                h4.M(h4.c(c0101c), objA);
                c0091h.getClass();
                c0091h.h(objA);
                break;
            case 1:
                C0101c c0101c2 = (C0101c) c0031o.e(0);
                int iD = c0031o.d(0);
                c0091h.B();
                c0101c2.getClass();
                Object objW = h4.w(h4.c(c0101c2));
                c0091h.getClass();
                ((p077u0.D) c0091h.f1746g).x(iD, (p077u0.D) objW);
                break;
            case 2:
                Object objE = c0031o.e(0);
                C0101c c0101c3 = (C0101c) c0031o.e(1);
                int iD2 = c0031o.d(0);
                if (objE instanceof B0) {
                    ((ArrayList) c0134t.f2107c).add(((B0) objE).f1831a);
                }
                int iC2 = h4.c(c0101c3);
                int iG = h4.g(h4.F(iC2, iD2));
                Object[] objArr = h4.f1886c;
                Object obj = objArr[iG];
                objArr[iG] = objE;
                if (obj instanceof B0) {
                    int iO2 = h4.o() - h4.F(iC2, iD2);
                    B0 b4 = (B0) obj;
                    C0101c c0101c4 = b4.f1832b;
                    if (c0101c4 == null || !c0101c4.a()) {
                        iC = -1;
                        iO = -1;
                    } else {
                        iC = h4.c(c0101c4);
                        iO = h4.o() - h4.f(h4.f1885b, h4.p(h4.q(iC) + iC));
                    }
                    c0134t.h(iO2, iC, iO, b4.f1831a);
                } else if (obj instanceof C0133s0) {
                    ((C0133s0) obj).d();
                }
                break;
            default:
                Object objE2 = c0031o.e(0);
                int iD3 = c0031o.d(0);
                if (objE2 instanceof B0) {
                    ((ArrayList) c0134t.f2107c).add(((B0) objE2).f1831a);
                }
                int iG2 = h4.g(h4.F(h4.f1903t, iD3));
                Object[] objArr2 = h4.f1886c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objE2;
                if (obj2 instanceof B0) {
                    c0134t.h(h4.o() - h4.F(h4.f1903t, iD3), -1, -1, ((B0) obj2).f1831a);
                } else if (obj2 instanceof C0133s0) {
                    ((C0133s0) obj2).d();
                }
                break;
        }
    }

    @Override // K.C
    public final String b(int i4) {
        switch (this.f2368c) {
            case 0:
                return p000a.a.g0(i4, 0) ? "insertIndex" : super.b(i4);
            case 1:
                return p000a.a.g0(i4, 0) ? "insertIndex" : super.b(i4);
            case 2:
                return p000a.a.g0(i4, 0) ? "groupSlotIndex" : super.b(i4);
            default:
                return p000a.a.g0(i4, 0) ? "groupSlotIndex" : super.b(i4);
        }
    }

    @Override // K.C
    public final String c(int i4) {
        switch (this.f2368c) {
            case 0:
                if (android.support.v4.media.session.b.I(i4, 0)) {
                    return "factory";
                }
                return android.support.v4.media.session.b.I(i4, 1) ? "groupAnchor" : super.c(i4);
            case 1:
                return android.support.v4.media.session.b.I(i4, 0) ? "groupAnchor" : super.c(i4);
            case 2:
                if (android.support.v4.media.session.b.I(i4, 0)) {
                    return "value";
                }
                return android.support.v4.media.session.b.I(i4, 1) ? "anchor" : super.c(i4);
            default:
                return android.support.v4.media.session.b.I(i4, 0) ? "value" : super.c(i4);
        }
    }
}
