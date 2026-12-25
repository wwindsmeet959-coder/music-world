package p054o0;

import D2.e;
import P0.b;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.C0164h;
import p005b0.f;
import p013d1.S;
import p065r.C0748y0;
import p077u0.AbstractC0807f;
import p079u2.d;
import p079u2.i;
import p079u2.j;
import p081v0.N0;
import w2.a;

/* JADX INFO: loaded from: classes.dex */
public final class A implements b, d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0164h f9430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f9431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0164h f9432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f9433g = j.f9474e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C f9434h;

    public A(C c4, C0164h c0164h) {
        this.f9434h = c4;
        this.f9430d = c0164h;
        this.f9431e = c4;
    }

    @Override // P0.b
    public final long A(float f4) {
        return this.f9431e.A(f4);
    }

    @Override // P0.b
    public final long D(long j4) {
        return this.f9431e.D(j4);
    }

    @Override // P0.b
    public final float E(float f4) {
        return this.f9431e.a() * f4;
    }

    @Override // P0.b
    public final float L(long j4) {
        return this.f9431e.L(j4);
    }

    @Override // P0.b
    public final int S(float f4) {
        return this.f9431e.S(f4);
    }

    @Override // P0.b
    public final long Z(long j4) {
        return this.f9431e.Z(j4);
    }

    @Override // P0.b
    public final float a() {
        return this.f9431e.a();
    }

    public final Object c(j jVar, a aVar) {
        C0164h c0164h = new C0164h(1, S.m(aVar));
        c0164h.r();
        this.f9433g = jVar;
        this.f9432f = c0164h;
        return c0164h.q();
    }

    @Override // P0.b
    public final float c0(long j4) {
        return this.f9431e.c0(j4);
    }

    @Override // p079u2.d
    public final i getContext() {
        return j.f11434d;
    }

    public final long i() {
        C c4 = this.f9434h;
        c4.getClass();
        long jZ = c4.Z(AbstractC0807f.v(c4).f11145v.g());
        long j4 = c4.f9446z;
        return p3.d.m(Math.max(0.0f, f.e(jZ) - ((int) (j4 >> 32))) / 2.0f, Math.max(0.0f, f.b(jZ) - ((int) (j4 & 4294967295L))) / 2.0f);
    }

    public final N0 j() {
        C c4 = this.f9434h;
        c4.getClass();
        return AbstractC0807f.v(c4).f11145v;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x001f */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [Q2.X] */
    /* JADX WARN: Type inference failed for: r7v4, types: [Q2.X] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [D2.e] */
    public final Object k(long j4, e eVar, a aVar) {
        x xVar;
        C0164h c0164h;
        if (aVar instanceof x) {
            xVar = (x) aVar;
            int i4 = xVar.f9520g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xVar.f9520g = i4 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, aVar);
            }
        } else {
            xVar = new x(this, aVar);
        }
        Object objInvoke = xVar.f9518e;
        p083v2.a aVar2 = p083v2.a.f12117d;
        int i5 = xVar.f9520g;
        try {
            if (i5 == 0) {
                p064q2.a.e(objInvoke);
                if (j4 <= 0 && (c0164h = this.f9432f) != null) {
                    c0164h.resumeWith(p064q2.a.b(new k(j4)));
                }
                B bQ = AbstractC0180y.q(this.f9434h.w0(), null, null, new y(j4, this, null), 3);
                xVar.f9517d = bQ;
                xVar.f9520g = 1;
                objInvoke = eVar.invoke(this, xVar);
                j4 = bQ;
                if (objInvoke == aVar2) {
                    return aVar2;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                B b4 = xVar.f9517d;
                p064q2.a.e(objInvoke);
                j4 = b4;
            }
            j4.b(C0666b.f9448d);
            return objInvoke;
        } catch (Throwable th) {
            j4.b(C0666b.f9448d);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(long j4, C0748y0 c0748y0, a aVar) {
        z zVar;
        if (aVar instanceof z) {
            zVar = (z) aVar;
            int i4 = zVar.f9526f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zVar.f9526f = i4 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, aVar);
            }
        } else {
            zVar = new z(this, aVar);
        }
        Object objK = zVar.f9524d;
        Object obj = p083v2.a.f12117d;
        int i5 = zVar.f9526f;
        try {
            if (i5 == 0) {
                p064q2.a.e(objK);
                zVar.f9526f = 1;
                objK = k(j4, c0748y0, zVar);
                if (objK == obj) {
                    return obj;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(objK);
            }
            return objK;
        } catch (k unused) {
            return null;
        }
    }

    @Override // P0.b
    public final long l0(float f4) {
        return this.f9431e.l0(f4);
    }

    @Override // P0.b
    public final float p() {
        return this.f9431e.p();
    }

    @Override // P0.b
    public final float r0(int i4) {
        return this.f9431e.r0(i4);
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        C c4 = this.f9434h;
        synchronized (c4.f9443w) {
            c4.f9443w.n(this);
        }
        this.f9430d.resumeWith(obj);
    }

    @Override // P0.b
    public final float s0(float f4) {
        return f4 / this.f9431e.a();
    }
}
