package B;

import D0.C0048g;
import D0.F;
import D0.G;
import D0.J;
import I0.InterfaceC0094k;
import java.util.List;
import p009c0.C0518u;
import p064q2.y;
import p077u0.AbstractC0807f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(i iVar, int i4) {
        super(1);
        this.f208e = i4;
        this.f209f = iVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        G g4;
        switch (this.f208e) {
            case 0:
                List list = (List) obj;
                i iVar = this.f209f;
                G g5 = iVar.I0().f183n;
                if (g5 != null) {
                    F f4 = g5.f615a;
                    C0048g c0048g = f4.f605a;
                    J j4 = iVar.f217r;
                    A.G g6 = iVar.f212A;
                    g4 = new G(new F(c0048g, J.e(j4, g6 != null ? g6.p() : C0518u.f7299h, 0L, null, null, null, 0L, null, 0, 0L, 16777214), f4.f607c, f4.f608d, f4.f609e, f4.f610f, f4.f611g, f4.f612h, f4.f613i, f4.f614j), g5.f616b, g5.f617c);
                    list.add(g4);
                } else {
                    g4 = null;
                }
                return Boolean.valueOf(g4 != null);
            case 1:
                C0048g c0048g2 = (C0048g) obj;
                i iVar2 = this.f209f;
                f fVar = iVar2.f215F;
                if (fVar == null) {
                    f fVar2 = new f(iVar2.f216q, c0048g2);
                    d dVar = new d(c0048g2, iVar2.f217r, iVar2.f218s, iVar2.f220u, iVar2.f221v, iVar2.f222w, iVar2.f223x, iVar2.f224y);
                    dVar.c(iVar2.I0().f180k);
                    fVar2.f207d = dVar;
                    iVar2.f215F = fVar2;
                } else if (!E2.l.a(c0048g2, fVar.f205b)) {
                    fVar.f205b = c0048g2;
                    d dVar2 = fVar.f207d;
                    if (dVar2 != null) {
                        J j5 = iVar2.f217r;
                        InterfaceC0094k interfaceC0094k = iVar2.f218s;
                        int i4 = iVar2.f220u;
                        boolean z3 = iVar2.f221v;
                        int i5 = iVar2.f222w;
                        int i6 = iVar2.f223x;
                        List list2 = iVar2.f224y;
                        dVar2.f170a = c0048g2;
                        dVar2.f171b = j5;
                        dVar2.f172c = interfaceC0094k;
                        dVar2.f173d = i4;
                        dVar2.f174e = z3;
                        dVar2.f175f = i5;
                        dVar2.f176g = i6;
                        dVar2.f177h = list2;
                        dVar2.f181l = null;
                        dVar2.f183n = null;
                        dVar2.f185p = -1;
                        dVar2.f184o = -1;
                        y yVar = y.f10150a;
                    }
                }
                AbstractC0807f.p(iVar2);
                AbstractC0807f.o(iVar2);
                AbstractC0807f.n(iVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                i iVar3 = this.f209f;
                f fVar3 = iVar3.f215F;
                if (fVar3 == null) {
                    return Boolean.FALSE;
                }
                D2.c cVar = iVar3.f213B;
                if (cVar != null) {
                    cVar.invoke(fVar3);
                }
                f fVar4 = iVar3.f215F;
                if (fVar4 != null) {
                    fVar4.f206c = zBooleanValue;
                }
                AbstractC0807f.p(iVar3);
                AbstractC0807f.o(iVar3);
                AbstractC0807f.n(iVar3);
                return Boolean.TRUE;
        }
    }
}
