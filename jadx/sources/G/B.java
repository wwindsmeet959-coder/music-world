package G;

import F.C0062f;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0146z;
import J.InterfaceC0102c0;
import J.W;
import J.Y0;
import p009c0.C0518u;
import p053o.m0;
import p057p.Z;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f1047a = new Y0(C0071g.f1208k);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0146z f1048b = new C0146z(W.f1975i, C0071g.f1207j);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f1049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C f1050d;

    static {
        long j4 = C0518u.f7299h;
        f1049c = new C(true, Float.NaN, j4);
        f1050d = new C(false, Float.NaN, j4);
    }

    public static final Z a(int i4, int i5, C0127p c0127p, boolean z3) {
        C c4;
        Z z4;
        boolean z5 = true;
        if ((i5 & 1) != 0) {
            z3 = true;
        }
        long j4 = C0518u.f7299h;
        c0127p.V(-1280632857);
        if (((Boolean) c0127p.l(f1047a)).booleanValue()) {
            m0 m0Var = F.w.f982a;
            InterfaceC0102c0 interfaceC0102c0R = C0103d.R(new C0518u(j4), c0127p);
            if ((((i4 & 14) ^ 6) <= 4 || !c0127p.h(z3)) && (i4 & 6) != 4) {
                z5 = false;
            }
            boolean zD = c0127p.d(Float.NaN) | z5;
            Object objL = c0127p.L();
            if (zD || objL == C0119l.f2024a) {
                objL = new C0062f(z3, Float.NaN, interfaceC0102c0R);
                c0127p.f0(objL);
            }
            z4 = (C0062f) objL;
        } else {
            if (P0.e.a(Float.NaN, Float.NaN) && C0518u.d(j4, j4)) {
                c4 = z3 ? f1049c : f1050d;
            } else {
                c4 = new C(z3, Float.NaN, j4);
            }
            z4 = c4;
        }
        c0127p.q(false);
        return z4;
    }
}
