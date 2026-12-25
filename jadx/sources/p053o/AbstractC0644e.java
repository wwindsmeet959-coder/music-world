package p053o;

import C.G;
import D2.c;
import E2.l;
import E2.w;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.Y;
import V.b;
import V.r;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.util.concurrent.CancellationException;
import p064q2.y;
import p079u2.d;
import p081v0.C0891p0;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: o.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0644e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0653n f9319a = new C0653n(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0654o f9320b = new C0654o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0655p f9321c = new C0655p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0656q f9322d = new C0656q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0653n f9323e = new C0653n(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0654o f9324f = new C0654o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0655p f9325g = new C0655p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0656q f9326h = new C0656q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C0643d a(float f4) {
        return new C0643d(Float.valueOf(f4), o0.f9387a, Float.valueOf(0.01f), 8);
    }

    public static C0652m b(float f4, int i4) {
        if ((i4 & 2) != 0) {
            f4 = 0.0f;
        }
        return new C0652m(o0.f9387a, Float.valueOf(0.0f), new C0653n(f4), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x002a */
    /* JADX WARN: Code duplicated, block: B:65:0x018c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [E2.w] */
    /* JADX WARN: Type inference failed for: r19v1, types: [o.m] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [E2.w] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [E2.w] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [o.m] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [o.m] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final Object c(C0652m c0652m, InterfaceC0648i interfaceC0648i, long j4, c cVar, d dVar) {
        V v4;
        ?? r4;
        ?? r9;
        ?? r5;
        C0650k c0650k;
        C0650k c0650k2;
        c cVar2;
        Object objC;
        w wVar;
        Object objC2;
        C0652m c0652m2 = c0652m;
        InterfaceC0648i interfaceC0648i2 = interfaceC0648i;
        if (dVar instanceof V) {
            v4 = (V) dVar;
            int i4 = v4.f9229i;
            r4 = -2147483648;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v4.f9229i = i4 - Integer.MIN_VALUE;
            } else {
                v4 = new V(dVar);
            }
        } else {
            v4 = new V(dVar);
        }
        V v5 = v4;
        Object obj = v5.f9228h;
        a aVar = a.f12117d;
        ?? r6 = v5.f9229i;
        C0891p0 c0891p0 = C0891p0.f11989d;
        try {
            if (r6 == 0) {
                p064q2.a.e(obj);
                Object objB = interfaceC0648i2.b(0L);
                r rVarF = interfaceC0648i2.f(0L);
                w wVar2 = new w();
                if (j4 == Long.MIN_VALUE) {
                    try {
                        W w3 = new W(wVar2, objB, interfaceC0648i, rVarF, c0652m, i(v5.getContext()), cVar);
                        v5.f9224d = c0652m2;
                        v5.f9225e = interfaceC0648i2;
                        cVar2 = cVar;
                        v5.f9226f = cVar2;
                        v5.f9227g = wVar2;
                        v5.f9229i = 1;
                        if (!interfaceC0648i.a()) {
                            objC = C0103d.I(v5.getContext()).c(new Y(2, w3), v5);
                        } else {
                            if (v5.getContext().f(c0891p0) != null) {
                                throw new ClassCastException();
                            }
                            objC = C0103d.I(v5.getContext()).c(w3, v5);
                        }
                        if (objC == aVar) {
                            return aVar;
                        }
                        r4 = c0652m2;
                        r6 = wVar2;
                    } catch (CancellationException e4) {
                        e = e4;
                        r5 = wVar2;
                        r9 = c0652m2;
                    }
                } else {
                    cVar2 = cVar;
                    try {
                        wVar = wVar2;
                        try {
                            C0650k c0650k3 = new C0650k(objB, interfaceC0648i.d(), rVarF, j4, interfaceC0648i.e(), j4, new G(2, c0652m2));
                            h(c0650k3, j4, i(v5.getContext()), interfaceC0648i, c0652m, cVar);
                            wVar.f881d = c0650k3;
                            r4 = c0652m2;
                            r6 = wVar;
                        } catch (CancellationException e5) {
                            e = e5;
                            r5 = wVar;
                            r9 = c0652m2;
                            c0650k = (C0650k) r5.f881d;
                            if (c0650k != null) {
                                c0650k.f9369i.setValue(Boolean.FALSE);
                            }
                            c0650k2 = (C0650k) r5.f881d;
                            if (c0650k2 != null) {
                                r9.f9378i = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e6) {
                        e = e6;
                        wVar = wVar2;
                    }
                }
            } else if (r6 == 1) {
                w wVar3 = v5.f9227g;
                c cVar3 = v5.f9226f;
                InterfaceC0648i interfaceC0648i3 = v5.f9225e;
                C0652m c0652m3 = v5.f9224d;
                p064q2.a.e(obj);
                cVar2 = cVar3;
                interfaceC0648i2 = interfaceC0648i3;
                r6 = wVar3;
                r4 = c0652m3;
            } else {
                if (r6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w wVar4 = v5.f9227g;
                c cVar4 = v5.f9226f;
                InterfaceC0648i interfaceC0648i4 = v5.f9225e;
                C0652m c0652m4 = v5.f9224d;
                p064q2.a.e(obj);
                cVar2 = cVar4;
                interfaceC0648i2 = interfaceC0648i4;
                r6 = wVar4;
                r4 = c0652m4;
            }
            do {
                Object obj2 = r6.f881d;
                l.b(obj2);
                if (!((Boolean) ((C0650k) obj2).f9369i.getValue()).booleanValue()) {
                    return y.f10150a;
                }
                X x3 = new X(r6, i(v5.getContext()), interfaceC0648i2, r4, cVar2);
                v5.f9224d = r4;
                v5.f9225e = interfaceC0648i2;
                v5.f9226f = cVar2;
                v5.f9227g = r6;
                v5.f9229i = 2;
                if (!interfaceC0648i2.a()) {
                    objC2 = C0103d.I(v5.getContext()).c(new Y(2, x3), v5);
                } else {
                    if (v5.getContext().f(c0891p0) != null) {
                        throw new ClassCastException();
                    }
                    objC2 = C0103d.I(v5.getContext()).c(x3, v5);
                }
                c0650k = (C0650k) r5.f881d;
                if (c0650k != null) {
                    c0650k.f9369i.setValue(Boolean.FALSE);
                }
                c0650k2 = (C0650k) r5.f881d;
                if (c0650k2 != null && c0650k2.f9367g == r9.f9376g) {
                    r9.f9378i = false;
                }
                throw e;
            } while (objC2 != aVar);
            return aVar;
        } catch (CancellationException e7) {
            e = e7;
            r9 = r4;
            r5 = r6;
        }
    }

    public static final E d(H h4, float f4, float f5, D d4, String str, C0127p c0127p, int i4) {
        Float fValueOf = Float.valueOf(f4);
        Float fValueOf2 = Float.valueOf(f5);
        n0 n0Var = o0.f9387a;
        int i5 = (i4 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED) | 32768 | ((i4 << 3) & 458752);
        Object objL = c0127p.L();
        Object obj = C0119l.f2024a;
        if (objL == obj) {
            objL = new E(h4, fValueOf, fValueOf2, d4);
            c0127p.f0(objL);
        }
        E e4 = (E) objL;
        boolean z3 = true;
        boolean z4 = (((i5 & 112) ^ 48) > 32 && c0127p.i(fValueOf)) || (i5 & 48) == 32;
        if ((((i5 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) <= 256 || !c0127p.i(fValueOf2)) && (i5 & RendererCapabilities.DECODER_SUPPORT_MASK) != 256) {
            z3 = false;
        }
        boolean zI = z4 | z3 | c0127p.i(d4);
        Object objL2 = c0127p.L();
        if (zI || objL2 == obj) {
            objL2 = new I(fValueOf, e4, fValueOf2, d4);
            c0127p.f0(objL2);
        }
        C0103d.j((D2.a) objL2, c0127p);
        boolean zI2 = c0127p.i(h4);
        Object objL3 = c0127p.L();
        if (zI2 || objL3 == obj) {
            objL3 = new A.w(h4, e4, 17);
            c0127p.f0(objL3);
        }
        C0103d.c(e4, (c) objL3, c0127p);
        return e4;
    }

    public static Object e(C0652m c0652m, Float f4, S s3, boolean z3, c cVar, i iVar, int i4) {
        if ((i4 & 2) != 0) {
            s3 = l(0.0f, 0.0f, null, 7);
        }
        S s4 = s3;
        if ((i4 & 8) != 0) {
            cVar = Y.f9242f;
        }
        Object objC = c(c0652m, new Z(s4, c0652m.f9373d, c0652m.f9374e.getValue(), f4, c0652m.f9375f), z3 ? c0652m.f9376g : Long.MIN_VALUE, cVar, iVar);
        return objC == a.f12117d ? objC : y.f10150a;
    }

    public static final r f(r rVar) {
        r rVarC = rVar.c();
        int iB = rVarC.b();
        for (int i4 = 0; i4 < iB; i4++) {
            rVarC.e(rVar.a(i4), i4);
        }
        return rVarC;
    }

    public static C0652m g(C0652m c0652m, float f4) {
        float f5 = ((C0653n) c0652m.f9375f).f9382a;
        return new C0652m(c0652m.f9373d, Float.valueOf(f4), new C0653n(f5), c0652m.f9376g, c0652m.f9377h, c0652m.f9378i);
    }

    public static final void h(C0650k c0650k, long j4, float f4, InterfaceC0648i interfaceC0648i, C0652m c0652m, c cVar) {
        long jC = f4 == 0.0f ? interfaceC0648i.c() : (long) ((j4 - c0650k.f9363c) / f4);
        c0650k.f9367g = j4;
        c0650k.f9365e.setValue(interfaceC0648i.b(jC));
        c0650k.f9366f = interfaceC0648i.f(jC);
        if (interfaceC0648i.g(jC)) {
            c0650k.f9368h = c0650k.f9367g;
            c0650k.f9369i.setValue(Boolean.FALSE);
        }
        n(c0650k, c0652m);
        cVar.invoke(c0650k);
    }

    public static final float i(p079u2.i iVar) {
        r rVar = (r) iVar.f(b.f3676s);
        float fI = rVar != null ? rVar.I() : 1.0f;
        if (fI >= 0.0f) {
            return fI;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static D j(m0 m0Var, int i4) {
        return new D(m0Var, i4, 0);
    }

    public static final H k(String str, C0127p c0127p) {
        Object objL = c0127p.L();
        if (objL == C0119l.f2024a) {
            objL = new H();
            c0127p.f0(objL);
        }
        H h4 = (H) objL;
        h4.a(c0127p, 0);
        return h4;
    }

    public static S l(float f4, float f5, Object obj, int i4) {
        if ((i4 & 1) != 0) {
            f4 = 1.0f;
        }
        if ((i4 & 2) != 0) {
            f5 = 1500.0f;
        }
        if ((i4 & 4) != 0) {
            obj = null;
        }
        return new S(f4, f5, obj);
    }

    public static m0 m(int i4, int i5, InterfaceC0662x interfaceC0662x, int i6) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            interfaceC0662x = AbstractC0663y.f9427a;
        }
        return new m0(i4, i5, interfaceC0662x);
    }

    public static final void n(C0650k c0650k, C0652m c0652m) {
        c0652m.f9374e.setValue(c0650k.f9365e.getValue());
        r rVar = c0652m.f9375f;
        r rVar2 = c0650k.f9366f;
        int iB = rVar.b();
        for (int i4 = 0; i4 < iB; i4++) {
            rVar.e(rVar2.a(i4), i4);
        }
        c0652m.f9377h = c0650k.f9368h;
        c0652m.f9376g = c0650k.f9367g;
        c0652m.f9378i = ((Boolean) c0650k.f9369i.getValue()).booleanValue();
    }
}
