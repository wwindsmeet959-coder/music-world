package p090y;

import D0.F;
import D0.G;
import D0.n;
import D0.p;
import D2.c;
import J0.w;
import P0.a;
import P0.b;
import P0.e;
import P0.k;
import T.i;
import T.u;
import androidx.media3.common.util.Log;
import java.util.List;
import p067r2.x;
import p069s0.AbstractC0754c;
import p069s0.H;
import p069s0.I;
import p069s0.InterfaceC0766o;
import p069s0.J;
import p3.d;
import p3.l;

/* JADX INFO: renamed from: y.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0942v implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f12611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f12612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J0 f12613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f12614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12615f;

    public C0942v(C0914b0 c0914b0, c cVar, w wVar, J0 j4, b bVar, int i4) {
        this.f12610a = c0914b0;
        this.f12611b = cVar;
        this.f12612c = wVar;
        this.f12613d = j4;
        this.f12614e = bVar;
        this.f12615f = i4;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:73:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0171  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0275  */
    /* JADX WARN: Code duplicated, block: B:99:0x027d  */
    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        boolean z3;
        D0 d4;
        int iJ;
        int iMin;
        int iH;
        int i4;
        p pVar;
        int iG;
        int iMin2;
        int iMin3;
        int i5;
        int iO;
        G g4;
        p pVar2;
        C0942v c0942v;
        C0914b0 c0914b0;
        C0914b0 c0914b1 = this.f12610a;
        i iVarC = u.c();
        c cVarF = iVarC != null ? iVarC.f() : null;
        i iVarD = u.d(iVarC);
        try {
            D0 d0D = c0914b1.d();
            u.f(iVarC, iVarD, cVarF);
            G g5 = d0D != null ? d0D.f12288a : null;
            l0 l0Var = c0914b1.f12394a;
            k layoutDirection = j4.getLayoutDirection();
            int i6 = l0Var.f12524f;
            boolean z4 = l0Var.f12523e;
            int i7 = l0Var.f12521c;
            if (g5 != null) {
                n nVar = g5.f616b;
                if (nVar.f677a.b()) {
                    z3 = z4;
                    d4 = d0D;
                    l0Var.a(layoutDirection);
                    iJ = a.j(j5);
                    iMin = Log.LOG_LEVEL_OFF;
                    iH = ((!z3 || G2.a.r(i6, 2)) && a.d(j5)) ? a.h(j5) : Integer.MAX_VALUE;
                    if (z3 && G2.a.r(i6, 2)) {
                        i4 = 1;
                    } else {
                        i4 = i7;
                    }
                    if (iJ != iH) {
                        pVar2 = l0Var.f12528j;
                        if (pVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = E1.b.C(X.n(pVar2.c()), iJ, iH);
                    }
                    pVar = l0Var.f12528j;
                    if (pVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iG = a.g(j5);
                    iMin2 = Math.min(0, 262142);
                    if (iH == Integer.MAX_VALUE) {
                        iMin3 = Integer.MAX_VALUE;
                    } else {
                        iMin3 = Math.min(iH, 262142);
                    }
                    if (iMin3 == Integer.MAX_VALUE) {
                        i5 = iMin2;
                    } else {
                        i5 = iMin3;
                    }
                    iO = l.o(i5);
                    if (iG != Integer.MAX_VALUE) {
                        iMin = Math.min(iO, iG);
                    }
                    n nVar2 = new n(pVar, l.d(iMin2, iMin3, Math.min(iO, 0), iMin), i4, G2.a.r(i6, 2));
                    g4 = new G(new F(l0Var.f12519a, l0Var.f12520b, l0Var.f12527i, l0Var.f12521c, l0Var.f12523e, l0Var.f12524f, l0Var.f12525g, layoutDirection, l0Var.f12526h, j5), nVar2, l.x(j5, d.f(X.n(nVar2.f680d), X.n(nVar2.f681e))));
                } else {
                    F f4 = g5.f615a;
                    if (E2.l.a(f4.f605a, l0Var.f12519a) && f4.f606b.d(l0Var.f12520b) && E2.l.a(f4.f607c, l0Var.f12527i) && f4.f608d == i7 && f4.f609e == z4 && G2.a.r(f4.f610f, i6) && E2.l.a(f4.f611g, l0Var.f12525g) && f4.f612h == layoutDirection && E2.l.a(f4.f613i, l0Var.f12526h)) {
                        int iJ2 = a.j(j5);
                        z3 = z4;
                        long j6 = f4.f614j;
                        if (iJ2 == a.j(j6) && ((!z3 && !G2.a.r(i6, 2)) || (a.h(j5) == a.h(j6) && a.g(j5) == a.g(j6)))) {
                            c0914b1 = c0914b1;
                            d4 = d0D;
                            g4 = new G(new F(f4.f605a, l0Var.f12520b, f4.f607c, f4.f608d, f4.f609e, f4.f610f, f4.f611g, f4.f612h, f4.f613i, j5), nVar, l.x(j5, d.f(X.n(nVar.f680d), X.n(nVar.f681e))));
                        }
                    } else {
                        z3 = z4;
                    }
                    d4 = d0D;
                    l0Var.a(layoutDirection);
                    iJ = a.j(j5);
                    iMin = Log.LOG_LEVEL_OFF;
                    if (z3) {
                    }
                    if (z3) {
                        i4 = i7;
                    } else {
                        i4 = i7;
                    }
                    if (iJ != iH) {
                        pVar2 = l0Var.f12528j;
                        if (pVar2 == null) {
                            throw new IllegalStateException("layoutIntrinsics must be called first");
                        }
                        iH = E1.b.C(X.n(pVar2.c()), iJ, iH);
                    }
                    pVar = l0Var.f12528j;
                    if (pVar == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iG = a.g(j5);
                    iMin2 = Math.min(0, 262142);
                    if (iH == Integer.MAX_VALUE) {
                        iMin3 = Integer.MAX_VALUE;
                    } else {
                        iMin3 = Math.min(iH, 262142);
                    }
                    if (iMin3 == Integer.MAX_VALUE) {
                        i5 = iMin2;
                    } else {
                        i5 = iMin3;
                    }
                    iO = l.o(i5);
                    if (iG != Integer.MAX_VALUE) {
                        iMin = Math.min(iO, iG);
                    }
                    n nVar3 = new n(pVar, l.d(iMin2, iMin3, Math.min(iO, 0), iMin), i4, G2.a.r(i6, 2));
                    g4 = new G(new F(l0Var.f12519a, l0Var.f12520b, l0Var.f12527i, l0Var.f12521c, l0Var.f12523e, l0Var.f12524f, l0Var.f12525g, layoutDirection, l0Var.f12526h, j5), nVar3, l.x(j5, d.f(X.n(nVar3.f680d), X.n(nVar3.f681e))));
                }
            } else {
                z3 = z4;
                d4 = d0D;
                l0Var.a(layoutDirection);
                iJ = a.j(j5);
                iMin = Log.LOG_LEVEL_OFF;
                if (z3) {
                }
                if (z3) {
                    i4 = i7;
                } else {
                    i4 = i7;
                }
                if (iJ != iH) {
                    pVar2 = l0Var.f12528j;
                    if (pVar2 == null) {
                        throw new IllegalStateException("layoutIntrinsics must be called first");
                    }
                    iH = E1.b.C(X.n(pVar2.c()), iJ, iH);
                }
                pVar = l0Var.f12528j;
                if (pVar == null) {
                    throw new IllegalStateException("layoutIntrinsics must be called first");
                }
                iG = a.g(j5);
                iMin2 = Math.min(0, 262142);
                if (iH == Integer.MAX_VALUE) {
                    iMin3 = Integer.MAX_VALUE;
                } else {
                    iMin3 = Math.min(iH, 262142);
                }
                if (iMin3 == Integer.MAX_VALUE) {
                    i5 = iMin2;
                } else {
                    i5 = iMin3;
                }
                iO = l.o(i5);
                if (iG != Integer.MAX_VALUE) {
                    iMin = Math.min(iO, iG);
                }
                n nVar4 = new n(pVar, l.d(iMin2, iMin3, Math.min(iO, 0), iMin), i4, G2.a.r(i6, 2));
                g4 = new G(new F(l0Var.f12519a, l0Var.f12520b, l0Var.f12527i, l0Var.f12521c, l0Var.f12523e, l0Var.f12524f, l0Var.f12525g, layoutDirection, l0Var.f12526h, j5), nVar4, l.x(j5, d.f(X.n(nVar4.f680d), X.n(nVar4.f681e))));
            }
            long j7 = g4.f617c;
            Integer numValueOf = Integer.valueOf((int) (j7 >> 32));
            Integer numValueOf2 = Integer.valueOf((int) (j7 & 4294967295L));
            int iIntValue = numValueOf.intValue();
            int iIntValue2 = numValueOf2.intValue();
            if (E2.l.a(g5, g4)) {
                c0942v = this;
                c0914b0 = c0914b1;
            } else {
                D0 d5 = d4;
                D0 d6 = new D0(g4, d5 != null ? d5.f12290c : null);
                c0914b0 = c0914b1;
                c0914b0.f12402i.setValue(d6);
                c0914b0.f12409p = false;
                c0942v = this;
                c0942v.f12611b.invoke(g4);
                X.t(c0914b0, c0942v.f12612c, c0942v.f12613d);
            }
            c0914b0.f12400g.setValue(new e(c0942v.f12614e.r0(c0942v.f12615f == 1 ? X.n(g4.f616b.b(0)) : 0)));
            return j4.R(iIntValue, iIntValue2, x.o(new p064q2.i(AbstractC0754c.f10648a, Integer.valueOf(Math.round(g4.f618d))), new p064q2.i(AbstractC0754c.f10649b, Integer.valueOf(Math.round(g4.f619e)))), C0927i.f12447g);
        } catch (Throwable th) {
            u.f(iVarC, iVarD, cVarF);
            throw th;
        }
    }

    @Override // p069s0.H
    public final int f(InterfaceC0766o interfaceC0766o, List list, int i4) {
        C0914b0 c0914b0 = this.f12610a;
        c0914b0.f12394a.a(interfaceC0766o.getLayoutDirection());
        p pVar = c0914b0.f12394a.f12528j;
        if (pVar != null) {
            return X.n(pVar.c());
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }
}
