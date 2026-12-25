package V1;

import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import java.util.List;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final class N0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f4070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4072f;

    public N0(List list, S2 s3, InterfaceC0102c0 interfaceC0102c0) {
        this.f4070d = list;
        this.f4071e = s3;
        this.f4072f = interfaceC0102c0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            C0621f c0621fN0 = p000a.a.n0();
            List list = this.f4070d;
            boolean z3 = !list.isEmpty();
            c0127p.V(-717985452);
            boolean zI = c0127p.i(list);
            S2 s3 = this.f4071e;
            boolean zI2 = zI | c0127p.i(s3);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI2 || objL == w3) {
                objL = new U(list, s3, 7);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            C0.j("Play", (D2.a) objL, null, c0621fN0, null, true, false, z3, true, false, c0127p, 100859910, 596);
            C0621f c0621fH = p3.d.H();
            boolean z4 = !list.isEmpty();
            c0127p.V(-717979280);
            boolean zI3 = c0127p.i(s3) | c0127p.i(list);
            Object objL2 = c0127p.L();
            if (zI3 || objL2 == w3) {
                objL2 = new U(s3, list, 8);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.j("Shuffle", (D2.a) objL2, null, c0621fH, null, false, false, z4, true, false, c0127p, 100663302, 628);
            c0127p.V(-717974714);
            boolean zI4 = c0127p.i(s3);
            Object objL3 = c0127p.L();
            if (zI4 || objL3 == w3) {
                objL3 = new C0232f(s3, 22);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0.j("Add music", (D2.a) objL3, null, android.support.v4.media.session.b.P(), null, false, false, false, true, false, c0127p, 100663302, 756);
            InterfaceC0102c0 interfaceC0102c0 = this.f4072f;
            if (!((Boolean) interfaceC0102c0.getValue()).booleanValue()) {
                c0127p.V(-717969202);
                boolean zG = c0127p.g(interfaceC0102c0);
                Object objL4 = c0127p.L();
                if (zG || objL4 == w3) {
                    objL4 = new C0267m(interfaceC0102c0, 1);
                    c0127p.f0(objL4);
                }
                c0127p.q(false);
                C0.j("Delete", (D2.a) objL4, null, p3.d.A(), null, false, false, false, true, false, c0127p, 100663302, 756);
            }
        }
        return p064q2.y.f10150a;
    }
}
