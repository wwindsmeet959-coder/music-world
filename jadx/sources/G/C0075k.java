package G;

import F.C0058b;
import F.C0060d;
import F.C0064h;
import p053o.m0;
import p077u0.AbstractC0807f;

/* JADX INFO: renamed from: G.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0075k extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0076l f1219f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0075k(C0076l c0076l, int i4) {
        super(0);
        this.f1218e = i4;
        this.f1219f = c0076l;
    }

    @Override // D2.a
    public final Object a() {
        C0064h c0064h;
        C0076l c0076l = this.f1219f;
        switch (this.f1218e) {
            case 0:
                z zVar = (z) AbstractC0807f.i(c0076l, B.f1048b);
                return (zVar == null || (c0064h = zVar.f1283b) == null) ? A.f1046a : c0064h;
            default:
                if (((z) AbstractC0807f.i(c0076l, B.f1048b)) == null) {
                    F.y yVar = c0076l.f1224w;
                    if (yVar != null) {
                        c0076l.J0(yVar);
                    }
                } else if (c0076l.f1224w == null) {
                    A.G g4 = new A.G(2, c0076l);
                    C0075k c0075k = new C0075k(c0076l, 0);
                    m0 m0Var = F.w.f982a;
                    boolean z3 = F.C.f888a;
                    p068s.i iVar = c0076l.f1220s;
                    boolean z4 = c0076l.f1221t;
                    float f4 = c0076l.f1222u;
                    F.y c0060d = z3 ? new C0060d(iVar, z4, f4, g4, c0075k) : new C0058b(iVar, z4, f4, g4, c0075k);
                    c0076l.I0(c0060d);
                    c0076l.f1224w = c0060d;
                }
                return p064q2.y.f10150a;
        }
    }
}
