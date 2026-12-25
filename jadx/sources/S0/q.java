package S0;

import C.C0028l;
import J.C0103d;
import J.C0127p;
import p013d1.L;
import p053o.H;
import p064q2.y;
import p072t.AbstractC0790n;
import p080v.C0847h;
import p081v0.C0869e0;
import p090y.G0;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public final class q extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3122g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Object obj, int i4, int i5) {
        super(2);
        this.f3120e = i5;
        this.f3122g = obj;
        this.f3121f = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3120e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f3121f | 1);
                ((t) this.f3122g).a((C0127p) obj, iZ);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f3121f | 1);
                ((H) this.f3122g).a((C0127p) obj, iZ2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iZ3 = C0103d.Z(this.f3121f | 1);
                AbstractC0790n.a((V.q) this.f3122g, (C0127p) obj, iZ3);
                break;
            case 3:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    p076u.i iVar = (p076u.i) this.f3122g;
                    C0028l c0028l = iVar.f10984b.f10978a;
                    int i4 = this.f3121f;
                    C0847h c0847hD = c0028l.d(i4);
                    int i5 = i4 - c0847hD.f11606a;
                    ((R.a) c0847hD.f11608c.f1746g).f(iVar.f10985c, Integer.valueOf(i5), c0127p, 0);
                }
                break;
            case 4:
                ((Number) obj2).intValue();
                int iZ4 = C0103d.Z(this.f3121f | 1);
                L.a((R.a) this.f3122g, (C0127p) obj, iZ4);
                break;
            case 5:
                ((Number) obj2).intValue();
                int iZ5 = C0103d.Z(this.f3121f | 1);
                ((C0869e0) this.f3122g).a((C0127p) obj, iZ5);
                break;
            case 6:
                ((Number) obj2).intValue();
                int iZ6 = C0103d.Z(this.f3121f | 1);
                X.g((C.X) this.f3122g, (C0127p) obj, iZ6);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ7 = C0103d.Z(this.f3121f | 1);
                ((G0) this.f3122g).a((C0127p) obj, iZ7);
                break;
        }
        return y.f10150a;
    }
}
