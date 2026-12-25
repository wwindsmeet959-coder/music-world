package p053o;

import D2.e;
import J.C0103d;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.W;
import L.d;
import S0.q;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9179a = new d(new E[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0116j0 f9180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0116j0 f9182d;

    public H() {
        Boolean bool = Boolean.FALSE;
        W w3 = W.f1975i;
        this.f9180b = C0103d.N(bool, w3);
        this.f9181c = Long.MIN_VALUE;
        this.f9182d = C0103d.N(Boolean.TRUE, w3);
    }

    public final void a(C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-318043801);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(this) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (objL == w3) {
                objL = C0103d.N(null, W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            if (((Boolean) this.f9182d.getValue()).booleanValue() || ((Boolean) this.f9180b.getValue()).booleanValue()) {
                c0127p.V(1719915818);
                boolean zI = c0127p.i(this);
                Object objL2 = c0127p.L();
                if (zI || objL2 == w3) {
                    objL2 = new G(interfaceC0102c0, this, null);
                    c0127p.f0(objL2);
                }
                C0103d.g((e) objL2, c0127p, this);
                c0127p.q(false);
            } else {
                c0127p.V(1721436120);
                c0127p.q(false);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new q(this, i4, 1);
        }
    }
}
