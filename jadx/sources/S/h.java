package S;

import A.A;
import A.G;
import D0.AbstractC0053l;
import D0.B;
import D0.C0046e;
import D0.C0048g;
import D0.F;
import D0.H;
import D0.I;
import E2.w;
import J.C0110g0;
import J.InterfaceC0102c0;
import J0.C;
import Q2.X;
import android.view.DragEvent;
import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import p001a0.t;
import p008c.x;
import p008c.z;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.M;
import p009c0.O;
import p009c0.U;
import p009c0.r;
import p053o.a0;
import p064q2.y;
import p065r.C0720k;
import p065r.C0738t0;
import p065r.C0744w0;
import p069s0.J;
import p069s0.P;
import p069s0.Q;
import p072t.Y;
import p072t.Z;
import p076u.p;
import p077u0.AbstractC0807f;
import p077u0.o0;
import p077u0.p0;
import p081v0.C0897t;
import p081v0.ViewOnDragListenerC0881k0;
import p090y.C0914b0;
import p090y.C0916c0;
import p090y.C0932k0;
import p090y.D0;
import p090y.G0;
import p090y.J0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3070h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: D2.c */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(t tVar, androidx.compose.ui.focus.b bVar, D2.c cVar) {
        super(1);
        this.f3067e = 2;
        this.f3068f = tVar;
        this.f3069g = bVar;
        this.f3070h = (E2.m) cVar;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [D2.c, E2.m] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        H hA;
        H hA2;
        H hA3;
        switch (this.f3067e) {
            case 0:
                i iVar = (i) this.f3068f;
                LinkedHashMap linkedHashMap = iVar.f3073b;
                Object obj2 = this.f3069g;
                if (linkedHashMap.containsKey(obj2)) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                iVar.f3072a.remove(obj2);
                LinkedHashMap linkedHashMap2 = iVar.f3073b;
                f fVar = (f) this.f3070h;
                linkedHashMap2.put(obj2, fVar);
                return new g(fVar, iVar, obj2, 0);
            case 1:
                p0 p0Var = (p0) obj;
                Y.e eVar = (Y.e) p0Var;
                if (((ViewOnDragListenerC0881k0) ((C0897t) AbstractC0807f.w((Y.e) this.f3069g)).getDragAndDropManager()).f11946b.contains(eVar)) {
                    DragEvent dragEvent = (DragEvent) ((G) this.f3070h).f30e;
                    if (p3.d.p(eVar, p000a.a.P(dragEvent.getX(), dragEvent.getY()))) {
                        ((w) this.f3068f).f881d = p0Var;
                        return o0.f11361f;
                    }
                }
                return o0.f11359d;
            case 2:
                t tVar = (t) obj;
                if (E2.l.a(tVar, (t) this.f3068f)) {
                    zBooleanValue = false;
                } else {
                    if (E2.l.a(tVar, ((androidx.compose.ui.focus.b) this.f3069g).f5836f)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) ((E2.m) this.f3070h).invoke(tVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 3:
                z zVar = (z) this.f3068f;
                zVar.getClass();
                InterfaceC0425t interfaceC0425t = (InterfaceC0425t) this.f3069g;
                E2.l.e("owner", interfaceC0425t);
                d.e eVar2 = (d.e) this.f3070h;
                E2.l.e("onBackPressedCallback", eVar2);
                N nA = interfaceC0425t.a();
                if (nA.f() != EnumC0421o.f6247d) {
                    eVar2.f7401b.add(new x(zVar, nA, eVar2));
                    zVar.d();
                    eVar2.f7402c = new p001a0.e(0, zVar, z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 2);
                }
                return new S0.b(3, eVar2);
            case 4:
                M m4 = (M) obj;
                a0 a0Var = (a0) this.f3068f;
                m4.c(a0Var != null ? ((Number) a0Var.getValue()).floatValue() : 1.0f);
                a0 a0Var2 = (a0) this.f3069g;
                m4.j(a0Var2 != null ? ((Number) a0Var2.getValue()).floatValue() : 1.0f);
                m4.k(a0Var2 != null ? ((Number) a0Var2.getValue()).floatValue() : 1.0f);
                a0 a0Var3 = (a0) this.f3070h;
                m4.z(a0Var3 != null ? ((U) a0Var3.getValue()).f7259a : U.f7257b);
                return y.f10150a;
            case 5:
                float fFloatValue = ((Number) obj).floatValue();
                C0720k c0720k = (C0720k) this.f3068f;
                float f4 = c0720k.f10418s ? 1.0f : -1.0f;
                C0744w0 c0744w0 = c0720k.f10417r;
                long jD = c0744w0.d(c0744w0.g(f4 * fFloatValue));
                C0744w0 c0744w1 = ((C0738t0) this.f3070h).f10495a;
                float f5 = c0744w0.f(c0744w0.d(C0744w0.a(c0744w1, c0744w1.f10516h, jD, 1))) * f4;
                if (Math.abs(f5) < Math.abs(fFloatValue)) {
                    String str = "Scroll animation cancelled because scroll was not consumed (" + f5 + " < " + fFloatValue + ')';
                    X x3 = (X) this.f3069g;
                    CancellationException cancellationException = new CancellationException(str);
                    cancellationException.initCause(null);
                    x3.b(cancellationException);
                }
                return y.f10150a;
            case 6:
                P p4 = (P) obj;
                p072t.X x4 = (p072t.X) this.f3068f;
                boolean z3 = x4.f10822s;
                J j4 = (J) this.f3070h;
                Q q4 = (Q) this.f3069g;
                if (z3) {
                    P.f(p4, q4, j4.S(x4.f10820q), j4.S(x4.f10821r));
                } else {
                    P.d(p4, q4, j4.S(x4.f10820q), j4.S(x4.f10821r));
                }
                return y.f10150a;
            case 7:
                P p5 = (P) obj;
                Y y3 = (Y) this.f3068f;
                boolean z4 = y3.f10827u;
                J j5 = (J) this.f3070h;
                Q q5 = (Q) this.f3069g;
                if (z4) {
                    P.f(p5, q5, j5.S(y3.f10823q), j5.S(y3.f10824r));
                } else {
                    P.d(p5, q5, j5.S(y3.f10823q), j5.S(y3.f10824r));
                }
                return y.f10150a;
            case 8:
                p072t.a0 a0Var4 = (p072t.a0) this.f3070h;
                Z z5 = a0Var4.f10836q;
                J j6 = (J) this.f3069g;
                P.d((P) obj, (Q) this.f3068f, j6.S(z5.a(j6.getLayoutDirection())), j6.S(a0Var4.f10836q.f10829b));
                return y.f10150a;
            case 9:
                P p6 = (P) obj;
                ArrayList arrayList = (ArrayList) this.f3068f;
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    p pVar = (p) this.f3069g;
                    if (i4 >= size) {
                        if (pVar != null) {
                            pVar.b(p6);
                        }
                        ((InterfaceC0102c0) this.f3070h).getValue();
                        return y.f10150a;
                    }
                    p pVar2 = (p) arrayList.get(i4);
                    if (pVar2 != pVar) {
                        pVar2.b(p6);
                    }
                    i4++;
                }
                break;
            case 10:
                J0.w wVar = (J0.w) obj;
                ((InterfaceC0102c0) this.f3069g).setValue(wVar);
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f3070h;
                boolean zA = E2.l.a((String) interfaceC0102c0.getValue(), wVar.f2271a.f655a);
                C0048g c0048g = wVar.f2271a;
                interfaceC0102c0.setValue(c0048g.f655a);
                if (!zA) {
                    ((D2.c) this.f3068f).invoke(c0048g.f655a);
                }
                return y.f10150a;
            case 11:
                p015e0.d dVar = (p015e0.d) obj;
                C0914b0 c0914b0 = (C0914b0) this.f3068f;
                D0 d0D = c0914b0.d();
                if (d0D != null) {
                    r rVarJ = dVar.I().j();
                    long j7 = ((I) c0914b0.f12417x.getValue()).f627a;
                    long j8 = ((I) c0914b0.f12418y.getValue()).f627a;
                    long j9 = c0914b0.f12416w;
                    boolean zB = I.b(j7);
                    J0 j10 = (J0) this.f3070h;
                    D0.G g4 = d0D.f12288a;
                    F f6 = g4.f615a;
                    T2.I i5 = c0914b0.f12415v;
                    if (!zB) {
                        i5.e(j9);
                        int iE = I.e(j7);
                        j10.a(iE);
                        int iD = I.d(j7);
                        j10.a(iD);
                        if (iE != iD) {
                            rVarJ.s(g4.j(iE, iD), i5);
                        }
                    } else if (I.b(j8)) {
                        long j11 = ((J0.w) this.f3069g).f2272b;
                        if (!I.b(j11)) {
                            i5.e(j9);
                            int iE2 = I.e(j11);
                            j10.a(iE2);
                            int iD2 = I.d(j11);
                            j10.a(iD2);
                            if (iE2 != iD2) {
                                rVarJ.s(g4.j(iE2, iD2), i5);
                            }
                        }
                    } else {
                        long jC = f6.f606b.c();
                        C0518u c0518u = new C0518u(jC);
                        if (jC == 16) {
                            c0518u = null;
                        }
                        long j12 = c0518u != null ? c0518u.f7301a : C0518u.f7293b;
                        i5.e(C0518u.c(C0518u.e(j12) * 0.2f, j12));
                        int iE3 = I.e(j8);
                        j10.a(iE3);
                        int iD3 = I.d(j8);
                        j10.a(iD3);
                        if (iE3 != iD3) {
                            rVarJ.s(g4.j(iE3, iD3), i5);
                        }
                    }
                    long j13 = g4.f617c;
                    float f7 = (int) (j13 >> 32);
                    D0.n nVar = g4.f616b;
                    boolean z6 = ((f7 > nVar.f680d ? 1 : (f7 == nVar.f680d ? 0 : -1)) < 0 || nVar.f679c || (((float) ((int) (j13 & 4294967295L))) > nVar.f681e ? 1 : (((float) ((int) (j13 & 4294967295L))) == nVar.f681e ? 0 : -1)) < 0) && !G2.a.r(f6.f610f, 3);
                    if (z6) {
                        p005b0.d dVarK = android.support.v4.media.session.b.k(0L, p3.d.m((int) (j13 >> 32), (int) (j13 & 4294967295L)));
                        rVarJ.n();
                        r.c(rVarJ, dVarK);
                    }
                    B b4 = f6.f606b.f629a;
                    O0.h hVar = b4.f595m;
                    O0.l lVar = b4.f583a;
                    if (hVar == null) {
                        hVar = O0.h.f2696b;
                    }
                    O0.h hVar2 = hVar;
                    O o4 = b4.f596n;
                    if (o4 == null) {
                        o4 = O.f7235d;
                    }
                    O o5 = o4;
                    p015e0.c cVar = b4.f597o;
                    if (cVar == null) {
                        cVar = p015e0.f.f7684b;
                    }
                    p015e0.c cVar2 = cVar;
                    try {
                        AbstractC0514p abstractC0514pC = lVar.c();
                        O0.j jVar = O0.j.f2701a;
                        if (abstractC0514pC != null) {
                            D0.n.h(nVar, rVarJ, abstractC0514pC, lVar != jVar ? lVar.a() : 1.0f, o5, hVar2, cVar2);
                        } else {
                            D0.n.g(nVar, rVarJ, lVar != jVar ? lVar.b() : C0518u.f7293b, o5, hVar2, cVar2);
                        }
                    } finally {
                        if (z6) {
                            rVarJ.l();
                        }
                    }
                }
                return y.f10150a;
            case 12:
                C c4 = (C) ((w) this.f3070h).f881d;
                J0.w wVarS = ((A) this.f3068f).s((List) obj);
                if (c4 != null) {
                    c4.a(null, wVarS);
                }
                ((p090y.A) this.f3069g).invoke(wVarS);
                return y.f10150a;
            default:
                C0932k0 c0932k0 = (C0932k0) obj;
                C0046e c0046e = (C0046e) this.f3069g;
                Object obj3 = c0046e.f651a;
                H hA4 = ((AbstractC0053l) obj3).a();
                B bC = null;
                B b5 = hA4 != null ? hA4.f621a : null;
                C0110g0 c0110g0 = ((C0916c0) this.f3070h).f12422a;
                B bC2 = (!((c0110g0.f() & 1) != 0) || (hA3 = ((AbstractC0053l) obj3).a()) == null) ? null : hA3.f622b;
                ((G0) this.f3068f).getClass();
                if (b5 != null) {
                    bC2 = b5.c(bC2);
                }
                B bC3 = ((c0110g0.f() & 2) == 0 || (hA2 = ((AbstractC0053l) obj3).a()) == null) ? null : hA2.f623c;
                if (bC2 != null) {
                    bC3 = bC2.c(bC3);
                }
                if ((c0110g0.f() & 4) != 0 && (hA = ((AbstractC0053l) obj3).a()) != null) {
                    bC = hA.f624d;
                }
                if (bC3 != null) {
                    bC = bC3.c(bC);
                }
                if (bC != null) {
                    c0932k0.f12507a.a(bC, c0046e.f652b, c0046e.f653c);
                }
                return y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Object obj, Object obj2, Object obj3, int i4) {
        super(1);
        this.f3067e = i4;
        this.f3068f = obj;
        this.f3069g = obj2;
        this.f3070h = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ArrayList arrayList, p pVar, boolean z3, InterfaceC0102c0 interfaceC0102c0) {
        super(1);
        this.f3067e = 9;
        this.f3068f = arrayList;
        this.f3069g = pVar;
        this.f3070h = interfaceC0102c0;
    }
}
