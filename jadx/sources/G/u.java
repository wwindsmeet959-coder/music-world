package G;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import p013d1.AbstractC0551d;
import p057p.C0;
import p065r.C0738t0;
import p065r.C0744w0;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p072t.C0799x;
import p072t.g0;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p081v0.AbstractC0871f0;
import p081v0.C0897t;
import p081v0.W;

/* JADX INFO: loaded from: classes.dex */
public final class u extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1258h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Object obj, Object obj2, Object obj3, int i4) {
        super(2);
        this.f1255e = i4;
        this.f1257g = obj;
        this.f1258h = obj2;
        this.f1256f = obj3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1255e) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.q qVarR = AbstractC0551d.r(androidx.compose.foundation.layout.a.w(androidx.compose.foundation.layout.a.p((V.q) this.f1257g, 0.0f, y.f1279d, 1)), (C0) this.f1258h);
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    int i4 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarR);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p, i4, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    ((R.a) this.f1256f).b(C0799x.f10938a, c0127p, 6);
                    c0127p.q(true);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    V.q qVarR2 = androidx.compose.foundation.layout.a.r(g0.f10851b.g(1.0f, true), ((D2.e) this.f1257g) != null ? y.f1278c : 0, 0.0f, ((D2.e) this.f1258h) != null ? y.f1278c : 0, 0.0f, 10);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
                    int i5 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                    V.q qVarD2 = V.a.d(c0127p2, qVarR2);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i2);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, hE);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N2);
                    C0809h c0809h2 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p2, i5, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                    ((R.a) this.f1256f).invoke(c0127p2, 0);
                    c0127p2.q(true);
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    A.w wVar = (A.w) this.f1256f;
                    p061q.b bVar = (p061q.b) this.f1258h;
                    p061q.o.a(bVar, (V.q) this.f1257g, R.f.b(1156688164, new C.H(wVar, bVar, 3), c0127p3), c0127p3, RendererCapabilities.DECODER_SUPPORT_MASK);
                }
                break;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                E2.t tVar = (E2.t) this.f1257g;
                float f4 = fFloatValue - tVar.f878d;
                C0744w0 c0744w0 = (C0744w0) this.f1258h;
                long jG = c0744w0.g(c0744w0.c(f4));
                C0744w0 c0744w1 = ((C0738t0) this.f1256f).f10495a;
                tVar.f878d += c0744w0.c(c0744w0.f(C0744w0.a(c0744w1, c0744w1.f10516h, jG, 1)));
                break;
            default:
                C0127p c0127p4 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    AbstractC0871f0.a((C0897t) this.f1257g, (W) this.f1258h, (R.a) this.f1256f, c0127p4, 0);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(p061q.b bVar, V.q qVar, A.w wVar) {
        super(2);
        this.f1255e = 2;
        this.f1258h = bVar;
        this.f1257g = qVar;
        this.f1256f = wVar;
    }
}
