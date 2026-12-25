package f3;

import I0.E;
import d3.Q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Encoder, c3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3.c f7943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f7944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r[] f7945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E f7946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e3.h f7947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7950i;

    public r(d dVar, e3.c cVar, w wVar, r[] rVarArr) {
        E2.l.e("composer", dVar);
        E2.l.e("json", cVar);
        this.f7942a = dVar;
        this.f7943b = cVar;
        this.f7944c = wVar;
        this.f7945d = rVarArr;
        this.f7946e = cVar.f7711b;
        this.f7947f = cVar.f7710a;
        int iOrdinal = wVar.ordinal();
        if (rVarArr != null) {
            r rVar = rVarArr[iOrdinal];
            if (rVar == null && rVar == this) {
                return;
            }
            rVarArr[iOrdinal] = this;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final c3.b a(SerialDescriptor serialDescriptor) {
        r rVar;
        E2.l.e("descriptor", serialDescriptor);
        e3.c cVar = this.f7943b;
        w wVarL = l.l(cVar, serialDescriptor);
        char c4 = wVarL.f7965d;
        d dVar = this.f7942a;
        dVar.f(c4);
        dVar.a();
        String str = this.f7949h;
        if (str != null) {
            String strB = this.f7950i;
            if (strB == null) {
                strB = serialDescriptor.b();
            }
            dVar.b();
            p(str);
            dVar.f(':');
            dVar.l();
            p(strB);
            this.f7949h = null;
            this.f7950i = null;
        }
        if (this.f7944c == wVarL) {
            return this;
        }
        r[] rVarArr = this.f7945d;
        return (rVarArr == null || (rVar = rVarArr[wVarL.ordinal()]) == null) ? new r(dVar, cVar, wVarL, rVarArr) : rVar;
    }

    @Override // c3.b
    public final void b(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        w wVar = this.f7944c;
        d dVar = this.f7942a;
        dVar.m();
        dVar.c();
        dVar.f(wVar.f7966e);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final E c() {
        return this.f7946e;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void d() {
        this.f7942a.i("null");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void e(double d4) {
        boolean z3 = this.f7948g;
        d dVar = this.f7942a;
        if (z3) {
            p(String.valueOf(d4));
        } else {
            dVar.getClass();
            ((N1.h) dVar.f7909b).l(String.valueOf(d4));
        }
        if (this.f7947f.f7745k) {
            return;
        }
        if (Double.isInfinite(d4) || Double.isNaN(d4)) {
            throw l.a(Double.valueOf(d4), ((N1.h) dVar.f7909b).toString());
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void f(short s3) {
        if (this.f7948g) {
            p(String.valueOf((int) s3));
        } else {
            this.f7942a.j(s3);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void g(byte b4) {
        if (this.f7948g) {
            p(String.valueOf((int) b4));
        } else {
            this.f7942a.e(b4);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void h(boolean z3) {
        if (this.f7948g) {
            p(String.valueOf(z3));
            return;
        }
        d dVar = this.f7942a;
        dVar.getClass();
        ((N1.h) dVar.f7909b).l(String.valueOf(z3));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void i(int i4) {
        if (this.f7948g) {
            p(String.valueOf(i4));
        } else {
            this.f7942a.g(i4);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final Encoder j(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        boolean zA = s.a(serialDescriptor);
        w wVar = this.f7944c;
        e3.c cVar = this.f7943b;
        d eVar = this.f7942a;
        if (zA) {
            if (!(eVar instanceof f)) {
                eVar = new f((N1.h) eVar.f7909b, this.f7948g);
            }
            return new r(eVar, cVar, wVar, null);
        }
        if (serialDescriptor.g() && serialDescriptor.equals(e3.i.f7751a)) {
            if (!(eVar instanceof e)) {
                eVar = new e((N1.h) eVar.f7909b, this.f7948g);
            }
            return new r(eVar, cVar, wVar, null);
        }
        if (this.f7949h != null) {
            this.f7950i = serialDescriptor.b();
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void k(KSerializer kSerializer, Object obj) {
        E2.l.e("serializer", kSerializer);
        e3.c cVar = this.f7943b;
        e3.h hVar = cVar.f7710a;
        if (hVar.f7743i) {
            kSerializer.serialize(this, obj);
            return;
        }
        boolean z3 = kSerializer instanceof Z2.b;
        String strF = null;
        if (!z3) {
            int iOrdinal = hVar.f7750p.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    p3.d dVarC = kSerializer.getDescriptor().c();
                    if (E2.l.a(dVarC, b3.h.f7111j) || E2.l.a(dVarC, b3.h.f7114m)) {
                        strF = l.f(cVar, kSerializer.getDescriptor());
                    }
                } else if (iOrdinal != 2) {
                    throw new B1.c();
                }
            }
        } else if (hVar.f7750p != e3.a.f7706d) {
            strF = l.f(cVar, kSerializer.getDescriptor());
        }
        if (!z3) {
            if (strF != null) {
                String strB = kSerializer.getDescriptor().b();
                this.f7949h = strF;
                this.f7950i = strB;
            }
            kSerializer.serialize(this, obj);
            return;
        }
        Z2.b bVar = (Z2.b) kSerializer;
        if (obj == null) {
            throw new IllegalArgumentException(("Value for serializer " + bVar.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
        }
        E2.l.e("<this>", bVar);
        E2.l.e("value", obj);
        c().getClass();
        bVar.getClass();
        E2.l.e("baseClass", null);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void l(float f4) {
        boolean z3 = this.f7948g;
        d dVar = this.f7942a;
        if (z3) {
            p(String.valueOf(f4));
        } else {
            dVar.getClass();
            ((N1.h) dVar.f7909b).l(String.valueOf(f4));
        }
        if (this.f7947f.f7745k) {
            return;
        }
        if (Float.isInfinite(f4) || Float.isNaN(f4)) {
            throw l.a(Float.valueOf(f4), ((N1.h) dVar.f7909b).toString());
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void m(long j4) {
        if (this.f7948g) {
            p(String.valueOf(j4));
        } else {
            this.f7942a.h(j4);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void n(char c4) {
        p(String.valueOf(c4));
    }

    @Override // c3.b
    public final boolean o(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        return this.f7947f.f7735a;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void p(String str) {
        E2.l.e("value", str);
        this.f7942a.k(str);
    }

    @Override // c3.b
    public final void q(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj) {
        E2.l.e("descriptor", serialDescriptor);
        E2.l.e("serializer", kSerializer);
        if (obj != null || this.f7947f.f7740f) {
            E2.l.e("descriptor", serialDescriptor);
            E2.l.e("serializer", kSerializer);
            t(serialDescriptor, i4);
            if (kSerializer.getDescriptor().i()) {
                k(kSerializer, obj);
            } else if (obj == null) {
                d();
            } else {
                k(kSerializer, obj);
            }
        }
    }

    public final c3.b r(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        return a(serialDescriptor);
    }

    public final void s(SerialDescriptor serialDescriptor, int i4, boolean z3) {
        E2.l.e("descriptor", serialDescriptor);
        t(serialDescriptor, i4);
        h(z3);
    }

    public final void t(SerialDescriptor serialDescriptor, int i4) {
        E2.l.e("descriptor", serialDescriptor);
        int iOrdinal = this.f7944c.ordinal();
        boolean z3 = true;
        d dVar = this.f7942a;
        if (iOrdinal == 1) {
            if (!dVar.f7908a) {
                dVar.f(',');
            }
            dVar.b();
            return;
        }
        if (iOrdinal == 2) {
            if (dVar.f7908a) {
                this.f7948g = true;
                dVar.b();
                return;
            }
            if (i4 % 2 == 0) {
                dVar.f(',');
                dVar.b();
            } else {
                dVar.f(':');
                dVar.l();
                z3 = false;
            }
            this.f7948g = z3;
            return;
        }
        if (iOrdinal == 3) {
            if (i4 == 0) {
                this.f7948g = true;
            }
            if (i4 == 1) {
                dVar.f(',');
                dVar.l();
                this.f7948g = false;
                return;
            }
            return;
        }
        if (!dVar.f7908a) {
            dVar.f(',');
        }
        dVar.b();
        e3.c cVar = this.f7943b;
        E2.l.e("json", cVar);
        l.k(cVar, serialDescriptor);
        p(serialDescriptor.f(i4));
        dVar.f(':');
        dVar.l();
    }

    public final void u(SerialDescriptor serialDescriptor, int i4, float f4) {
        E2.l.e("descriptor", serialDescriptor);
        t(serialDescriptor, i4);
        l(f4);
    }

    public final Encoder v(Q q4, int i4) {
        E2.l.e("descriptor", q4);
        t(q4, i4);
        return j(q4.k(i4));
    }

    public final void w(int i4, int i5, SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        t(serialDescriptor, i4);
        i(i5);
    }

    public final void x(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj) {
        E2.l.e("descriptor", serialDescriptor);
        E2.l.e("serializer", kSerializer);
        t(serialDescriptor, i4);
        k(kSerializer, obj);
    }

    public final void y(SerialDescriptor serialDescriptor, int i4, String str) {
        E2.l.e("descriptor", serialDescriptor);
        E2.l.e("value", str);
        t(serialDescriptor, i4);
        p(str);
    }
}
