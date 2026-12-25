package androidx.compose.animation;

import B.j;
import C.f0;
import D2.c;
import D2.e;
import J.C0103d;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import J.O0;
import J.W;
import V.n;
import V.q;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import p049n.C0637c;
import p049n.C0638d;
import p049n.E;
import p049n.f;
import p049n.g;
import p049n.h;
import p049n.i;
import p049n.l;
import p049n.m;
import p049n.o;
import p049n.p;
import p049n.v;
import p049n.w;
import p053o.M;
import p053o.S;
import p053o.b0;
import p053o.h0;
import p053o.k0;
import p053o.l0;
import p053o.n0;
import p053o.o0;
import p064q2.y;
import p077u0.C0809h;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:223:0x0496  */
    /* JADX WARN: Code duplicated, block: B:225:? A[RETURN, SYNTHETIC] */
    public static final void a(h0 h0Var, q qVar, v vVar, w wVar, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        boolean z3;
        b0 b0Var;
        boolean z4;
        b0 b0VarA;
        boolean z5;
        C0133s0 c0133s0U;
        Object obj = g.f9047f;
        i iVar = i.f9059e;
        c0127p.X(-891967166);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(h0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(obj) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(vVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.g(wVar) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.i(iVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i6 = 1572864 | i5;
        if ((12582912 & i4) == 0) {
            i6 |= c0127p.i(aVar) ? 8388608 : 4194304;
        }
        if ((4793491 & i6) != 4793490 || !c0127p.C()) {
            C0116j0 c0116j0 = h0Var.f9349d;
            Boolean bool = (Boolean) c0116j0.getValue();
            bool.getClass();
            if (!bool.booleanValue()) {
                Boolean bool2 = (Boolean) h0Var.c();
                bool2.getClass();
                if (!bool2.booleanValue() && !h0Var.g() && !h0Var.d()) {
                    c0127p.V(1790262234);
                    c0127p.q(false);
                }
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C0638d(h0Var, qVar, vVar, wVar, aVar, i4, 0);
                }
            }
            c0127p.V(1787977937);
            int i7 = i6 & 14;
            int i8 = i7 | 48;
            int i9 = i8 & 14;
            boolean z6 = ((i9 ^ 6) > 4 && c0127p.g(h0Var)) || (i8 & 6) == 4;
            Object objL = c0127p.L();
            Object obj2 = C0119l.f2024a;
            if (z6 || objL == obj2) {
                objL = h0Var.c();
                c0127p.f0(objL);
            }
            if (h0Var.g()) {
                objL = h0Var.c();
            }
            c0127p.V(-466616829);
            l lVarD = d(h0Var, objL, c0127p);
            c0127p.q(false);
            Object value = c0116j0.getValue();
            c0127p.V(-466616829);
            l lVarD2 = d(h0Var, value, c0127p);
            c0127p.q(false);
            int i10 = i9 | 3072;
            int i11 = l0.f9372a;
            int i12 = (i10 & 14) ^ 6;
            boolean z7 = (i12 > 4 && c0127p.g(h0Var)) || (i10 & 6) == 4;
            Object objL2 = c0127p.L();
            if (z7 || objL2 == obj2) {
                objL2 = new h0(new M(lVarD), h0Var, j.n(new StringBuilder(), h0Var.f9348c, " > EnterExitTransition"));
                c0127p.f0(objL2);
            }
            h0 h0Var2 = (h0) objL2;
            boolean zG = ((i12 > 4 && c0127p.g(h0Var)) || (i10 & 6) == 4) | c0127p.g(h0Var2);
            Object objL3 = c0127p.L();
            if (zG || objL3 == obj2) {
                objL3 = new A.w(h0Var, h0Var2, 19);
                c0127p.f0(objL3);
            }
            C0103d.c(h0Var2, (c) objL3, c0127p);
            if (h0Var.g()) {
                h0Var2.k(lVarD, lVarD2);
            } else {
                h0Var2.l(lVarD2);
                h0Var2.f9356k.setValue(Boolean.FALSE);
            }
            InterfaceC0102c0 interfaceC0102c0R = C0103d.R(iVar, c0127p);
            Object objC = h0Var2.c();
            C0116j0 c0116j1 = h0Var2.f9349d;
            Object objInvoke = iVar.invoke(objC, c0116j1.getValue());
            boolean zG2 = c0127p.g(h0Var2) | c0127p.g(interfaceC0102c0R);
            Object objL4 = c0127p.L();
            if (zG2 || objL4 == obj2) {
                objL4 = new f(h0Var2, interfaceC0102c0R, null);
                c0127p.f0(objL4);
            }
            e eVar = (e) objL4;
            Object objL5 = c0127p.L();
            W w3 = W.f1975i;
            if (objL5 == obj2) {
                objL5 = C0103d.N(objInvoke, w3);
                c0127p.f0(objL5);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL5;
            y yVar = y.f10150a;
            boolean zI = c0127p.i(eVar);
            Object objL6 = c0127p.L();
            if (zI || objL6 == obj2) {
                objL6 = new O0(eVar, interfaceC0102c0, null);
                c0127p.f0(objL6);
            }
            C0103d.g((e) objL6, c0127p, yVar);
            Object objC2 = h0Var2.c();
            l lVar = l.f9064f;
            if (objC2 == lVar && c0116j1.getValue() == lVar && ((Boolean) interfaceC0102c0.getValue()).booleanValue()) {
                c0127p.V(1790256282);
                c0127p.q(false);
                z5 = false;
            } else {
                c0127p.V(1788869559);
                boolean z8 = i7 == 4;
                Object objL7 = c0127p.L();
                if (z8 || objL7 == obj2) {
                    objL7 = new p049n.j();
                    c0127p.f0(objL7);
                }
                p049n.j jVar = (p049n.j) objL7;
                S s3 = p049n.q.f9076a;
                o oVar = o.f9073e;
                boolean zG3 = c0127p.g(h0Var2);
                Object objL8 = c0127p.L();
                if (zG3 || objL8 == obj2) {
                    objL8 = C0103d.N(vVar, w3);
                    c0127p.f0(objL8);
                }
                InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) objL8;
                Object objC3 = h0Var2.c();
                Object value2 = c0116j1.getValue();
                l lVar2 = l.f9063e;
                if (objC3 == value2 && h0Var2.c() == lVar2) {
                    if (h0Var2.g()) {
                        interfaceC0102c1.setValue(vVar);
                    } else {
                        interfaceC0102c1.setValue(v.f9101b);
                    }
                } else if (c0116j1.getValue() == lVar2) {
                    interfaceC0102c1.setValue(((v) interfaceC0102c1.getValue()).a(vVar));
                }
                v vVar2 = (v) interfaceC0102c1.getValue();
                boolean zG4 = c0127p.g(h0Var2);
                Object objL9 = c0127p.L();
                if (zG4 || objL9 == obj2) {
                    objL9 = C0103d.N(wVar, w3);
                    c0127p.f0(objL9);
                }
                InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) objL9;
                if (h0Var2.c() == c0116j1.getValue() && h0Var2.c() == lVar2) {
                    if (h0Var2.g()) {
                        interfaceC0102c2.setValue(wVar);
                    } else {
                        interfaceC0102c2.setValue(w.f9103b);
                    }
                } else if (c0116j1.getValue() != lVar2) {
                    interfaceC0102c2.setValue(((w) interfaceC0102c2.getValue()).a(wVar));
                }
                w wVar2 = (w) interfaceC0102c2.getValue();
                boolean z9 = (vVar2.f9102a.f9026b == null && wVar2.f9105a.f9026b == null) ? false : true;
                E e4 = wVar2.f9105a;
                if (z9) {
                    c0127p.V(-821375963);
                    n0 n0Var = o0.f9393g;
                    Object objL10 = c0127p.L();
                    if (objL10 == obj2) {
                        objL10 = "Built-in slide";
                        c0127p.f0("Built-in slide");
                    }
                    b0 b0VarA2 = l0.a(h0Var2, n0Var, (String) objL10, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                    z3 = false;
                    c0127p.q(false);
                    b0Var = b0VarA2;
                } else {
                    z3 = false;
                    c0127p.V(-821278096);
                    c0127p.q(false);
                    b0Var = null;
                }
                c0127p.V(-821099041);
                c0127p.q(z3);
                c0127p.V(-820883777);
                c0127p.q(z3);
                E e5 = vVar2.f9102a;
                E e6 = wVar2.f9105a;
                boolean z10 = !z3;
                boolean z11 = (e5.f9025a == null && wVar2.f9105a.f9025a == null) ? false : true;
                E e7 = wVar2.f9105a;
                if (z11) {
                    c0127p.V(-675389204);
                    n0 n0Var2 = o0.f9387a;
                    Object objL11 = c0127p.L();
                    if (objL11 == obj2) {
                        objL11 = "Built-in alpha";
                        c0127p.f0("Built-in alpha");
                    }
                    b0VarA = l0.a(h0Var2, n0Var2, (String) objL11, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                    z4 = false;
                    c0127p.q(false);
                } else {
                    z4 = false;
                    c0127p.V(-675252433);
                    c0127p.q(false);
                    b0VarA = null;
                }
                c0127p.V(-675057009);
                c0127p.q(z4);
                c0127p.V(-674835793);
                c0127p.q(z4);
                boolean zI2 = c0127p.i(b0VarA) | c0127p.g(vVar2) | c0127p.g(wVar2) | c0127p.i(null) | c0127p.g(h0Var2) | c0127p.i(null);
                Object objL12 = c0127p.L();
                if (zI2 || objL12 == obj2) {
                    objL12 = new m(b0VarA, h0Var2, vVar2, wVar2);
                    c0127p.f0(objL12);
                }
                m mVar = (m) objL12;
                n nVar = n.f3688a;
                boolean zH = c0127p.h(z10) | c0127p.g(oVar);
                Object objL13 = c0127p.L();
                if (zH || objL13 == obj2) {
                    objL13 = new p(oVar, z10);
                    c0127p.f0(objL13);
                }
                q qVarC = androidx.compose.ui.graphics.a.a(nVar, (c) objL13).c(new EnterExitTransitionElement(h0Var2, null, null, b0Var, vVar2, wVar2, oVar, mVar));
                c0127p.V(1581766416);
                c0127p.q(false);
                q qVarC2 = qVar.c(qVarC.c(nVar));
                Object objL14 = c0127p.L();
                if (objL14 == obj2) {
                    objL14 = new C0637c(jVar);
                    c0127p.f0(objL14);
                }
                C0637c c0637c = (C0637c) objL14;
                int i13 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                q qVarD = V.a.d(c0127p, qVarC2);
                InterfaceC0812k.f11355c.getClass();
                D2.a aVar2 = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(aVar2);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, c0637c);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                C0809h c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i13))) {
                    p046m0.a.h(i13, c0127p, i13, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD);
                aVar.b(jVar, c0127p, Integer.valueOf((i6 >> 18) & 112));
                c0127p.q(true);
                z5 = false;
                c0127p.q(false);
            }
            c0127p.q(z5);
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C0638d(h0Var, qVar, vVar, wVar, aVar, i4, 0);
            }
        }
        c0127p.Q();
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0638d(h0Var, qVar, vVar, wVar, aVar, i4, 0);
        }
    }

    public static final void b(boolean z3, q qVar, v vVar, w wVar, String str, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        q qVar2;
        String str2;
        c0127p.X(2088733774);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        int i6 = i5 | 48;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(vVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= c0127p.g(wVar) ? 2048 : 1024;
        }
        int i7 = i6 | 24576;
        if ((196608 & i4) == 0) {
            i7 |= c0127p.i(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i7) == 74898 && c0127p.C()) {
            c0127p.Q();
            qVar2 = qVar;
            str2 = str;
        } else {
            n nVar = n.f3688a;
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i8 = (i7 & 14) | ((i7 >> 9) & 112);
            int i9 = l0.f9372a;
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (objL == w3) {
                objL = new h0(new M(boolValueOf), null, "AnimatedVisibility");
                c0127p.f0(objL);
            }
            h0 h0Var = (h0) objL;
            h0Var.a(boolValueOf, c0127p, (i8 & 14) | (i8 & 8) | 48);
            Object objL2 = c0127p.L();
            if (objL2 == w3) {
                objL2 = new k0(h0Var, 1);
                c0127p.f0(objL2);
            }
            C0103d.c(h0Var, (c) objL2, c0127p);
            int i10 = i7 << 3;
            c(h0Var, nVar, vVar, wVar, aVar, c0127p, (i10 & 57344) | (i10 & 896) | 48 | (i10 & 7168) | (i7 & 458752));
            qVar2 = nVar;
            str2 = "AnimatedVisibility";
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new h(z3, qVar2, vVar, wVar, str2, aVar, i4);
        }
    }

    public static final void c(h0 h0Var, q qVar, v vVar, w wVar, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        g gVar = g.f9047f;
        c0127p.X(429978603);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(h0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(gVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.g(vVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.g(wVar) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i5 |= c0127p.i(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i5) == 74898 && c0127p.C()) {
            c0127p.Q();
        } else {
            int i6 = i5 & 112;
            int i7 = i5 & 14;
            boolean z3 = (i6 == 32) | (i7 == 4);
            Object objL = c0127p.L();
            if (z3 || objL == C0119l.f2024a) {
                objL = new f0(1, h0Var);
                c0127p.f0(objL);
            }
            a(h0Var, androidx.compose.ui.layout.a.a(qVar, (D2.f) objL), vVar, wVar, aVar, c0127p, 196608 | i7 | i6 | (i5 & 7168) | (57344 & i5) | ((i5 << 6) & 29360128));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0638d(h0Var, qVar, vVar, wVar, aVar, i4, 1);
        }
    }

    public static final l d(h0 h0Var, Object obj, C0127p c0127p) {
        c0127p.R(-902048200, 0, h0Var, null);
        boolean zG = h0Var.g();
        l lVar = l.f9062d;
        l lVar2 = l.f9064f;
        l lVar3 = l.f9063e;
        if (zG) {
            c0127p.V(2101296683);
            c0127p.q(false);
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            if (bool.booleanValue()) {
                lVar = lVar3;
            } else {
                Boolean bool2 = (Boolean) h0Var.c();
                bool2.booleanValue();
                if (bool2.booleanValue()) {
                    lVar = lVar2;
                }
            }
        } else {
            c0127p.V(2101530516);
            Object objL = c0127p.L();
            if (objL == C0119l.f2024a) {
                objL = C0103d.N(Boolean.FALSE, W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            Boolean bool3 = (Boolean) h0Var.c();
            bool3.booleanValue();
            if (bool3.booleanValue()) {
                interfaceC0102c0.setValue(Boolean.TRUE);
            }
            Boolean bool4 = (Boolean) obj;
            bool4.booleanValue();
            if (bool4.booleanValue()) {
                lVar = lVar3;
            } else if (((Boolean) interfaceC0102c0.getValue()).booleanValue()) {
                lVar = lVar2;
            }
            c0127p.q(false);
        }
        c0127p.q(false);
        return lVar;
    }
}
