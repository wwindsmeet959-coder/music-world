package A;

import I0.C0091h;
import I0.C0096m;
import J.C0110g0;
import J.C0136u;
import J.C0147z0;
import J.EnumC0135t0;
import Q2.C0164h;
import Q2.X;
import T2.Q;
import V1.C3;
import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.os.CancellationSignal;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0507i;
import p009c0.C0510l;
import p009c0.C0511m;
import p009c0.C0518u;
import p013d1.S;
import p028h1.P;
import p031i0.C0618c;
import p053o.C0650k;
import p053o.C0656q;
import p053o.Y;
import p053o.n0;
import p053o.o0;
import p057p.C0;
import p057p.C0691q;
import p057p.C0692s;
import p057p.C0693t;
import p057p.C0696w;
import p065r.C0727n0;
import p065r.C0744w0;
import p067r2.AbstractC0750a;

/* JADX INFO: loaded from: classes.dex */
public final class J extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f45e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f46f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(int i4, Object obj) {
        super(1);
        this.f45e = i4;
        this.f46f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0262  */
    /* JADX WARN: Code duplicated, block: B:97:0x0291  */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v36, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r2v37, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r2v42, types: [D2.c, E2.m] */
    @Override // D2.c
    public final Object invoke(Object obj) throws Throwable {
        int i4;
        C0510l c0510l;
        C0091h c0091h;
        float f4;
        switch (this.f45e) {
            case 0:
                ((K) this.f46f).a((J0.i) obj);
                return p064q2.y.f10150a;
            case 1:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f46f).cancel();
                }
                return p064q2.y.f10150a;
            case 2:
                B0.s.e((B0.i) obj, ((B0.f) this.f46f).f253a);
                return p064q2.y.f10150a;
            case 3:
                ((List) obj).add((Float) ((p080v.G) this.f46f).a());
                return true;
            case 4:
                I0.J j4 = (I0.J) obj;
                return ((C0096m) this.f46f).a(new I0.J(null, j4.f1712b, j4.f1713c, j4.f1714d, j4.f1715e)).getValue();
            case 5:
                J.D.f1839e.removeFrameCallback((J.C) this.f46f);
                return p064q2.y.f10150a;
            case 6:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                C0147z0 c0147z0 = (C0147z0) this.f46f;
                synchronized (c0147z0.f2180b) {
                    try {
                        X x3 = c0147z0.f2181c;
                        if (x3 != null) {
                            Q q4 = c0147z0.f2196r;
                            EnumC0135t0 enumC0135t0 = EnumC0135t0.f2115e;
                            q4.getClass();
                            q4.i(null, enumC0135t0);
                            Q q5 = C0147z0.f2177v;
                            x3.b(cancellationException);
                            c0147z0.f2193o = null;
                            x3.i(new w(c0147z0, th, 7));
                        } else {
                            c0147z0.f2182d = cancellationException;
                            Q q6 = c0147z0.f2196r;
                            EnumC0135t0 enumC0135t1 = EnumC0135t0.f2114d;
                            q6.getClass();
                            q6.i(null, enumC0135t1);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return p064q2.y.f10150a;
            case 7:
                ((C0136u) this.f46f).w(obj);
                return p064q2.y.f10150a;
            case 8:
                S.k kVar = ((S.i) this.f46f).f3074c;
                return Boolean.valueOf(kVar != null ? kVar.a(obj) : true);
            case 9:
                ?? r4 = this.f46f;
                int size = r4.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((D2.c) r4.get(i5)).invoke(obj);
                }
                return p064q2.y.f10150a;
            case 10:
                T.w wVar = (T.w) this.f46f;
                wVar.getClass();
                synchronized (wVar.f3335f) {
                    T.v vVar = wVar.f3337h;
                    E2.l.b(vVar);
                    Object obj2 = vVar.f3319b;
                    E2.l.b(obj2);
                    int i6 = vVar.f3321d;
                    p041l.x xVar = vVar.f3320c;
                    if (xVar == null) {
                        xVar = new p041l.x();
                        vVar.f3320c = xVar;
                        vVar.f3323f.i(obj2, xVar);
                    }
                    vVar.c(obj, i6, obj2, xVar);
                }
                return p064q2.y.f10150a;
            case 11:
                p077u0.F f5 = (p077u0.F) obj;
                ((C3) this.f46f).invoke(f5);
                f5.c();
                return p064q2.y.f10150a;
            case 12:
                p009c0.M m4 = (p009c0.M) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.f46f;
                m4.l(m4.a() * shadowGraphicsLayerElement.f5822a);
                m4.u(shadowGraphicsLayerElement.f5823b);
                m4.e(shadowGraphicsLayerElement.f5824c);
                m4.d(shadowGraphicsLayerElement.f5825d);
                m4.v(shadowGraphicsLayerElement.f5826e);
                return p064q2.y.f10150a;
            case 13:
                p009c0.M m5 = (p009c0.M) obj;
                p009c0.Q q7 = (p009c0.Q) this.f46f;
                m5.j(q7.f7245q);
                m5.k(q7.f7246r);
                m5.c(q7.f7247s);
                m5.B(q7.f7248t);
                m5.F(q7.f7249u);
                m5.l(q7.f7250v);
                float f6 = q7.f7251w;
                if (m5.f7220m != f6) {
                    m5.f7211d |= 256;
                    m5.f7220m = f6;
                }
                float f7 = q7.f7252x;
                if (m5.f7221n != f7) {
                    m5.f7211d |= 512;
                    m5.f7221n = f7;
                }
                m5.i(q7.f7253y);
                float f8 = q7.f7254z;
                if (m5.f7223p != f8) {
                    m5.f7211d |= 2048;
                    m5.f7223p = f8;
                }
                m5.z(q7.f7239A);
                m5.u(q7.f7240B);
                m5.e(q7.f7241C);
                m5.h(q7.D);
                m5.d(q7.E);
                m5.v(q7.f7242F);
                int i7 = q7.f7243G;
                if (!AbstractC0514p.p(m5.f7227t, i7)) {
                    m5.f7211d |= 32768;
                    m5.f7227t = i7;
                }
                return p064q2.y.f10150a;
            case 14:
                p015e0.d dVar = (p015e0.d) obj;
                p019f0.b bVar = (p019f0.b) this.f46f;
                C0507i c0507i = bVar.f7796l;
                if (bVar.f7798n && bVar.f7806v && c0507i != null) {
                    ?? r5 = bVar.f7788d;
                    C0091h c0091hI = dVar.I();
                    long jO = c0091hI.o();
                    c0091hI.j().n();
                    try {
                        ((C0091h) ((G) c0091hI.f1744e).f30e).j().m(c0507i, 1);
                        r5.invoke(dVar);
                    } finally {
                        p046m0.a.j(c0091hI, jO);
                    }
                } else {
                    bVar.f7788d.invoke(dVar);
                }
                return p064q2.y.f10150a;
            case 15:
                Throwable th3 = (Throwable) obj;
                P p4 = (P) this.f46f;
                if (th3 != null) {
                    p4.f8053g.b(new p028h1.Q(th3));
                }
                if (p4.f8055i.f10136e != p064q2.v.f10147a) {
                    ((p035j1.i) p4.f8055i.getValue()).close();
                }
                return p064q2.y.f10150a;
            case 16:
                p031i0.C c4 = (p031i0.C) obj;
                C0618c c0618c = (C0618c) this.f46f;
                c0618c.g(c4);
                ?? r6 = c0618c.f8447i;
                if (r6 != 0) {
                    r6.invoke(c4);
                }
                return p064q2.y.f10150a;
            case 17:
                return obj == ((p041l.y) this.f46f) ? "(this)" : String.valueOf(obj);
            case 18:
                C0656q c0656q = (C0656q) obj;
                float f9 = c0656q.f9400b;
                if (f9 < 0.0f) {
                    f9 = 0.0f;
                }
                if (f9 > 1.0f) {
                    f9 = 1.0f;
                }
                float f10 = c0656q.f9401c;
                if (f10 < -0.5f) {
                    f10 = -0.5f;
                }
                if (f10 > 0.5f) {
                    f10 = 0.5f;
                }
                float f11 = c0656q.f9402d;
                float f12 = f11 >= -0.5f ? f11 : -0.5f;
                float f13 = f12 <= 0.5f ? f12 : 0.5f;
                float f14 = c0656q.f9399a;
                float f15 = f14 >= 0.0f ? f14 : 0.0f;
                return new C0518u(C0518u.b(AbstractC0514p.b(f9, f10, f13, f15 <= 1.0f ? f15 : 1.0f, p012d0.d.f7437t), (p012d0.c) this.f46f));
            case 19:
                C0650k c0650k = (C0650k) obj;
                Object value = c0650k.f9365e.getValue();
                n0 n0Var = o0.f9387a;
                ((G.u) this.f46f).invoke(value, Y.f9249m.invoke(c0650k.f9366f));
                return p064q2.y.f10150a;
            case 20:
                Throwable th4 = (Throwable) obj;
                p054o0.A a3 = (p054o0.A) this.f46f;
                C0164h c0164h = a3.f9432f;
                if (c0164h != null) {
                    c0164h.h(th4);
                }
                a3.f9432f = null;
                return p064q2.y.f10150a;
            case 21:
                Z.d dVar2 = (Z.d) obj;
                C0693t c0693t = (C0693t) this.f46f;
                if (dVar2.a() * c0693t.f9961t < 0.0f || p005b0.f.d(dVar2.f5356d.b()) <= 0.0f) {
                    return dVar2.c(p057p.r.f9947f);
                }
                float f16 = 2;
                float fMin = Math.min(P0.e.a(c0693t.f9961t, 0.0f) ? 1.0f : (float) Math.ceil(dVar2.a() * c0693t.f9961t), (float) Math.ceil(p005b0.f.d(dVar2.f5356d.b()) / f16));
                float f17 = fMin / f16;
                long jP = p000a.a.P(f17, f17);
                long jM = p3.d.m(p005b0.f.e(dVar2.f5356d.b()) - fMin, p005b0.f.b(dVar2.f5356d.b()) - fMin);
                float f18 = fMin * f16;
                boolean z3 = f18 > p005b0.f.d(dVar2.f5356d.b());
                p009c0.H hC = c0693t.f9963v.c(dVar2.f5356d.b(), dVar2.f5356d.getLayoutDirection(), dVar2);
                if (!(hC instanceof p009c0.E)) {
                    if (!(hC instanceof p009c0.G)) {
                        if (!(hC instanceof p009c0.F)) {
                            throw new B1.c();
                        }
                        AbstractC0514p abstractC0514p = c0693t.f9962u;
                        if (z3) {
                            jP = 0;
                        }
                        long j5 = jP;
                        if (z3) {
                            jM = dVar2.f5356d.b();
                        }
                        return dVar2.c(new p049n.r(abstractC0514p, z3 ? p015e0.f.f7684b : new p015e0.g(0, 0, fMin, 0.0f, 30), 1, j5, jM));
                    }
                    AbstractC0514p abstractC0514p2 = c0693t.f9962u;
                    p005b0.e eVar = ((p009c0.G) hC).f7203a;
                    if (p046m0.d.Z(eVar)) {
                        return dVar2.c(new C0692s(z3, abstractC0514p2, eVar.f7070e, f17, fMin, jP, jM, new p015e0.g(0, 0, fMin, 0.0f, 30)));
                    }
                    if (c0693t.f9960s == null) {
                        c0693t.f9960s = new C0691q();
                    }
                    C0691q c0691q = c0693t.f9960s;
                    E2.l.b(c0691q);
                    p009c0.I iH = c0691q.f9946d;
                    if (iH == null) {
                        iH = AbstractC0514p.h();
                        c0691q.f9946d = iH;
                    }
                    C0507i c0507i2 = (C0507i) iH;
                    c0507i2.i();
                    p009c0.I.b(c0507i2, eVar);
                    if (!z3) {
                        p009c0.I iH2 = AbstractC0514p.h();
                        p009c0.I.b(iH2, new p005b0.e(fMin, fMin, eVar.b() - fMin, eVar.a() - fMin, S.s(fMin, eVar.f7070e), S.s(fMin, eVar.f7071f), S.s(fMin, eVar.f7072g), S.s(fMin, eVar.f7073h)));
                        c0507i2.h(c0507i2, iH2, 0);
                    }
                    return dVar2.c(new w(c0507i2, abstractC0514p2, 23));
                }
                AbstractC0514p abstractC0514p3 = c0693t.f9962u;
                p009c0.E e4 = (p009c0.E) hC;
                if (z3) {
                    return dVar2.c(new w(e4, abstractC0514p3, 22));
                }
                if (abstractC0514p3 instanceof p009c0.S) {
                    long j6 = ((p009c0.S) abstractC0514p3).f7255e;
                    c0510l = new C0510l(j6, 5, Build.VERSION.SDK_INT >= 29 ? C0511m.f7281a.a(j6, 5) : new PorterDuffColorFilter(AbstractC0514p.F(j6), AbstractC0514p.I(5)));
                    i4 = 1;
                } else {
                    i4 = 0;
                    c0510l = null;
                }
                C0507i c0507i3 = e4.f7201a;
                p005b0.d dVarE = c0507i3.e();
                if (c0693t.f9960s == null) {
                    c0693t.f9960s = new C0691q();
                }
                C0691q c0691q2 = c0693t.f9960s;
                E2.l.b(c0691q2);
                p009c0.I iH3 = c0691q2.f9946d;
                if (iH3 == null) {
                    iH3 = AbstractC0514p.h();
                    c0691q2.f9946d = iH3;
                }
                p009c0.I i8 = iH3;
                C0507i c0507i4 = (C0507i) i8;
                c0507i4.i();
                p009c0.I.a(i8, dVarE);
                c0507i4.h(c0507i4, c0507i3, 0);
                E2.w wVar2 = new E2.w();
                C0510l c0510l2 = c0510l;
                long jF = p3.d.f((int) Math.ceil(dVarE.c()), (int) Math.ceil(dVarE.b()));
                C0691q c0691q3 = c0693t.f9960s;
                E2.l.b(c0691q3);
                C0505g c0505gF = c0691q3.f9943a;
                p009c0.r rVarA = c0691q3.f9944b;
                p009c0.B b4 = c0505gF != null ? new p009c0.B(c0505gF.a()) : null;
                if (!(b4 == null ? false : p009c0.B.a(b4.f7194a, 0))) {
                    p009c0.B b5 = c0505gF != null ? new p009c0.B(c0505gF.a()) : null;
                    i5 = b5 != null && i4 == b5.f7194a ? 1 : 0;
                }
                if (c0505gF == null || rVarA == null) {
                    c0505gF = AbstractC0514p.f((int) (jF >> 32), (int) (jF & 4294967295L), i4);
                    c0691q3.f9943a = c0505gF;
                    rVarA = AbstractC0514p.a(c0505gF);
                    c0691q3.f9944b = rVarA;
                } else {
                    float fE = p005b0.f.e(dVar2.f5356d.b());
                    Bitmap bitmap = c0505gF.f7270a;
                    if (fE > bitmap.getWidth() || p005b0.f.b(dVar2.f5356d.b()) > bitmap.getHeight() || i5 == 0) {
                        c0505gF = AbstractC0514p.f((int) (jF >> 32), (int) (jF & 4294967295L), i4);
                        c0691q3.f9943a = c0505gF;
                        rVarA = AbstractC0514p.a(c0505gF);
                        c0691q3.f9944b = rVarA;
                    }
                }
                p015e0.b bVar2 = c0691q3.f9945c;
                if (bVar2 == null) {
                    bVar2 = new p015e0.b();
                    c0691q3.f9945c = bVar2;
                }
                long jR = p3.d.R(jF);
                P0.k layoutDirection = dVar2.f5356d.getLayoutDirection();
                p015e0.a aVar = bVar2.f7679d;
                P0.b bVar3 = aVar.f7675a;
                P0.k kVar2 = aVar.f7676b;
                p009c0.r rVar = aVar.f7677c;
                long j7 = aVar.f7678d;
                aVar.f7675a = dVar2;
                aVar.f7676b = layoutDirection;
                aVar.f7677c = rVarA;
                aVar.f7678d = jR;
                rVarA.n();
                p015e0.d.N(bVar2, C0518u.f7293b, 0L, jR, 58);
                float f19 = -dVarE.f7062a;
                float f20 = -dVarE.f7063b;
                C0091h c0091h2 = bVar2.f7680e;
                ((G) c0091h2.f1744e).B(f19, f20);
                try {
                    try {
                        p015e0.d.d0(bVar2, e4.f7201a, abstractC0514p3, 0.0f, new p015e0.g(0, 0, f18, 0.0f, 30), 52);
                        float f21 = 1;
                        float fE2 = (p005b0.f.e(bVar2.b()) + f21) / p005b0.f.e(bVar2.b());
                        float fB = (p005b0.f.b(bVar2.b()) + f21) / p005b0.f.b(bVar2.b());
                        long jW = bVar2.W();
                        long jO2 = c0091h2.o();
                        c0091h2.j().n();
                        C0505g c0505g = c0505gF;
                        c0091h = c0091h2;
                        try {
                            ((G) c0091h.f1744e).x(fE2, fB, jW);
                            p015e0.d.d0(bVar2, i8, abstractC0514p3, 0.0f, null, 28);
                            try {
                                c0091h.j().l();
                                c0091h.z(jO2);
                                ((G) c0091h.f1744e).B(-f19, -f20);
                                rVarA.l();
                                aVar.f7675a = bVar3;
                                aVar.f7676b = kVar2;
                                aVar.f7677c = rVar;
                                aVar.f7678d = j7;
                                c0505g.f7270a.prepareToDraw();
                                wVar2.f881d = c0505g;
                                return dVar2.c(new D0.m(dVarE, wVar2, jF, c0510l2));
                            } catch (Throwable th5) {
                                th = th5;
                                f4 = f20;
                                ((G) c0091h.f1744e).B(-f19, -f4);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            f4 = f20;
                            try {
                                c0091h.j().l();
                                c0091h.z(jO2);
                                throw th6;
                            } catch (Throwable th7) {
                                th = th7;
                                ((G) c0091h.f1744e).B(-f19, -f4);
                                throw th;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        c0091h = c0091h2;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    c0091h = c0091h2;
                    f4 = f20;
                }
                break;
            case 22:
                long j8 = ((p005b0.c) obj).f7060a;
                C0696w c0696w = (C0696w) this.f46f;
                if (c0696w.f9888w) {
                    c0696w.f9889x.a();
                }
                return p064q2.y.f10150a;
            case 23:
                float fFloatValue = ((Number) obj).floatValue();
                C0 c5 = (C0) this.f46f;
                float f22 = c5.f9743a.f() + fFloatValue + c5.f9747e;
                float fB2 = E1.b.B(f22, 0.0f, c5.f9746d.f());
                i5 = f22 == fB2 ? 1 : 0;
                C0110g0 c0110g0 = c5.f9743a;
                float f23 = fB2 - c0110g0.f();
                int iRound = Math.round(f23);
                c0110g0.i(c0110g0.f() + iRound);
                c5.f9747e = f23 - iRound;
                if (i5 == 0) {
                    fFloatValue = f23;
                }
                return Float.valueOf(fFloatValue);
            case 24:
                ((p061q.n) this.f46f).f10100a.setValue(new p061q.l(((p005b0.c) obj).f7060a));
                return p064q2.y.f10150a;
            case 25:
                p054o0.s sVar = (p054o0.s) obj;
                ((D2.e) this.f46f).invoke(sVar, Float.valueOf(p005b0.c.d(p054o0.q.i(sVar, false))));
                sVar.a();
                return p064q2.y.f10150a;
            case 26:
                ((C0727n0) this.f46f).f10453H.f10421v = (p069s0.r) obj;
                return p064q2.y.f10150a;
            case 27:
                long j9 = ((p005b0.c) obj).f7060a;
                C0744w0 c0744w0 = (C0744w0) this.f46f;
                return new p005b0.c(C0744w0.a(c0744w0, c0744w0.f10516h, j9, c0744w0.f10515g));
            case 28:
                return obj == ((AbstractC0750a) this.f46f) ? "(this Collection)" : String.valueOf(obj);
            default:
                Map.Entry entry = (Map.Entry) obj;
                E2.l.e("it", entry);
                p067r2.e eVar2 = (p067r2.e) this.f46f;
                eVar2.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == eVar2 ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value2 = entry.getValue();
                sb.append(value2 != eVar2 ? String.valueOf(value2) : "(this Map)");
                return sb.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(G.u uVar) {
        super(1);
        this.f45e = 19;
        n0 n0Var = o0.f9387a;
        this.f46f = uVar;
    }
}
