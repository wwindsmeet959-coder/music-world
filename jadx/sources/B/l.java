package B;

import D0.C0048g;
import D0.F;
import D0.G;
import D0.J;
import D0.n;
import D0.p;
import I0.InterfaceC0094k;
import java.util.List;
import p009c0.C0518u;
import p064q2.y;
import p067r2.t;
import p077u0.AbstractC0807f;

/* JADX INFO: loaded from: classes.dex */
public final class l extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f231f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(m mVar, int i4) {
        super(1);
        this.f230e = i4;
        this.f231f = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        P0.b bVar;
        G g4;
        G g5;
        switch (this.f230e) {
            case 0:
                List list = (List) obj;
                m mVar = this.f231f;
                e eVarI0 = mVar.I0();
                J j4 = mVar.f235r;
                A.G g6 = mVar.f241x;
                J jE = J.e(j4, g6 != null ? g6.p() : C0518u.f7299h, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                P0.k kVar = eVarI0.f200o;
                if (kVar == null || (bVar = eVarI0.f194i) == null) {
                    g4 = null;
                } else {
                    C0048g c0048g = new C0048g(eVarI0.f186a, null, 6);
                    if (eVarI0.f195j == null || eVarI0.f199n == null) {
                        g4 = null;
                    } else {
                        long jA = P0.a.a(eVarI0.f201p, 0, 0, 0, 0, 10);
                        t tVar = t.f10570d;
                        int i4 = eVarI0.f191f;
                        boolean z3 = eVarI0.f190e;
                        int i5 = eVarI0.f189d;
                        InterfaceC0094k interfaceC0094k = eVarI0.f188c;
                        g4 = new G(new F(c0048g, jE, tVar, i4, z3, i5, bVar, kVar, interfaceC0094k, jA), new n(new p(c0048g, jE, tVar, bVar, interfaceC0094k), jA, eVarI0.f191f, G2.a.r(eVarI0.f189d, 2)), eVarI0.f197l);
                    }
                }
                if (g4 != null) {
                    list.add(g4);
                    g5 = g4;
                } else {
                    g5 = null;
                }
                return Boolean.valueOf(g5 != null);
            case 1:
                String str = ((C0048g) obj).f655a;
                m mVar2 = this.f231f;
                k kVar2 = mVar2.f233B;
                if (kVar2 == null) {
                    k kVar3 = new k(mVar2.f234q, str);
                    e eVar = new e(str, mVar2.f235r, mVar2.f236s, mVar2.f237t, mVar2.f238u, mVar2.f239v, mVar2.f240w);
                    eVar.c(mVar2.I0().f194i);
                    kVar3.f229d = eVar;
                    mVar2.f233B = kVar3;
                } else if (!E2.l.a(str, kVar2.f227b)) {
                    kVar2.f227b = str;
                    e eVar2 = kVar2.f229d;
                    if (eVar2 != null) {
                        J j5 = mVar2.f235r;
                        InterfaceC0094k interfaceC0094k2 = mVar2.f236s;
                        int i6 = mVar2.f237t;
                        boolean z4 = mVar2.f238u;
                        int i7 = mVar2.f239v;
                        int i8 = mVar2.f240w;
                        eVar2.f186a = str;
                        eVar2.f187b = j5;
                        eVar2.f188c = interfaceC0094k2;
                        eVar2.f189d = i6;
                        eVar2.f190e = z4;
                        eVar2.f191f = i7;
                        eVar2.f192g = i8;
                        eVar2.f195j = null;
                        eVar2.f199n = null;
                        eVar2.f200o = null;
                        eVar2.f202q = -1;
                        eVar2.f203r = -1;
                        eVar2.f201p = p3.l.B(0, 0, 0, 0);
                        eVar2.f197l = p3.d.f(0, 0);
                        eVar2.f196k = false;
                        y yVar = y.f10150a;
                    }
                }
                AbstractC0807f.p(mVar2);
                AbstractC0807f.o(mVar2);
                AbstractC0807f.n(mVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                m mVar3 = this.f231f;
                k kVar4 = mVar3.f233B;
                if (kVar4 == null) {
                    return Boolean.FALSE;
                }
                kVar4.f228c = zBooleanValue;
                AbstractC0807f.p(mVar3);
                AbstractC0807f.o(mVar3);
                AbstractC0807f.n(mVar3);
                return Boolean.TRUE;
        }
    }
}
