package C;

import D0.C0045d;
import D0.C0048g;
import J.C0134t;
import J.C0136u;
import J.InterfaceC0102c0;
import android.content.Context;
import android.view.KeyEvent;
import java.io.File;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.j0;
import p077u0.m0;
import p077u0.n0;
import p081v0.C0897t;
import p081v0.F0;
import p081v0.H0;
import p090y.C0914b0;
import p090y.C0932k0;
import p090y.D0;
import p090y.G0;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f464g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Object obj2, int i4) {
        super(0);
        this.f462e = i4;
        this.f463f = obj;
        this.f464g = obj2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:116:0x0236 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:198:0x0245 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:202:0x01e2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:204:0x01e2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:207:0x023f */
    /* JADX WARN: Code duplicated, block: B:147:0x02dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x02de A[LOOP:4: B:138:0x02a9->B:148:0x02de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x02e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r1v42, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r3v20, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r6v21, types: [D2.a, E2.m] */
    @Override // D2.a
    public final Object a() {
        long j4;
        D0 d0D;
        C0914b0 c0914b0;
        C0048g c0048g;
        p069s0.P placementScope;
        B0.n nVar;
        p077u0.D d4;
        C0048g c0048gC;
        p064q2.y yVar = p064q2.y.f10150a;
        Object obj = this.f464g;
        Object obj2 = this.f463f;
        switch (this.f462e) {
            case 0:
                long j5 = ((P0.j) ((InterfaceC0102c0) obj).getValue()).f2770a;
                X x3 = (X) obj2;
                p005b0.c cVarG = x3.g();
                long jP = 9205357640488583168L;
                if (cVarG != null) {
                    C0914b0 c0914b1 = x3.f424d;
                    C0048g c0048g2 = c0914b1 != null ? c0914b1.f12394a.f12519a : null;
                    if (c0048g2 != null && c0048g2.f655a.length() != 0) {
                        p090y.O o4 = (p090y.O) x3.f435o.getValue();
                        int i4 = o4 == null ? -1 : a0.f452a[o4.ordinal()];
                        if (i4 != -1) {
                            if (i4 == 1 || i4 == 2) {
                                long j6 = x3.j().f2272b;
                                int i5 = D0.I.f626c;
                                j4 = j6 >> 32;
                            } else {
                                if (i4 != 3) {
                                    throw new B1.c();
                                }
                                long j7 = x3.j().f2272b;
                                int i6 = D0.I.f626c;
                                j4 = j7 & 4294967295L;
                            }
                            int i7 = (int) j4;
                            C0914b0 c0914b2 = x3.f424d;
                            if (c0914b2 != null && (d0D = c0914b2.d()) != null && (c0914b0 = x3.f424d) != null && (c0048g = c0914b0.f12394a.f12519a) != null) {
                                x3.f422b.a(i7);
                                int iC = E1.b.C(i7, 0, c0048g.f655a.length());
                                float fD = p005b0.c.d(d0D.d(cVarG.f7060a));
                                D0.G g4 = d0D.f12288a;
                                int iE = g4.e(iC);
                                float f4 = g4.f(iE);
                                float fG = g4.g(iE);
                                float fB = E1.b.B(fD, Math.min(f4, fG), Math.max(f4, fG));
                                if (P0.j.a(j5, 0L) || Math.abs(fD - fB) <= ((int) (j5 >> 32)) / 2) {
                                    D0.n nVar2 = g4.f616b;
                                    float fD2 = nVar2.d(iE);
                                    jP = p000a.a.P(fB, ((nVar2.b(iE) - fD2) / 2) + fD2);
                                }
                            }
                        }
                    }
                }
                return new p005b0.c(jP);
            case 1:
                p041l.D d5 = (p041l.D) obj2;
                Object[] objArr = d5.f8716b;
                long[] jArr = d5.f8715a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j8 = jArr[i8];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i9 = 8 - ((~(i8 - length)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((255 & j8) < 128) {
                                    ((C0136u) obj).x(objArr[(i8 << 3) + i10]);
                                }
                                j8 >>= 8;
                            }
                            if (i9 == 8) {
                                if (i8 != length) {
                                    i8++;
                                }
                            }
                        } else if (i8 != length) {
                            i8++;
                        }
                    }
                }
                return yVar;
            case 2:
                ((Z.c) obj2).f5355s.invoke((Z.d) obj);
                return yVar;
            case 3:
                ((E2.w) obj2).f881d = ((p001a0.t) obj).I0();
                return yVar;
            case 4:
                ((p039k1.b) obj).getClass();
                String strConcat = "ar_music_prefs".concat(".preferences_pb");
                E2.l.e("fileName", strConcat);
                return new File(((Context) obj2).getApplicationContext().getFilesDir(), "datastore/".concat(strConcat));
            case 5:
                ((S2.i) obj2).l(obj);
                return yVar;
            case 6:
                ((E2.w) obj2).f881d = AbstractC0807f.i((p057p.N) obj, p069s0.O.f10622a);
                return yVar;
            case 7:
                C0134t c0134t = ((p077u0.D) obj2).f11148y;
                if ((((V.p) c0134t.f2110f).f3692g & 8) != 0) {
                    for (V.p pVar = (n0) c0134t.f2109e; pVar != null; pVar = pVar.f3693h) {
                        if ((pVar.f3691f & 8) != 0) {
                            ?? F3 = pVar;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof m0) {
                                    m0 m0Var = (m0) F3;
                                    E2.w wVar = (E2.w) obj;
                                    if (m0Var.g0()) {
                                        B0.i iVar = new B0.i();
                                        wVar.f881d = iVar;
                                        iVar.f286f = true;
                                    }
                                    if (m0Var.j0()) {
                                        ((B0.i) wVar.f881d).f285e = true;
                                    }
                                    m0Var.B((B0.i) wVar.f881d);
                                } else if ((F3.f3691f & 8) != 0 && (F3 instanceof AbstractC0815n)) {
                                    V.p pVar2 = ((AbstractC0815n) F3).f11357r;
                                    int i11 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar2 != null) {
                                        if ((pVar2.f3691f & 8) != 0) {
                                            i11++;
                                            dVar = dVar;
                                            if (i11 == 1) {
                                                F3 = pVar2;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new V.p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar.c(pVar2);
                                            }
                                        }
                                        pVar2 = pVar2.f3694i;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                F3 = AbstractC0807f.f(dVar);
                            }
                        }
                    }
                }
                return yVar;
            case 8:
                p077u0.K k4 = (p077u0.K) obj2;
                p077u0.Z z3 = k4.a().f11292q;
                if (z3 == null || (placementScope = z3.f11236l) == null) {
                    placementScope = ((C0897t) p077u0.G.a(k4.f11206a)).getPlacementScope();
                }
                p077u0.J j9 = (p077u0.J) obj;
                D2.c cVar = j9.f11184C;
                if (cVar == null) {
                    p077u0.Z zA = k4.a();
                    long j10 = j9.D;
                    float f5 = j9.E;
                    placementScope.getClass();
                    p069s0.P.a(placementScope, zA);
                    zA.q0(P0.h.c(j10, zA.f10628h), f5, null);
                } else {
                    p077u0.Z zA2 = k4.a();
                    long j11 = j9.D;
                    float f6 = j9.E;
                    placementScope.getClass();
                    p069s0.P.a(placementScope, zA2);
                    zA2.q0(P0.h.c(j11, zA2.f10628h), f6, cVar);
                }
                return yVar;
            case 9:
                D2.c cVarN = ((j0) obj2).f11353d.n();
                if (cVarN != null) {
                    p077u0.N n4 = (p077u0.N) obj;
                    n4.getClass();
                    cVarN.invoke(new p077u0.M(n4));
                }
                return yVar;
            case 10:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj));
            case 11:
                F0 f7 = (F0) obj2;
                B0.g gVar = f7.f11745h;
                B0.g gVar2 = f7.f11746i;
                Float f8 = f7.f11743f;
                Float f9 = f7.f11744g;
                float fFloatValue = (gVar == null || f8 == null) ? 0.0f : ((Number) gVar.f254a.a()).floatValue() - f8.floatValue();
                float fFloatValue2 = (gVar2 == null || f9 == null) ? 0.0f : ((Number) gVar2.f254a.a()).floatValue() - f9.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    p081v0.D d6 = (p081v0.D) obj;
                    int iW = d6.w(f7.f11741d);
                    H0 h4 = (H0) d6.l().f(d6.f11724n);
                    if (h4 != null) {
                        try {
                            p016e1.d dVar2 = d6.f11725o;
                            if (dVar2 != null) {
                                dVar2.f7702a.setBoundsInScreen(d6.c(h4));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    d6.f11714d.invalidate();
                    H0 h5 = (H0) d6.l().f(iW);
                    if (h5 != null && (nVar = h5.f11751a) != null && (d4 = nVar.f294c) != null) {
                        if (gVar != null) {
                            d6.f11727q.i(iW, gVar);
                        }
                        if (gVar2 != null) {
                            d6.f11728r.i(iW, gVar2);
                        }
                        d6.s(d4);
                    }
                }
                if (gVar != null) {
                    f7.f11743f = (Float) gVar.f254a.a();
                }
                if (gVar2 != null) {
                    f7.f11744g = (Float) gVar2.f254a.a();
                }
                return yVar;
            case 12:
                p005b0.d dVar3 = (p005b0.d) obj2;
                if (dVar3 != null) {
                    return dVar3;
                }
                p077u0.Z z4 = (p077u0.Z) obj;
                if (!z4.V0().f3701p) {
                    z4 = null;
                }
                if (z4 != null) {
                    return android.support.v4.media.session.b.k(0L, p3.d.R(z4.f10626f));
                }
                return null;
            case 13:
                J0.w wVar2 = (J0.w) obj2;
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) obj;
                if (!D0.I.a(wVar2.f2272b, ((J0.w) interfaceC0102c0.getValue()).f2272b)) {
                    interfaceC0102c0.setValue(wVar2);
                } else if (!E2.l.a(wVar2.f2273c, ((J0.w) interfaceC0102c0.getValue()).f2273c)) {
                    interfaceC0102c0.setValue(wVar2);
                }
                return yVar;
            case 14:
                G0 g5 = (G0) obj2;
                if (g5 != null) {
                    T.t tVar = g5.f12317d;
                    if (tVar.isEmpty()) {
                        c0048gC = g5.f12316c;
                    } else {
                        C0045d c0045d = new C0045d();
                        c0045d.b(g5.f12314a);
                        C0932k0 c0932k0 = new C0932k0(c0045d);
                        int size = tVar.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            ((D2.c) tVar.get(i12)).invoke(c0932k0);
                        }
                        c0048gC = c0045d.c();
                    }
                    g5.f12316c = c0048gC;
                    if (c0048gC != null) {
                        return c0048gC;
                    }
                }
                return (C0048g) obj;
            default:
                ((C0914b0) obj2).f12414u.invoke(new J0.l(((J0.m) obj).f2251e));
                return Boolean.TRUE;
        }
    }
}
