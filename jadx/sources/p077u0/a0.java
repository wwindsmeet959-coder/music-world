package p077u0;

import L.d;
import V.o;
import V.p;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import p001a0.c;
import p001a0.f;
import p001a0.n;
import p001a0.t;
import p013d1.r;
import p041l.E;
import p041l.x;
import p062q0.a;
import p069s0.InterfaceC0769s;
import p072t.T;
import p073t0.e;
import p080v.C0843d;
import p081v0.C0897t;
import p090y.H0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f11302a;

    static {
        x xVar = E.f8720a;
        f11302a = new x();
    }

    public static final void a(p pVar) {
        if (pVar.f3701p) {
            b(pVar, -1, 1);
        } else {
            r.r("autoInvalidateInsertedNode called on unattached node");
            throw null;
        }
    }

    public static final void b(p pVar, int i4, int i5) {
        if (!(pVar instanceof AbstractC0815n)) {
            c(pVar, i4 & pVar.f3691f, i5);
            return;
        }
        AbstractC0815n abstractC0815n = (AbstractC0815n) pVar;
        c(pVar, abstractC0815n.f11356q & i4, i5);
        int i6 = (~abstractC0815n.f11356q) & i4;
        for (p pVar2 = abstractC0815n.f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
            b(pVar2, i6, i5);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: a0.n */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: V.p */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(p pVar, int i4, int i5) {
        if (i5 != 0 || pVar.x0()) {
            if ((i4 & 2) != 0 && (pVar instanceof InterfaceC0823w)) {
                AbstractC0807f.o((InterfaceC0823w) pVar);
                if (i5 == 2) {
                    Z zT = AbstractC0807f.t(pVar, 2);
                    zT.f11293r = true;
                    zT.E.a();
                    if (zT.f11289G != null) {
                        zT.q1(null, false);
                        zT.f11290o.Q(false);
                    }
                }
            }
            if ((i4 & 128) != 0 && (pVar instanceof InterfaceC0822v) && i5 != 2) {
                AbstractC0807f.v(pVar).A();
            }
            if ((i4 & 256) != 0 && (pVar instanceof InterfaceC0817p) && i5 != 2) {
                D dV = AbstractC0807f.v(pVar);
                K k4 = dV.f11149z;
                if (!k4.f11210e && !k4.f11209d && !dV.f11123F) {
                    C0897t c0897t = (C0897t) G.a(dV);
                    ((d) c0897t.f12021J.f11252e.f1e).c(dV);
                    dV.f11123F = true;
                    c0897t.E(null);
                }
            }
            if ((i4 & 4) != 0 && (pVar instanceof InterfaceC0816o)) {
                AbstractC0807f.n((InterfaceC0816o) pVar);
            }
            if ((i4 & 8) != 0 && (pVar instanceof m0)) {
                AbstractC0807f.p((m0) pVar);
            }
            if ((i4 & 64) != 0 && (pVar instanceof i0)) {
                K k5 = AbstractC0807f.v((i0) pVar).f11149z;
                k5.f11223r.f11197r = true;
                I i6 = k5.f11224s;
                if (i6 != null) {
                    i6.f11178w = true;
                }
            }
            if ((i4 & 1024) != 0 && (pVar instanceof t) && i5 != 2) {
                p001a0.d.q((t) pVar);
            }
            if ((i4 & 2048) != 0 && (pVar instanceof n)) {
                n nVar = (n) pVar;
                C0808g.f11328b = null;
                nVar.z(C0808g.f11327a);
                if (C0808g.f11328b != null) {
                    if (i5 == 2) {
                        p pVar2 = ((p) nVar).f3689d;
                        if (!pVar2.f3701p) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        d dVar = new d(new p[16]);
                        p pVar3 = pVar2.f3694i;
                        if (pVar3 == null) {
                            AbstractC0807f.b(dVar, pVar2);
                        } else {
                            dVar.c(pVar3);
                        }
                        while (dVar.m()) {
                            p pVarF = (p) dVar.o(dVar.f2478f - 1);
                            if ((pVarF.f3692g & 1024) == 0) {
                                AbstractC0807f.b(dVar, pVarF);
                            } else {
                                while (pVarF != null) {
                                    if ((pVarF.f3691f & 1024) != 0) {
                                        d dVar2 = null;
                                        while (pVarF != null) {
                                            if (pVarF instanceof t) {
                                                p001a0.d.q((t) pVarF);
                                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                                int i7 = 0;
                                                for (p pVar4 = ((AbstractC0815n) pVarF).f11357r; pVar4 != null; pVar4 = pVar4.f3694i) {
                                                    if ((pVar4.f3691f & 1024) != 0) {
                                                        i7++;
                                                        if (i7 == 1) {
                                                            pVarF = pVar4;
                                                        } else {
                                                            if (dVar2 == null) {
                                                                dVar2 = new d(new p[16]);
                                                            }
                                                            if (pVarF != null) {
                                                                dVar2.c(pVarF);
                                                                pVarF = null;
                                                            }
                                                            dVar2.c(pVar4);
                                                        }
                                                    }
                                                }
                                                if (i7 == 1) {
                                                }
                                            }
                                            pVarF = AbstractC0807f.f(dVar2);
                                        }
                                        break;
                                    }
                                    pVarF = pVarF.f3694i;
                                }
                            }
                        }
                    } else {
                        f fVar = ((b) ((C0897t) AbstractC0807f.w(nVar)).getFocusOwner()).f5837g;
                        fVar.b(fVar.f5561e, nVar);
                    }
                }
            }
            if ((i4 & 4096) == 0 || !(pVar instanceof c)) {
                return;
            }
            c cVar = (c) pVar;
            f fVar2 = ((b) ((C0897t) AbstractC0807f.w(cVar)).getFocusOwner()).f5837g;
            fVar2.b(fVar2.f5560d, cVar);
        }
    }

    public static final void d(p pVar) {
        if (pVar.f3701p) {
            b(pVar, -1, 0);
        } else {
            r.r("autoInvalidateUpdatedNode called on unattached node");
            throw null;
        }
    }

    public static final int e(o oVar) {
        int i4 = oVar instanceof InterfaceC0769s ? 3 : 1;
        if (oVar instanceof Z.f) {
            i4 |= 4;
        }
        if (oVar instanceof AppendedSemanticsElement) {
            i4 |= 8;
        }
        if ((oVar instanceof T) || (oVar instanceof e)) {
            i4 |= 32;
        }
        if (oVar instanceof C0843d) {
            i4 |= 256;
        }
        return oVar instanceof H0 ? i4 | 64 : i4;
    }

    public static final int f(p pVar) {
        int i4 = pVar.f3691f;
        if (i4 != 0) {
            return i4;
        }
        Class<?> cls = pVar.getClass();
        x xVar = f11302a;
        int iC = xVar.c(cls);
        if (iC >= 0) {
            return xVar.f8808c[iC];
        }
        int i5 = pVar instanceof InterfaceC0823w ? 3 : 1;
        if (pVar instanceof InterfaceC0816o) {
            i5 |= 4;
        }
        if (pVar instanceof m0) {
            i5 |= 8;
        }
        if (pVar instanceof k0) {
            i5 |= 16;
        }
        if (pVar instanceof p073t0.d) {
            i5 |= 32;
        }
        if (pVar instanceof i0) {
            i5 |= 64;
        }
        if (pVar instanceof InterfaceC0822v) {
            i5 |= 128;
        }
        if (pVar instanceof InterfaceC0817p) {
            i5 |= 256;
        }
        if (pVar instanceof t) {
            i5 |= 1024;
        }
        if (pVar instanceof n) {
            i5 |= 2048;
        }
        if (pVar instanceof c) {
            i5 |= 4096;
        }
        if (pVar instanceof p046m0.e) {
            i5 |= 8192;
        }
        if (pVar instanceof a) {
            i5 |= 16384;
        }
        if (pVar instanceof InterfaceC0813l) {
            i5 |= 32768;
        }
        int i6 = pVar instanceof p0 ? 262144 | i5 : i5;
        xVar.f(i6, cls);
        return i6;
    }

    public static final int g(p pVar) {
        if (!(pVar instanceof AbstractC0815n)) {
            return f(pVar);
        }
        AbstractC0815n abstractC0815n = (AbstractC0815n) pVar;
        int iG = abstractC0815n.f11356q;
        for (p pVar2 = abstractC0815n.f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
            iG |= g(pVar2);
        }
        return iG;
    }

    public static final boolean h(int i4) {
        return (i4 & 128) != 0;
    }
}
