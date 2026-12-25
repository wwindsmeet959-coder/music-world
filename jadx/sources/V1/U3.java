package V1;

import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final class U3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p001a0.h f4301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4302g;

    public /* synthetic */ U3(S2 s3, p001a0.h hVar, InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f4299d = i4;
        this.f4300e = s3;
        this.f4301f = hVar;
        this.f4302g = interfaceC0102c0;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4299d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    for (String str : p067r2.l.U(V3.f4327a, 5)) {
                        C0621f c0621fR = android.support.v4.media.session.b.R();
                        c0127p.V(607608020);
                        S2 s3 = this.f4300e;
                        boolean zI = c0127p.i(s3);
                        p001a0.h hVar = this.f4301f;
                        boolean zI2 = zI | c0127p.i(hVar) | c0127p.g(str);
                        Object objL = c0127p.L();
                        if (zI2 || objL == C0119l.f2024a) {
                            T3 t4 = new T3(str, s3, hVar, this.f4302g, 0);
                            c0127p.f0(t4);
                            objL = t4;
                        }
                        c0127p.q(false);
                        V3.e(c0621fR, str, (D2.a) objL, c0127p, 0);
                    }
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    for (String str2 : V3.f4327a) {
                        C0621f c0621fR2 = android.support.v4.media.session.b.R();
                        c0127p2.V(-1924888011);
                        S2 s4 = this.f4300e;
                        boolean zI3 = c0127p2.i(s4);
                        p001a0.h hVar2 = this.f4301f;
                        boolean zI4 = zI3 | c0127p2.i(hVar2) | c0127p2.g(str2);
                        Object objL2 = c0127p2.L();
                        if (zI4 || objL2 == C0119l.f2024a) {
                            T3 t5 = new T3(str2, s4, hVar2, this.f4302g, 2);
                            c0127p2.f0(t5);
                            objL2 = t5;
                        }
                        c0127p2.q(false);
                        V3.e(c0621fR2, str2, (D2.a) objL2, c0127p2, 0);
                    }
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
