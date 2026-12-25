package p065r;

import P0.b;
import Y2.c;
import p064q2.y;
import p083v2.a;

/* JADX INFO: loaded from: classes.dex */
public final class W implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f10341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f10344g = new c(false);

    public W(b bVar) {
        this.f10341d = bVar;
    }

    @Override // P0.b
    public final long A(float f4) {
        return this.f10341d.A(f4);
    }

    @Override // P0.b
    public final long D(long j4) {
        return this.f10341d.D(j4);
    }

    @Override // P0.b
    public final float E(float f4) {
        return this.f10341d.E(f4);
    }

    @Override // P0.b
    public final float L(long j4) {
        return this.f10341d.L(j4);
    }

    @Override // P0.b
    public final int S(float f4) {
        return this.f10341d.S(f4);
    }

    @Override // P0.b
    public final long Z(long j4) {
        return this.f10341d.Z(j4);
    }

    @Override // P0.b
    public final float a() {
        return this.f10341d.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(w2.c cVar) {
        U u4;
        W w3;
        if (cVar instanceof U) {
            u4 = (U) cVar;
            int i4 = u4.f10331g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                u4.f10331g = i4 - Integer.MIN_VALUE;
            } else {
                u4 = new U(this, cVar);
            }
        } else {
            u4 = new U(this, cVar);
        }
        Object obj = u4.f10329e;
        a aVar = a.f12117d;
        int i5 = u4.f10331g;
        if (i5 == 0) {
            p064q2.a.e(obj);
            u4.f10328d = this;
            u4.f10331g = 1;
            if (this.f10344g.c(null, u4) == aVar) {
                return aVar;
            }
            w3 = this;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w3 = u4.f10328d;
            p064q2.a.e(obj);
        }
        w3.f10342e = false;
        w3.f10343f = false;
        return y.f10150a;
    }

    @Override // P0.b
    public final float c0(long j4) {
        return this.f10341d.c0(j4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(w2.c cVar) {
        V v4;
        W w3;
        if (cVar instanceof V) {
            v4 = (V) cVar;
            int i4 = v4.f10339g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v4.f10339g = i4 - Integer.MIN_VALUE;
            } else {
                v4 = new V(this, cVar);
            }
        } else {
            v4 = new V(this, cVar);
        }
        Object obj = v4.f10337e;
        a aVar = a.f12117d;
        int i5 = v4.f10339g;
        if (i5 == 0) {
            p064q2.a.e(obj);
            if (this.f10342e || this.f10343f) {
                w3 = this;
            } else {
                v4.f10336d = this;
                v4.f10339g = 1;
                if (this.f10344g.c(null, v4) == aVar) {
                    return aVar;
                }
                w3 = this;
            }
            return Boolean.valueOf(w3.f10342e);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        w3 = v4.f10336d;
        p064q2.a.e(obj);
        w3.f10344g.e(null);
        return Boolean.valueOf(w3.f10342e);
    }

    @Override // P0.b
    public final long l0(float f4) {
        return this.f10341d.l0(f4);
    }

    @Override // P0.b
    public final float p() {
        return this.f10341d.p();
    }

    @Override // P0.b
    public final float r0(int i4) {
        return this.f10341d.r0(i4);
    }

    @Override // P0.b
    public final float s0(float f4) {
        return this.f10341d.s0(f4);
    }
}
