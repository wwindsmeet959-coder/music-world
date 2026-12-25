package p065r;

import A.J;
import E2.v;
import I0.C0091h;
import P0.o;
import androidx.compose.foundation.gestures.a;
import p005b0.c;
import p050n0.e;
import p057p.j0;
import p057p.q0;
import p064q2.y;
import p077u0.AbstractC0807f;

/* JADX INFO: renamed from: r.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0744w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0729o0 f10509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q0 f10510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0724m f10511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T f10512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0091h f10514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10515g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X f10516h = a.f5739a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0738t0 f10517i = new C0738t0(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J f10518j = new J(27, this);

    public C0744w0(InterfaceC0729o0 interfaceC0729o0, q0 q0Var, C0724m c0724m, T t4, boolean z3, C0091h c0091h) {
        this.f10509a = interfaceC0729o0;
        this.f10510b = q0Var;
        this.f10511c = c0724m;
        this.f10512d = t4;
        this.f10513e = z3;
        this.f10514f = c0091h;
    }

    public static final long a(C0744w0 c0744w0, X x3, long j4, int i4) {
        e eVar = (e) c0744w0.f10514f.f1744e;
        e eVar2 = null;
        e eVar3 = (eVar == null || !eVar.f3701p) ? null : (e) AbstractC0807f.k(eVar);
        long jK0 = 0;
        long jM0 = eVar3 != null ? eVar3.M0(i4, j4) : 0L;
        long jG = c.g(j4, jM0);
        long jD = c0744w0.d(c0744w0.g(x3.a(c0744w0.f(c0744w0.d(c.a(c0744w0.f10512d == T.f10319e ? 1 : 2, jG, 0.0f))))));
        long jG2 = c.g(jG, jD);
        e eVar4 = (e) c0744w0.f10514f.f1744e;
        if (eVar4 != null && eVar4.f3701p) {
            eVar2 = (e) AbstractC0807f.k(eVar4);
        }
        e eVar5 = eVar2;
        if (eVar5 != null) {
            jK0 = eVar5.K0(jD, jG2, i4);
        }
        return c.h(c.h(jM0, jD), jK0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j4, w2.c cVar) {
        C0733q0 c0733q0;
        v vVar;
        if (cVar instanceof C0733q0) {
            c0733q0 = (C0733q0) cVar;
            int i4 = c0733q0.f10481g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0733q0.f10481g = i4 - Integer.MIN_VALUE;
            } else {
                c0733q0 = new C0733q0(this, cVar);
            }
        } else {
            c0733q0 = new C0733q0(this, cVar);
        }
        Object obj = c0733q0.f10479e;
        Object obj2 = p083v2.a.f12117d;
        int i5 = c0733q0.f10481g;
        if (i5 == 0) {
            p064q2.a.e(obj);
            v vVar2 = new v();
            vVar2.f880d = j4;
            j0 j0Var = j0.f9892d;
            D2.e c0736s0 = new C0736s0(this, vVar2, j4, null);
            c0733q0.f10478d = vVar2;
            c0733q0.f10481g = 1;
            if (e(j0Var, c0736s0, c0733q0) == obj2) {
                return obj2;
            }
            vVar = vVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar = c0733q0.f10478d;
            p064q2.a.e(obj);
        }
        return new o(vVar.f880d);
    }

    public final float c(float f4) {
        return this.f10513e ? f4 * (-1) : f4;
    }

    public final long d(long j4) {
        return this.f10513e ? c.i(-1.0f, j4) : j4;
    }

    public final Object e(j0 j0Var, D2.e eVar, w2.c cVar) {
        Object objB = this.f10509a.b(j0Var, new C0742v0(this, eVar, null), cVar);
        return objB == p083v2.a.f12117d ? objB : y.f10150a;
    }

    public final float f(long j4) {
        return this.f10512d == T.f10319e ? c.d(j4) : c.e(j4);
    }

    public final long g(float f4) {
        if (f4 == 0.0f) {
            return 0L;
        }
        return this.f10512d == T.f10319e ? p000a.a.P(f4, 0.0f) : p000a.a.P(0.0f, f4);
    }
}
