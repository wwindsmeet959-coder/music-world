package p065r;

import A.J;
import B0.h;
import B0.s;
import D0.C0042a;
import E2.l;
import E2.m;
import I0.C0091h;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import android.view.KeyEvent;
import androidx.compose.foundation.gestures.a;
import f3.d;
import p001a0.k;
import p001a0.n;
import p001a0.t;
import p013d1.AbstractC0551d;
import p046m0.e;
import p053o.C0661w;
import p054o0.C;
import p054o0.j;
import p054o0.q;
import p054o0.w;
import p057p.P;
import p057p.q0;
import p064q2.y;
import p068s.b;
import p068s.i;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.InterfaceC0813l;
import p077u0.b0;
import p077u0.k0;
import p077u0.m0;
import w2.c;

/* JADX INFO: renamed from: r.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0727n0 extends AbstractC0815n implements b0, n, e, m0, k0, InterfaceC0813l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public q0 f10448A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0724m f10449B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0091h f10450C;
    public final Y D;
    public final C0724m E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final C0744w0 f10451F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final d f10452G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C0720k f10453H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C0700a f10454I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public C0042a f10455J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public C0725m0 f10456K;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public T f10457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0708e f10458t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10459u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f10460v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public S2.e f10461w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b f10462x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10463y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C f10464z;

    public C0727n0(q0 q0Var, InterfaceC0706d interfaceC0706d, C0724m c0724m, T t4, InterfaceC0729o0 interfaceC0729o0, i iVar, boolean z3, boolean z4) {
        C0708e c0708e = C0708e.f10380h;
        this.f10457s = t4;
        this.f10458t = c0708e;
        this.f10459u = z3;
        this.f10460v = iVar;
        this.f10448A = q0Var;
        this.f10449B = c0724m;
        C0091h c0091h = new C0091h(13);
        this.f10450C = c0091h;
        Y y3 = new Y();
        y3.f10357q = z3;
        I0(y3);
        this.D = y3;
        C0724m c0724m2 = new C0724m(new C0661w(new k3.d(a.f5741c)));
        this.E = c0724m2;
        q0 q0Var2 = this.f10448A;
        C0724m c0724m3 = this.f10449B;
        C0744w0 c0744w0 = new C0744w0(interfaceC0729o0, q0Var2, c0724m3 == null ? c0724m2 : c0724m3, t4, z4, c0091h);
        this.f10451F = c0744w0;
        d dVar = new d(c0744w0, z3);
        this.f10452G = dVar;
        C0720k c0720k = new C0720k(t4, c0744w0, z4, interfaceC0706d);
        I0(c0720k);
        this.f10453H = c0720k;
        I0(new p050n0.e(dVar, c0091h));
        I0(new t());
        p084w.i iVar2 = new p084w.i();
        iVar2.f12199q = c0720k;
        I0(iVar2);
        J j4 = new J(26, this);
        P p4 = new P();
        p4.f9794q = j4;
        I0(p4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object L0(C0727n0 c0727n0, c cVar) {
        J j4;
        c0727n0.getClass();
        if (cVar instanceof J) {
            j4 = (J) cVar;
            int i4 = j4.f10255g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                j4.f10255g = i4 - Integer.MIN_VALUE;
            } else {
                j4 = new J(c0727n0, cVar);
            }
        } else {
            j4 = new J(c0727n0, cVar);
        }
        Object obj = j4.f10253e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = j4.f10255g;
        if (i5 == 0) {
            p064q2.a.e(obj);
            b bVar = c0727n0.f10462x;
            if (bVar != null) {
                i iVar = c0727n0.f10460v;
                if (iVar != null) {
                    p068s.a aVar2 = new p068s.a(bVar);
                    j4.f10252d = c0727n0;
                    j4.f10255g = 1;
                    if (iVar.a(aVar2, j4) == aVar) {
                        return aVar;
                    }
                }
            }
            c0727n0.P0(0L);
            return y.f10150a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0727n0 = j4.f10252d;
        p064q2.a.e(obj);
        c0727n0.f10462x = null;
        c0727n0.P0(0L);
        return y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object M0(C0727n0 c0727n0, C0737t c0737t, c cVar) {
        K k4;
        i iVar;
        b bVar;
        C0727n0 c0727n1;
        b bVar2;
        c0727n0.getClass();
        if (cVar instanceof K) {
            k4 = (K) cVar;
            int i4 = k4.f10263i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k4.f10263i = i4 - Integer.MIN_VALUE;
            } else {
                k4 = new K(c0727n0, cVar);
            }
        } else {
            k4 = new K(c0727n0, cVar);
        }
        Object obj = k4.f10261g;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = k4.f10263i;
        if (i5 != 0) {
            if (i5 == 1) {
                c0737t = k4.f10259e;
                c0727n0 = k4.f10258d;
                p064q2.a.e(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = k4.f10260f;
                c0737t = k4.f10259e;
                c0727n1 = k4.f10258d;
                p064q2.a.e(obj);
            }
            bVar = bVar2;
            c0727n0 = c0727n1;
            c0727n0.f10462x = bVar;
            long j4 = c0737t.f10494a;
            return y.f10150a;
        }
        p064q2.a.e(obj);
        b bVar3 = c0727n0.f10462x;
        if (bVar3 != null && (iVar = c0727n0.f10460v) != null) {
            p068s.a aVar2 = new p068s.a(bVar3);
            k4.f10258d = c0727n0;
            k4.f10259e = c0737t;
            k4.f10263i = 1;
            if (iVar.a(aVar2, k4) == aVar) {
                return aVar;
            }
        }
        bVar = new b();
        i iVar2 = c0727n0.f10460v;
        if (iVar2 != null) {
            k4.f10258d = c0727n0;
            k4.f10259e = c0737t;
            k4.f10260f = bVar;
            k4.f10263i = 2;
            if (iVar2.a(bVar, k4) == aVar) {
                return aVar;
            }
            c0727n1 = c0727n0;
            bVar2 = bVar;
            bVar = bVar2;
            c0727n0 = c0727n1;
        }
        c0727n0.f10462x = bVar;
        long j5 = c0737t.f10494a;
        return y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object N0(C0727n0 c0727n0, C0739u c0739u, c cVar) {
        L l4;
        c0727n0.getClass();
        if (cVar instanceof L) {
            l4 = (L) cVar;
            int i4 = l4.f10269h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l4.f10269h = i4 - Integer.MIN_VALUE;
            } else {
                l4 = new L(c0727n0, cVar);
            }
        } else {
            l4 = new L(c0727n0, cVar);
        }
        Object obj = l4.f10267f;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = l4.f10269h;
        if (i5 == 0) {
            p064q2.a.e(obj);
            b bVar = c0727n0.f10462x;
            if (bVar != null) {
                i iVar = c0727n0.f10460v;
                if (iVar != null) {
                    p068s.c cVar2 = new p068s.c(bVar);
                    l4.f10265d = c0727n0;
                    l4.f10266e = c0739u;
                    l4.f10269h = 1;
                    if (iVar.a(cVar2, l4) == aVar) {
                        return aVar;
                    }
                }
            }
            c0727n0.P0(c0739u.f10496a);
            return y.f10150a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0739u = l4.f10266e;
        c0727n0 = l4.f10265d;
        p064q2.a.e(obj);
        c0727n0.f10462x = null;
        c0727n0.P0(c0739u.f10496a);
        return y.f10150a;
    }

    @Override // V.p
    public final void A0() {
        AbstractC0807f.s(this, new H(this, 2));
        this.f10454I = C0700a.f10364a;
    }

    @Override // p077u0.m0
    public final void B(B0.i iVar) {
        if (this.f10459u && (this.f10455J == null || this.f10456K == null)) {
            this.f10455J = new C0042a(7, this);
            this.f10456K = new C0725m0(this, null);
        }
        C0042a c0042a = this.f10455J;
        if (c0042a != null) {
            L2.e[] eVarArr = s.f344a;
            iVar.g(h.f261d, new B0.a(null, c0042a));
        }
        C0725m0 c0725m0 = this.f10456K;
        if (c0725m0 != null) {
            L2.e[] eVarArr2 = s.f344a;
            iVar.g(h.f262e, c0725m0);
        }
    }

    @Override // V.p
    public final void B0() {
        this.f10463y = false;
        O0();
    }

    @Override // p077u0.b0
    public final void M() {
        AbstractC0807f.s(this, new H(this, 2));
    }

    public final void O0() {
        b bVar = this.f10462x;
        if (bVar != null) {
            i iVar = this.f10460v;
            if (iVar != null) {
                iVar.b(new p068s.a(bVar));
            }
            this.f10462x = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [D2.a, E2.m] */
    public final void P0(long j4) {
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) ((m) this.f10450C.f1745f).a();
        if (interfaceC0178w == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        AbstractC0180y.q(interfaceC0178w, null, null, new C0713g0(this, j4, null), 3);
    }

    @Override // p046m0.e
    public final boolean U(KeyEvent keyEvent) {
        long jP;
        if (!this.f10459u) {
            return false;
        }
        if ((!p046m0.b.a(p046m0.d.P(keyEvent), p046m0.b.f8939l) && !p046m0.b.a(AbstractC0551d.a(keyEvent.getKeyCode()), p046m0.b.f8938k)) || !p018f.b.f(p046m0.d.X(keyEvent), 2) || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean z3 = this.f10451F.f10512d == T.f10318d;
        C0720k c0720k = this.f10453H;
        if (z3) {
            int i4 = (int) (c0720k.f10424y & 4294967295L);
            jP = p000a.a.P(0.0f, p046m0.b.a(AbstractC0551d.a(keyEvent.getKeyCode()), p046m0.b.f8938k) ? i4 : -i4);
        } else {
            int i5 = (int) (c0720k.f10424y >> 32);
            jP = p000a.a.P(p046m0.b.a(AbstractC0551d.a(keyEvent.getKeyCode()), p046m0.b.f8938k) ? i5 : -i5, 0.0f);
        }
        AbstractC0180y.q(w0(), null, null, new C0717i0(this, jP, null), 3);
        return true;
    }

    @Override // p077u0.k0
    public final void f0() {
        C c4 = this.f10464z;
        if (c4 != null) {
            c4.f0();
        }
    }

    @Override // p046m0.e
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.List] */
    @Override // p077u0.k0
    public final void t0(p054o0.i iVar, j jVar, long j4) {
        long j5;
        ?? r0 = iVar.f9470a;
        int size = r0.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((Boolean) this.f10458t.invoke((p054o0.s) r0.get(i4))).booleanValue()) {
                if (this.f10459u && this.f10464z == null) {
                    I i5 = new I(this, null);
                    p054o0.i iVar2 = w.f9516a;
                    C c4 = new C(null, null, null, i5);
                    I0(c4);
                    this.f10464z = c4;
                }
                C c5 = this.f10464z;
                if (c5 == null) {
                    break;
                }
                c5.t0(iVar, jVar, j4);
                break;
            }
        }
        if (jVar == j.f9474e && q.d(iVar.f9472c, 6)) {
            ?? r10 = iVar.f9470a;
            int size2 = r10.size();
            for (int i6 = 0; i6 < size2; i6++) {
                if (((p054o0.s) r10.get(i6)).b()) {
                    return;
                }
            }
            l.b(this.f10454I);
            P0.b bVar = AbstractC0807f.v(this).f11143t;
            p005b0.c cVar = new p005b0.c(0L);
            int size3 = r10.size();
            int i7 = 0;
            while (true) {
                j5 = cVar.f7060a;
                if (i7 >= size3) {
                    break;
                }
                cVar = new p005b0.c(p005b0.c.h(j5, ((p054o0.s) r10.get(i7)).f9497j));
                i7++;
            }
            AbstractC0180y.q(w0(), null, null, new C0721k0(this, p005b0.c.i(-bVar.E(64), j5), null), 3);
            int size4 = r10.size();
            for (int i8 = 0; i8 < size4; i8++) {
                ((p054o0.s) r10.get(i8)).a();
            }
        }
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }

    @Override // p001a0.n
    public final void z(k kVar) {
        kVar.b(false);
    }
}
