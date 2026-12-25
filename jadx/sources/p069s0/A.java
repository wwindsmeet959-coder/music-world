package p069s0;

import A.K;
import B0.i;
import C.InterfaceC0030n;
import D0.C0042a;
import D2.c;
import E2.l;
import E2.m;
import J.C0108f0;
import J0.p;
import S0.b;
import S2.e;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p009c0.r;
import p015e0.d;
import p064q2.y;
import p076u.o;
import p076u.w;
import p077u0.D;
import p077u0.E;
import p077u0.InterfaceC0802a;
import p077u0.Z;
import p080v.C0859u;
import p081v0.AbstractC0887n0;
import p081v0.C0877i0;
import p081v0.C0889o0;
import p081v0.C0893q0;
import p090y.B0;
import p090y.O;

/* JADX INFO: loaded from: classes.dex */
public final class A extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10594f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(int i4, Object obj) {
        super(1);
        this.f10593e = i4;
        this.f10594f = obj;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [s0.Q, u0.a] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        boolean z3;
        int i4;
        switch (this.f10593e) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                X x3 = (X) entry.getValue();
                D d4 = (D) this.f10594f;
                int iK = d4.f10609p.k(key);
                if (iK < 0 || iK >= d4.f10601h) {
                    x3.a();
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 1:
                float f4 = -((Number) obj).floatValue();
                w wVar = (w) this.f10594f;
                if ((f4 < 0.0f && !wVar.d()) || (f4 > 0.0f && !wVar.a())) {
                    f4 = 0.0f;
                } else {
                    if (Math.abs(wVar.f11095h) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + wVar.f11095h).toString());
                    }
                    float f5 = wVar.f11095h + f4;
                    wVar.f11095h = f5;
                    if (Math.abs(f5) > 0.5f) {
                        o oVar = (o) wVar.f11093f.getValue();
                        float f6 = wVar.f11095h;
                        int iRound = Math.round(f6);
                        o oVar2 = wVar.f11090c;
                        boolean zA = oVar.a(iRound, !wVar.f11089b);
                        if (zA && oVar2 != null) {
                            zA = oVar2.a(iRound, true);
                        }
                        if (zA) {
                            wVar.f(oVar, wVar.f11089b, true);
                            wVar.f11109v.setValue(y.f10150a);
                            wVar.h(f6 - wVar.f11095h, oVar);
                        } else {
                            D d5 = wVar.f11098k;
                            if (d5 != null) {
                                d5.k();
                            }
                            wVar.h(f6 - wVar.f11095h, wVar.g());
                        }
                    }
                    if (Math.abs(wVar.f11095h) > 0.5f) {
                        f4 -= wVar.f11095h;
                        wVar.f11095h = 0.0f;
                    }
                }
                return Float.valueOf(-f4);
            case 2:
                InterfaceC0802a interfaceC0802a = (InterfaceC0802a) obj;
                if (interfaceC0802a.K()) {
                    if (interfaceC0802a.l().f11151b) {
                        interfaceC0802a.H();
                    }
                    Iterator it = interfaceC0802a.l().f11156g.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        E e4 = (E) this.f10594f;
                        if (zHasNext) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            E.a(e4, (C0765n) entry2.getKey(), ((Number) entry2.getValue()).intValue(), interfaceC0802a.v());
                        } else {
                            Z z4 = interfaceC0802a.v().f11292q;
                            l.b(z4);
                            while (!z4.equals(e4.f11150a.v())) {
                                for (C0765n c0765n : e4.b(z4).keySet()) {
                                    E.a(e4, c0765n, e4.c(z4, c0765n), z4);
                                }
                                z4 = z4.f11292q;
                                l.b(z4);
                            }
                        }
                    }
                }
                return y.f10150a;
            case 3:
                return new b(4, (C0859u) this.f10594f);
            case 4:
                return new b(6, (p080v.A) this.f10594f);
            case 5:
                return new b(7, (C0877i0) this.f10594f);
            case 6:
                boolean zCompareAndSet = AbstractC0887n0.f11964b.compareAndSet(false, true);
                y yVar = y.f10150a;
                if (zCompareAndSet) {
                    ((e) this.f10594f).l(yVar);
                }
                return yVar;
            case 7:
                d dVar = (d) obj;
                r rVarJ = dVar.I().j();
                C0042a c0042a = ((C0889o0) this.f10594f).f11970g;
                if (c0042a != null) {
                    c0042a.invoke(rVarJ, (p019f0.b) dVar.I().f1745f);
                }
                return y.f10150a;
            case 8:
                p pVar = (p) obj;
                K k4 = pVar.f2256b;
                if (k4 != null) {
                    pVar.a(k4);
                    pVar.f2256b = null;
                }
                C0893q0 c0893q0 = (C0893q0) this.f10594f;
                L.d dVar2 = c0893q0.f11995d;
                int i5 = dVar2.f2478f;
                if (i5 > 0) {
                    Object[] objArr = dVar2.f2476d;
                    i4 = 0;
                    while (!l.a((WeakReference) objArr[i4], pVar)) {
                        i4++;
                        if (i4 >= i5) {
                            i4 = -1;
                        }
                    }
                } else {
                    i4 = -1;
                }
                L.d dVar3 = c0893q0.f11995d;
                if (i4 >= 0) {
                    dVar3.o(i4);
                }
                if (dVar3.l()) {
                    c0893q0.f11993b.a();
                }
                return y.f10150a;
            case 9:
                ((C0042a) this.f10594f).invoke((r) obj, null);
                return y.f10150a;
            case 10:
                ((i) obj).g(C.E.f367c, new C.D(O.f12350d, ((InterfaceC0030n) this.f10594f).a(), 2, true));
                return y.f10150a;
            case 11:
                float[] fArr = ((p009c0.D) obj).f7200a;
                r rVar = (r) this.f10594f;
                if (rVar.U()) {
                    W.g(rVar).k0(rVar, fArr);
                }
                return y.f10150a;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                B0 b4 = (B0) this.f10594f;
                float f7 = b4.f12261a.f() + fFloatValue;
                C0108f0 c0108f0 = b4.f12262b;
                float f8 = c0108f0.f();
                C0108f0 c0108f1 = b4.f12261a;
                if (f7 > f8) {
                    fFloatValue = c0108f0.f() - c0108f1.f();
                } else if (f7 < 0.0f) {
                    fFloatValue = -c0108f1.f();
                }
                c0108f1.i(c0108f1.f() + fFloatValue);
                return Float.valueOf(fFloatValue);
        }
    }
}
