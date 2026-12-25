package S0;

import A.C0004a;
import G.C0079o;
import J.C0103d;
import J.C0119l;
import J.C0123n;
import J.C0127p;
import J.C0133s0;
import J.C0146z;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.W;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import java.util.UUID;
import p069s0.H;
import p077u0.C0809h;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p081v0.AbstractC0871f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0146z f3114a = new C0146z(W.f1975i, a.f3083f);

    /* JADX WARN: Code duplicated, block: B:101:0x023e  */
    /* JADX WARN: Code duplicated, block: B:103:0x024c  */
    /* JADX WARN: Code duplicated, block: B:107:0x025f  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:93:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0204  */
    /* JADX WARN: Code duplicated, block: B:97:0x0227  */
    /* JADX WARN: Code duplicated, block: B:98:0x022b  */
    public static final void a(w wVar, D2.a aVar, x xVar, R.a aVar2, C0127p c0127p, int i4, int i5) {
        int i6;
        D2.a aVar3;
        int i7;
        D2.a aVar4;
        View view;
        P0.b bVar;
        String str;
        P0.k kVar;
        C0123n c0123nQ;
        InterfaceC0102c0 interfaceC0102c0R;
        boolean z3;
        UUID uuid;
        Object objL;
        W w3;
        boolean z4;
        t tVar;
        int i8;
        boolean z5;
        int i9;
        boolean z6;
        boolean zG;
        Object objL2;
        Object obj;
        boolean z7;
        boolean z8;
        boolean zG2;
        Object objL3;
        boolean z9;
        Object objL4;
        boolean zI;
        Object objL5;
        boolean zI2;
        Object objL6;
        boolean zI3;
        Object objL7;
        int i10;
        D2.a aVar5;
        C0809h c0809h;
        C0133s0 c0133s0U;
        int i11;
        int i12;
        c0127p.X(-830247068);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(wVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i13 = i5 & 2;
        if (i13 == 0) {
            if ((i4 & 48) == 0) {
                aVar3 = aVar;
                i6 |= c0127p.i(aVar3) ? 32 : 16;
            }
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                if (c0127p.g(xVar)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i6 |= i12;
            }
            if ((i4 & 3072) == 0) {
                if (c0127p.i(aVar2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i6 |= i11;
            }
            i7 = i6;
            if ((i7 & 1171) == 1170 || !c0127p.C()) {
                if (i13 != 0) {
                    aVar4 = null;
                } else {
                    aVar4 = aVar3;
                }
                view = (View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f);
                bVar = (P0.b) c0127p.l(AbstractC0871f0.f11906f);
                str = (String) c0127p.l(f3114a);
                kVar = (P0.k) c0127p.l(AbstractC0871f0.f11912l);
                c0123nQ = C0103d.Q(c0127p);
                interfaceC0102c0R = C0103d.R(aVar2, c0127p);
                z3 = false;
                uuid = (UUID) p3.l.Z(new Object[0], null, a.f3084g, c0127p, 3072, 6);
                objL = c0127p.L();
                w3 = C0119l.f2024a;
                if (objL == w3) {
                    z4 = true;
                    t tVar2 = new t(aVar4, xVar, str, view, bVar, wVar, uuid);
                    tVar2.h(c0123nQ, new R.a(1302892335, true, new C0079o(tVar2, interfaceC0102c0R, 1)));
                    c0127p.f0(tVar2);
                    objL = tVar2;
                } else {
                    z4 = true;
                }
                tVar = (t) objL;
                boolean zI4 = c0127p.i(tVar);
                i8 = i7 & 112;
                if (i8 == 32) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                boolean z10 = zI4 | z5;
                i9 = i7 & 896;
                if (i9 == 256) {
                    z6 = z4;
                } else {
                    z6 = false;
                }
                zG = z10 | z6 | c0127p.g(str) | c0127p.g(kVar);
                objL2 = c0127p.L();
                if (zG) {
                    obj = w3;
                } else {
                    obj = w3;
                    if (objL2 == obj) {
                    }
                    C0103d.c(tVar, (D2.c) objL2, c0127p);
                    boolean zI5 = c0127p.i(tVar);
                    if (i8 == 32) {
                        z7 = z4;
                    } else {
                        z7 = false;
                    }
                    boolean z11 = z7 | zI5;
                    if (i9 == 256) {
                        z8 = z4;
                    } else {
                        z8 = false;
                    }
                    zG2 = z11 | z8 | c0127p.g(str) | c0127p.g(kVar);
                    objL3 = c0127p.L();
                    if (zG2 || objL3 == obj) {
                        objL3 = new c(tVar, aVar4, xVar, str, kVar);
                        c0127p.f0(objL3);
                    }
                    C0103d.j((D2.a) objL3, c0127p);
                    boolean zI6 = c0127p.i(tVar);
                    if ((i7 & 14) == 4) {
                        z3 = z4;
                    }
                    z9 = zI6 | z3;
                    objL4 = c0127p.L();
                    if (z9 || objL4 == obj) {
                        objL4 = new A.w(tVar, wVar, 10);
                        c0127p.f0(objL4);
                    }
                    C0103d.c(wVar, (D2.c) objL4, c0127p);
                    zI = c0127p.i(tVar);
                    objL5 = c0127p.L();
                    if (zI || objL5 == obj) {
                        objL5 = new f(tVar, null);
                        c0127p.f0(objL5);
                    }
                    C0103d.g((D2.e) objL5, c0127p, tVar);
                    V.n nVar = V.n.f3688a;
                    zI2 = c0127p.i(tVar);
                    objL6 = c0127p.L();
                    if (zI2 || objL6 == obj) {
                        objL6 = new g(tVar, 0);
                        c0127p.f0(objL6);
                    }
                    V.q qVarB = androidx.compose.ui.layout.a.b(nVar, (D2.c) objL6);
                    zI3 = c0127p.i(tVar) | c0127p.g(kVar);
                    objL7 = c0127p.L();
                    if (zI3 || objL7 == obj) {
                        objL7 = new h(tVar, kVar, 0);
                        c0127p.f0(objL7);
                    }
                    H h4 = (H) objL7;
                    i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarB);
                    InterfaceC0812k.f11355c.getClass();
                    aVar5 = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar5);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, h4);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p, i10, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    c0127p.q(z4);
                    aVar3 = aVar4;
                }
                objL2 = new C0004a(tVar, aVar4, xVar, str, kVar, 1);
                c0127p.f0(objL2);
                C0103d.c(tVar, (D2.c) objL2, c0127p);
                boolean zI7 = c0127p.i(tVar);
                if (i8 == 32) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean z12 = z7 | zI7;
                if (i9 == 256) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z12 | z8 | c0127p.g(str) | c0127p.g(kVar);
                objL3 = c0127p.L();
                if (zG2) {
                    objL3 = new c(tVar, aVar4, xVar, str, kVar);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new c(tVar, aVar4, xVar, str, kVar);
                    c0127p.f0(objL3);
                }
                C0103d.j((D2.a) objL3, c0127p);
                boolean zI8 = c0127p.i(tVar);
                if ((i7 & 14) == 4) {
                    z3 = z4;
                }
                z9 = zI8 | z3;
                objL4 = c0127p.L();
                if (z9) {
                    objL4 = new A.w(tVar, wVar, 10);
                    c0127p.f0(objL4);
                } else {
                    objL4 = new A.w(tVar, wVar, 10);
                    c0127p.f0(objL4);
                }
                C0103d.c(wVar, (D2.c) objL4, c0127p);
                zI = c0127p.i(tVar);
                objL5 = c0127p.L();
                if (zI) {
                    objL5 = new f(tVar, null);
                    c0127p.f0(objL5);
                } else {
                    objL5 = new f(tVar, null);
                    c0127p.f0(objL5);
                }
                C0103d.g((D2.e) objL5, c0127p, tVar);
                V.n nVar2 = V.n.f3688a;
                zI2 = c0127p.i(tVar);
                objL6 = c0127p.L();
                if (zI2) {
                    objL6 = new g(tVar, 0);
                    c0127p.f0(objL6);
                } else {
                    objL6 = new g(tVar, 0);
                    c0127p.f0(objL6);
                }
                V.q qVarB2 = androidx.compose.ui.layout.a.b(nVar2, (D2.c) objL6);
                zI3 = c0127p.i(tVar) | c0127p.g(kVar);
                objL7 = c0127p.L();
                if (zI3) {
                    objL7 = new h(tVar, kVar, 0);
                    c0127p.f0(objL7);
                } else {
                    objL7 = new h(tVar, kVar, 0);
                    c0127p.f0(objL7);
                }
                H h5 = (H) objL7;
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                V.q qVarD2 = V.a.d(c0127p, qVarB2);
                InterfaceC0812k.f11355c.getClass();
                aVar5 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar5);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, h5);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N2);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD2);
                c0127p.q(z4);
                aVar3 = aVar4;
            } else {
                c0127p.Q();
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new i(wVar, aVar3, xVar, aVar2, i4, i5);
            }
        }
        i6 |= 48;
        aVar3 = aVar;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            if (c0127p.g(xVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i6 |= i12;
        }
        if ((i4 & 3072) == 0) {
            if (c0127p.i(aVar2)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i6 |= i11;
        }
        i7 = i6;
        if ((i7 & 1171) == 1170) {
            if (i13 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f);
            bVar = (P0.b) c0127p.l(AbstractC0871f0.f11906f);
            str = (String) c0127p.l(f3114a);
            kVar = (P0.k) c0127p.l(AbstractC0871f0.f11912l);
            c0123nQ = C0103d.Q(c0127p);
            interfaceC0102c0R = C0103d.R(aVar2, c0127p);
            z3 = false;
            uuid = (UUID) p3.l.Z(new Object[0], null, a.f3084g, c0127p, 3072, 6);
            objL = c0127p.L();
            w3 = C0119l.f2024a;
            if (objL == w3) {
                z4 = true;
                t tVar3 = new t(aVar4, xVar, str, view, bVar, wVar, uuid);
                tVar3.h(c0123nQ, new R.a(1302892335, true, new C0079o(tVar3, interfaceC0102c0R, 1)));
                c0127p.f0(tVar3);
                objL = tVar3;
            } else {
                z4 = true;
            }
            tVar = (t) objL;
            boolean zI9 = c0127p.i(tVar);
            i8 = i7 & 112;
            if (i8 == 32) {
                z5 = z4;
            } else {
                z5 = false;
            }
            boolean z13 = zI9 | z5;
            i9 = i7 & 896;
            if (i9 == 256) {
                z6 = z4;
            } else {
                z6 = false;
            }
            zG = z13 | z6 | c0127p.g(str) | c0127p.g(kVar);
            objL2 = c0127p.L();
            if (zG) {
                obj = w3;
                if (objL2 == obj) {
                }
                C0103d.c(tVar, (D2.c) objL2, c0127p);
                boolean zI10 = c0127p.i(tVar);
                if (i8 == 32) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean z14 = z7 | zI10;
                if (i9 == 256) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z14 | z8 | c0127p.g(str) | c0127p.g(kVar);
                objL3 = c0127p.L();
                if (zG2) {
                    objL3 = new c(tVar, aVar4, xVar, str, kVar);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new c(tVar, aVar4, xVar, str, kVar);
                    c0127p.f0(objL3);
                }
                C0103d.j((D2.a) objL3, c0127p);
                boolean zI11 = c0127p.i(tVar);
                if ((i7 & 14) == 4) {
                    z3 = z4;
                }
                z9 = zI11 | z3;
                objL4 = c0127p.L();
                if (z9) {
                    objL4 = new A.w(tVar, wVar, 10);
                    c0127p.f0(objL4);
                } else {
                    objL4 = new A.w(tVar, wVar, 10);
                    c0127p.f0(objL4);
                }
                C0103d.c(wVar, (D2.c) objL4, c0127p);
                zI = c0127p.i(tVar);
                objL5 = c0127p.L();
                if (zI) {
                    objL5 = new f(tVar, null);
                    c0127p.f0(objL5);
                } else {
                    objL5 = new f(tVar, null);
                    c0127p.f0(objL5);
                }
                C0103d.g((D2.e) objL5, c0127p, tVar);
                V.n nVar3 = V.n.f3688a;
                zI2 = c0127p.i(tVar);
                objL6 = c0127p.L();
                if (zI2) {
                    objL6 = new g(tVar, 0);
                    c0127p.f0(objL6);
                } else {
                    objL6 = new g(tVar, 0);
                    c0127p.f0(objL6);
                }
                V.q qVarB3 = androidx.compose.ui.layout.a.b(nVar3, (D2.c) objL6);
                zI3 = c0127p.i(tVar) | c0127p.g(kVar);
                objL7 = c0127p.L();
                if (zI3) {
                    objL7 = new h(tVar, kVar, 0);
                    c0127p.f0(objL7);
                } else {
                    objL7 = new h(tVar, kVar, 0);
                    c0127p.f0(objL7);
                }
                H h6 = (H) objL7;
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                V.q qVarD3 = V.a.d(c0127p, qVarB3);
                InterfaceC0812k.f11355c.getClass();
                aVar5 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar5);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, h6);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N3);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD3);
                c0127p.q(z4);
                aVar3 = aVar4;
            } else {
                obj = w3;
            }
            objL2 = new C0004a(tVar, aVar4, xVar, str, kVar, 1);
            c0127p.f0(objL2);
            C0103d.c(tVar, (D2.c) objL2, c0127p);
            boolean zI12 = c0127p.i(tVar);
            if (i8 == 32) {
                z7 = z4;
            } else {
                z7 = false;
            }
            boolean z15 = z7 | zI12;
            if (i9 == 256) {
                z8 = z4;
            } else {
                z8 = false;
            }
            zG2 = z15 | z8 | c0127p.g(str) | c0127p.g(kVar);
            objL3 = c0127p.L();
            if (zG2) {
                objL3 = new c(tVar, aVar4, xVar, str, kVar);
                c0127p.f0(objL3);
            } else {
                objL3 = new c(tVar, aVar4, xVar, str, kVar);
                c0127p.f0(objL3);
            }
            C0103d.j((D2.a) objL3, c0127p);
            boolean zI13 = c0127p.i(tVar);
            if ((i7 & 14) == 4) {
                z3 = z4;
            }
            z9 = zI13 | z3;
            objL4 = c0127p.L();
            if (z9) {
                objL4 = new A.w(tVar, wVar, 10);
                c0127p.f0(objL4);
            } else {
                objL4 = new A.w(tVar, wVar, 10);
                c0127p.f0(objL4);
            }
            C0103d.c(wVar, (D2.c) objL4, c0127p);
            zI = c0127p.i(tVar);
            objL5 = c0127p.L();
            if (zI) {
                objL5 = new f(tVar, null);
                c0127p.f0(objL5);
            } else {
                objL5 = new f(tVar, null);
                c0127p.f0(objL5);
            }
            C0103d.g((D2.e) objL5, c0127p, tVar);
            V.n nVar4 = V.n.f3688a;
            zI2 = c0127p.i(tVar);
            objL6 = c0127p.L();
            if (zI2) {
                objL6 = new g(tVar, 0);
                c0127p.f0(objL6);
            } else {
                objL6 = new g(tVar, 0);
                c0127p.f0(objL6);
            }
            V.q qVarB4 = androidx.compose.ui.layout.a.b(nVar4, (D2.c) objL6);
            zI3 = c0127p.i(tVar) | c0127p.g(kVar);
            objL7 = c0127p.L();
            if (zI3) {
                objL7 = new h(tVar, kVar, 0);
                c0127p.f0(objL7);
            } else {
                objL7 = new h(tVar, kVar, 0);
                c0127p.f0(objL7);
            }
            H h7 = (H) objL7;
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarB4);
            InterfaceC0812k.f11355c.getClass();
            aVar5 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar5);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, h7);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N4);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD4);
            c0127p.q(z4);
            aVar3 = aVar4;
        } else {
            if (i13 != 0) {
                aVar4 = null;
            } else {
                aVar4 = aVar3;
            }
            view = (View) c0127p.l(AndroidCompositionLocals_androidKt.f5875f);
            bVar = (P0.b) c0127p.l(AbstractC0871f0.f11906f);
            str = (String) c0127p.l(f3114a);
            kVar = (P0.k) c0127p.l(AbstractC0871f0.f11912l);
            c0123nQ = C0103d.Q(c0127p);
            interfaceC0102c0R = C0103d.R(aVar2, c0127p);
            z3 = false;
            uuid = (UUID) p3.l.Z(new Object[0], null, a.f3084g, c0127p, 3072, 6);
            objL = c0127p.L();
            w3 = C0119l.f2024a;
            if (objL == w3) {
                z4 = true;
                t tVar4 = new t(aVar4, xVar, str, view, bVar, wVar, uuid);
                tVar4.h(c0123nQ, new R.a(1302892335, true, new C0079o(tVar4, interfaceC0102c0R, 1)));
                c0127p.f0(tVar4);
                objL = tVar4;
            } else {
                z4 = true;
            }
            tVar = (t) objL;
            boolean zI14 = c0127p.i(tVar);
            i8 = i7 & 112;
            if (i8 == 32) {
                z5 = z4;
            } else {
                z5 = false;
            }
            boolean z16 = zI14 | z5;
            i9 = i7 & 896;
            if (i9 == 256) {
                z6 = z4;
            } else {
                z6 = false;
            }
            zG = z16 | z6 | c0127p.g(str) | c0127p.g(kVar);
            objL2 = c0127p.L();
            if (zG) {
                obj = w3;
                if (objL2 == obj) {
                }
                C0103d.c(tVar, (D2.c) objL2, c0127p);
                boolean zI15 = c0127p.i(tVar);
                if (i8 == 32) {
                    z7 = z4;
                } else {
                    z7 = false;
                }
                boolean z17 = z7 | zI15;
                if (i9 == 256) {
                    z8 = z4;
                } else {
                    z8 = false;
                }
                zG2 = z17 | z8 | c0127p.g(str) | c0127p.g(kVar);
                objL3 = c0127p.L();
                if (zG2) {
                    objL3 = new c(tVar, aVar4, xVar, str, kVar);
                    c0127p.f0(objL3);
                } else {
                    objL3 = new c(tVar, aVar4, xVar, str, kVar);
                    c0127p.f0(objL3);
                }
                C0103d.j((D2.a) objL3, c0127p);
                boolean zI16 = c0127p.i(tVar);
                if ((i7 & 14) == 4) {
                    z3 = z4;
                }
                z9 = zI16 | z3;
                objL4 = c0127p.L();
                if (z9) {
                    objL4 = new A.w(tVar, wVar, 10);
                    c0127p.f0(objL4);
                } else {
                    objL4 = new A.w(tVar, wVar, 10);
                    c0127p.f0(objL4);
                }
                C0103d.c(wVar, (D2.c) objL4, c0127p);
                zI = c0127p.i(tVar);
                objL5 = c0127p.L();
                if (zI) {
                    objL5 = new f(tVar, null);
                    c0127p.f0(objL5);
                } else {
                    objL5 = new f(tVar, null);
                    c0127p.f0(objL5);
                }
                C0103d.g((D2.e) objL5, c0127p, tVar);
                V.n nVar5 = V.n.f3688a;
                zI2 = c0127p.i(tVar);
                objL6 = c0127p.L();
                if (zI2) {
                    objL6 = new g(tVar, 0);
                    c0127p.f0(objL6);
                } else {
                    objL6 = new g(tVar, 0);
                    c0127p.f0(objL6);
                }
                V.q qVarB5 = androidx.compose.ui.layout.a.b(nVar5, (D2.c) objL6);
                zI3 = c0127p.i(tVar) | c0127p.g(kVar);
                objL7 = c0127p.L();
                if (zI3) {
                    objL7 = new h(tVar, kVar, 0);
                    c0127p.f0(objL7);
                } else {
                    objL7 = new h(tVar, kVar, 0);
                    c0127p.f0(objL7);
                }
                H h8 = (H) objL7;
                i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, qVarB5);
                InterfaceC0812k.f11355c.getClass();
                aVar5 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar5);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, h8);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N5);
                c0809h = C0811j.f11352g;
                if (c0127p.f2058O) {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                } else {
                    p046m0.a.h(i10, c0127p, i10, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD5);
                c0127p.q(z4);
                aVar3 = aVar4;
            } else {
                obj = w3;
            }
            objL2 = new C0004a(tVar, aVar4, xVar, str, kVar, 1);
            c0127p.f0(objL2);
            C0103d.c(tVar, (D2.c) objL2, c0127p);
            boolean zI17 = c0127p.i(tVar);
            if (i8 == 32) {
                z7 = z4;
            } else {
                z7 = false;
            }
            boolean z18 = z7 | zI17;
            if (i9 == 256) {
                z8 = z4;
            } else {
                z8 = false;
            }
            zG2 = z18 | z8 | c0127p.g(str) | c0127p.g(kVar);
            objL3 = c0127p.L();
            if (zG2) {
                objL3 = new c(tVar, aVar4, xVar, str, kVar);
                c0127p.f0(objL3);
            } else {
                objL3 = new c(tVar, aVar4, xVar, str, kVar);
                c0127p.f0(objL3);
            }
            C0103d.j((D2.a) objL3, c0127p);
            boolean zI18 = c0127p.i(tVar);
            if ((i7 & 14) == 4) {
                z3 = z4;
            }
            z9 = zI18 | z3;
            objL4 = c0127p.L();
            if (z9) {
                objL4 = new A.w(tVar, wVar, 10);
                c0127p.f0(objL4);
            } else {
                objL4 = new A.w(tVar, wVar, 10);
                c0127p.f0(objL4);
            }
            C0103d.c(wVar, (D2.c) objL4, c0127p);
            zI = c0127p.i(tVar);
            objL5 = c0127p.L();
            if (zI) {
                objL5 = new f(tVar, null);
                c0127p.f0(objL5);
            } else {
                objL5 = new f(tVar, null);
                c0127p.f0(objL5);
            }
            C0103d.g((D2.e) objL5, c0127p, tVar);
            V.n nVar6 = V.n.f3688a;
            zI2 = c0127p.i(tVar);
            objL6 = c0127p.L();
            if (zI2) {
                objL6 = new g(tVar, 0);
                c0127p.f0(objL6);
            } else {
                objL6 = new g(tVar, 0);
                c0127p.f0(objL6);
            }
            V.q qVarB6 = androidx.compose.ui.layout.a.b(nVar6, (D2.c) objL6);
            zI3 = c0127p.i(tVar) | c0127p.g(kVar);
            objL7 = c0127p.L();
            if (zI3) {
                objL7 = new h(tVar, kVar, 0);
                c0127p.f0(objL7);
            } else {
                objL7 = new h(tVar, kVar, 0);
                c0127p.f0(objL7);
            }
            H h9 = (H) objL7;
            i10 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
            V.q qVarD6 = V.a.d(c0127p, qVarB6);
            InterfaceC0812k.f11355c.getClass();
            aVar5 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar5);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, h9);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N6);
            c0809h = C0811j.f11352g;
            if (c0127p.f2058O) {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            } else {
                p046m0.a.h(i10, c0127p, i10, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD6);
            c0127p.q(z4);
            aVar3 = aVar4;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new i(wVar, aVar3, xVar, aVar2, i4, i5);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
