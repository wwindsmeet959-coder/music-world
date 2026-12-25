package p076u;

import A.A;
import D0.C0042a;
import D2.e;
import F.F;
import I0.C0091h;
import J.C0103d;
import J.C0110g0;
import J.C0116j0;
import J.InterfaceC0102c0;
import J.W;
import Q2.AbstractC0180y;
import S.o;
import T.s;
import T.u;
import androidx.compose.foundation.lazy.layout.a;
import p053o.AbstractC0644e;
import p053o.C0652m;
import p053o.C0653n;
import p053o.o0;
import p054o0.h;
import p057p.j0;
import p064q2.y;
import p065r.C0732q;
import p065r.InterfaceC0729o0;
import p067r2.l;
import p068s.i;
import p077u0.D;
import p080v.B;
import p080v.C0843d;
import p080v.C0846g;
import p080v.E;
import p080v.P;
import p080v.S;
import p080v.z;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class w implements InterfaceC0729o0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final A f11087x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f11088a = new a(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f11090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f11091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f11092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0116j0 f11093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f11094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0732q f11096i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f11097j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public D f11098k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f11099l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0843d f11100m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f11101n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h f11102o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final E f11103p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f11104q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final B f11105r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC0102c0 f11106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0116j0 f11107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0116j0 f11108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final InterfaceC0102c0 f11109v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0652m f11110w;

    static {
        q qVar = q.f11072e;
        n nVar = n.f11035h;
        C0042a c0042a = new C0042a(qVar);
        E2.A.d(1, nVar);
        A a3 = o.f3082a;
        f11087x = new A(c0042a, nVar, 7);
    }

    public w(int i4, int i5) {
        F f4 = new F();
        f4.f897b = C0103d.M(i4);
        f4.f898c = C0103d.M(i5);
        f4.f900e = new z(i4);
        this.f11091d = f4;
        this.f11092e = new e(this);
        o oVar = z.f11114b;
        W w3 = W.f1972f;
        this.f11093f = C0103d.N(oVar, w3);
        this.f11094g = new i();
        this.f11096i = new C0732q(new p069s0.A(1, this));
        this.f11097j = true;
        this.f11099l = new r(this);
        this.f11100m = new C0843d();
        this.f11101n = new a();
        this.f11102o = new h(2);
        this.f11103p = new E(new s(this, i4, 2));
        this.f11104q = new e(this);
        this.f11105r = new B();
        y yVar = y.f10150a;
        this.f11106s = C0103d.N(yVar, w3);
        Boolean bool = Boolean.FALSE;
        W w4 = W.f1975i;
        this.f11107t = C0103d.N(bool, w4);
        this.f11108u = C0103d.N(bool, w4);
        this.f11109v = C0103d.N(yVar, w3);
        this.f11110w = new C0652m(o0.f9387a, Float.valueOf(0.0f), new C0653n(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean a() {
        return ((Boolean) this.f11108u.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p065r.InterfaceC0729o0
    public final Object b(j0 j0Var, e eVar, c cVar) {
        s sVar;
        w wVar;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i4 = sVar.f11079i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sVar.f11079i = i4 - Integer.MIN_VALUE;
            } else {
                sVar = new s(this, cVar);
            }
        } else {
            sVar = new s(this, cVar);
        }
        Object obj = sVar.f11077g;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = sVar.f11079i;
        if (i5 != 0) {
            if (i5 == 1) {
                eVar = sVar.f11076f;
                j0Var = sVar.f11075e;
                wVar = sVar.f11074d;
                p064q2.a.e(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            return y.f10150a;
        }
        p064q2.a.e(obj);
        sVar.f11074d = this;
        sVar.f11075e = j0Var;
        sVar.f11076f = eVar;
        sVar.f11079i = 1;
        if (this.f11100m.f(sVar) == aVar) {
            return aVar;
        }
        wVar = this;
        C0732q c0732q = wVar.f11096i;
        sVar.f11074d = null;
        sVar.f11075e = null;
        sVar.f11076f = null;
        sVar.f11079i = 2;
        if (c0732q.b(j0Var, eVar, sVar) == aVar) {
            return aVar;
        }
        return y.f10150a;
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean c() {
        return this.f11096i.c();
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean d() {
        return ((Boolean) this.f11107t.getValue()).booleanValue();
    }

    @Override // p065r.InterfaceC0729o0
    public final float e(float f4) {
        return this.f11096i.e(f4);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void f(o oVar, boolean z3, boolean z4) {
        if (!z3 && this.f11089b) {
            this.f11090c = oVar;
            return;
        }
        if (z3) {
            this.f11089b = true;
        }
        p pVar = oVar.f11037a;
        this.f11108u.setValue(Boolean.valueOf(((pVar != null ? pVar.f11054a : 0) == 0 && oVar.f11038b == 0) ? false : true));
        this.f11107t.setValue(Boolean.valueOf(oVar.f11039c));
        this.f11095h -= oVar.f11040d;
        this.f11093f.setValue(oVar);
        F f4 = this.f11091d;
        if (z4) {
            int i4 = oVar.f11038b;
            if (i4 < 0.0f) {
                f4.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i4 + ')').toString());
            }
            ((C0110g0) f4.f898c).i(i4);
        } else {
            f4.getClass();
            f4.f899d = pVar != null ? pVar.f11063j : null;
            if (f4.f896a || oVar.f11049m > 0) {
                f4.f896a = true;
                int i5 = oVar.f11038b;
                if (i5 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
                }
                f4.i(pVar != null ? pVar.f11054a : 0, i5);
            }
            if (this.f11097j) {
                a aVar = this.f11088a;
                if (aVar.f10957b != -1) {
                    ?? r4 = oVar.f11046j;
                    if (!r4.isEmpty()) {
                        if (aVar.f10957b != (aVar.f10959d ? ((p) l.N(r4)).f11054a + 1 : ((p) l.H(r4)).f11054a - 1)) {
                            aVar.f10957b = -1;
                            p080v.D d4 = aVar.f10958c;
                            if (d4 != null) {
                                d4.cancel();
                            }
                            aVar.f10958c = null;
                        }
                    }
                }
            }
        }
        if (z3) {
            float fE = oVar.f11044h.E(z.f11113a);
            float f5 = oVar.f11041e;
            if (f5 <= fE) {
                return;
            }
            T.i iVarC = u.c();
            D2.c cVarF = iVarC != null ? iVarC.f() : null;
            T.i iVarD = u.d(iVarC);
            try {
                float fFloatValue = ((Number) this.f11110w.f9374e.getValue()).floatValue();
                C0652m c0652m = this.f11110w;
                boolean z5 = c0652m.f9378i;
                V2.c cVar = oVar.f11043g;
                if (z5) {
                    this.f11110w = AbstractC0644e.g(c0652m, fFloatValue - f5);
                    AbstractC0180y.q(cVar, null, null, new u(this, null), 3);
                } else {
                    this.f11110w = new C0652m(o0.f9387a, Float.valueOf(-f5), null, 60);
                    AbstractC0180y.q(cVar, null, null, new v(this, null), 3);
                }
            } finally {
                u.f(iVarC, iVarD, cVarF);
            }
        }
    }

    public final o g() {
        return (o) this.f11093f.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    public final void h(float f4, o oVar) {
        p080v.D d4;
        p080v.D d5;
        p080v.D d6;
        p080v.D d7;
        if (this.f11097j) {
            a aVar = this.f11088a;
            if (oVar.f11046j.isEmpty()) {
                return;
            }
            boolean z3 = f4 < 0.0f;
            ?? r4 = oVar.f11046j;
            int i4 = z3 ? ((p) l.N(r4)).f11054a + 1 : ((p) l.H(r4)).f11054a - 1;
            if (i4 < 0 || i4 >= oVar.f11049m) {
                return;
            }
            if (i4 != aVar.f10957b) {
                if (aVar.f10959d != z3 && (d7 = aVar.f10958c) != null) {
                    d7.cancel();
                }
                aVar.f10959d = z3;
                aVar.f10957b = i4;
                w wVar = this.f11104q.f10975a;
                T.i iVarC = u.c();
                D2.c cVarF = iVarC != null ? iVarC.f() : null;
                T.i iVarD = u.d(iVarC);
                try {
                    long j4 = ((o) wVar.f11093f.getValue()).f11045i;
                    u.f(iVarC, iVarD, cVarF);
                    E e4 = wVar.f11103p;
                    C0091h c0091h = e4.f11542c;
                    if (c0091h != null) {
                        P p4 = new P(c0091h, i4, j4, e4.f11541b);
                        ((S) c0091h.f1746g).e(p4);
                        d6 = p4;
                    } else {
                        d6 = C0846g.f11604d;
                    }
                    aVar.f10958c = d6;
                } catch (Throwable th) {
                    u.f(iVarC, iVarD, cVarF);
                    throw th;
                }
            }
            if (!z3) {
                if (oVar.f11047k - ((p) l.H(r4)).f11066m >= f4 || (d4 = aVar.f10958c) == null) {
                    return;
                }
                d4.a();
                return;
            }
            p pVar = (p) l.N(r4);
            if (((pVar.f11066m + pVar.f11067n) + oVar.f11052p) - oVar.f11048l >= (-f4) || (d5 = aVar.f10958c) == null) {
                return;
            }
            d5.a();
        }
    }

    public final void i(int i4, int i5) {
        F f4 = this.f11091d;
        if (((C0110g0) f4.f897b).f() != i4 || ((C0110g0) f4.f898c).f() != i5) {
            this.f11101n.c();
        }
        f4.i(i4, i5);
        f4.f899d = null;
        D d4 = this.f11098k;
        if (d4 != null) {
            d4.k();
        }
    }
}
