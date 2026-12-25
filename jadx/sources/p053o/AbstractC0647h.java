package p053o;

import C.c0;
import D2.c;
import D2.e;
import E2.l;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.W;
import J.X0;
import S2.i;
import p000a.a;
import p3.d;

/* JADX INFO: renamed from: o.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0647h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f9345a = AbstractC0644e.l(0.0f, 0.0f, null, 7);

    static {
        Object obj = t0.f9412a;
        d.m(0.5f, 0.5f);
        a.P(0.5f, 0.5f);
    }

    public static final X0 a(float f4, InterfaceC0664z interfaceC0664z, String str, C0127p c0127p) {
        if (interfaceC0664z == f9345a) {
            c0127p.V(1125598679);
            boolean zD = c0127p.d(0.01f);
            Object objL = c0127p.L();
            if (zD || objL == C0119l.f2024a) {
                objL = AbstractC0644e.l(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                c0127p.f0(objL);
            }
            interfaceC0664z = (S) objL;
            c0127p.q(false);
        } else {
            c0127p.V(1125708605);
            c0127p.q(false);
        }
        return b(Float.valueOf(f4), o0.f9387a, interfaceC0664z, Float.valueOf(0.01f), str, null, c0127p, 24576, 0);
    }

    public static final X0 b(Object obj, n0 n0Var, InterfaceC0651l interfaceC0651l, Float f4, String str, c cVar, C0127p c0127p, int i4, int i5) {
        InterfaceC0651l s3 = interfaceC0651l;
        Object obj2 = C0119l.f2024a;
        Float f5 = (i5 & 8) != 0 ? null : f4;
        Object objL = c0127p.L();
        if (objL == obj2) {
            objL = C0103d.N(null, W.f1975i);
            c0127p.f0(objL);
        }
        InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
        Object objL2 = c0127p.L();
        if (objL2 == obj2) {
            objL2 = new C0643d(obj, n0Var, f5);
            c0127p.f0(objL2);
        }
        C0643d c0643d = (C0643d) objL2;
        InterfaceC0102c0 interfaceC0102c0R = C0103d.R(cVar, c0127p);
        if (f5 != null && (s3 instanceof S)) {
            S s4 = (S) s3;
            if (!l.a(s4.f9219c, f5)) {
                s3 = new S(s4.f9217a, s4.f9218b, f5);
            }
        }
        InterfaceC0102c0 interfaceC0102c0R2 = C0103d.R(s3, c0127p);
        Object objL3 = c0127p.L();
        if (objL3 == obj2) {
            objL3 = S2.l.a(-1, 6, null);
            c0127p.f0(objL3);
        }
        i iVar = (i) objL3;
        boolean zI = c0127p.i(iVar) | ((((i4 & 14) ^ 6) > 4 && c0127p.i(obj)) || (i4 & 6) == 4);
        Object objL4 = c0127p.L();
        if (zI || objL4 == obj2) {
            objL4 = new c0(iVar, obj, 5);
            c0127p.f0(objL4);
        }
        C0103d.j((D2.a) objL4, c0127p);
        boolean zI2 = c0127p.i(iVar) | c0127p.i(c0643d) | c0127p.g(interfaceC0102c0R2) | c0127p.g(interfaceC0102c0R);
        Object objL5 = c0127p.L();
        if (zI2 || objL5 == obj2) {
            objL5 = new C0646g(iVar, c0643d, interfaceC0102c0R2, interfaceC0102c0R, null);
            c0127p.f0(objL5);
        }
        C0103d.g((e) objL5, c0127p, iVar);
        X0 x3 = (X0) interfaceC0102c0.getValue();
        return x3 == null ? c0643d.f9298c : x3;
    }
}
