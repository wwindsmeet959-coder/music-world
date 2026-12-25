package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Track;
import p072t.AbstractC0790n;
import p072t.C0795t;
import p077u0.C0809h;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class A3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f3727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f3728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f3729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Track f3730g;

    public A3(float f4, float f5, float f6, Track track) {
        this.f3727d = f4;
        this.f3728e = f5;
        this.f3729f = f6;
        this.f3730g = track;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: boolean */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i4;
        float f4;
        C0795t c0795t = (C0795t) obj;
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$BoxWithConstraints", c0795t);
        int i5 = 2;
        if ((iIntValue & 6) == 0) {
            iIntValue |= c0127p.g(c0795t) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            long j4 = c0795t.f10929b;
            boolean zD = P0.a.d(j4);
            p069s0.a0 a0Var = c0795t.f10928a;
            float fR0 = zD ? a0Var.r0(P0.a.h(j4)) : Float.POSITIVE_INFINITY;
            float fR1 = P0.a.c(j4) ? a0Var.r0(P0.a.g(j4)) : Float.POSITIVE_INFINITY;
            boolean z3 = false;
            int i6 = 0;
            while (i6 < i5) {
                c0127p.V(449217347);
                int i7 = z3 ? 1 : 0;
                boolean z4 = z3;
                while (i7 < i5) {
                    final float f5 = i7 == 0 ? -1.0f : 1.0f;
                    float f6 = i6 == 0 ? -1.0f : 1.0f;
                    V.n nVar = V.n.f3688a;
                    float f7 = i5;
                    float f8 = fR0 / f7;
                    float f9 = fR1 / f7;
                    V.q qVarU = androidx.compose.foundation.layout.a.u(nVar, f8, f9);
                    final float f10 = this.f3727d;
                    V.q qVarL = androidx.compose.foundation.layout.a.l(qVarU, f5 * f10 * fR0 * 0.16f, f6 * f10 * fR1 * 0.16f);
                    c0127p.V(449228488);
                    boolean zD2 = c0127p.d(f10) | c0127p.d(f5);
                    final float f11 = this.f3728e;
                    boolean zD3 = zD2 | c0127p.d(f11);
                    Object objL = c0127p.L();
                    if (zD3) {
                        Object obj5 = new D2.c() { // from class: V1.z3
                            @Override // D2.c
                            public final Object invoke(Object obj6) {
                                p009c0.M m4 = (p009c0.M) obj6;
                                E2.l.e("$this$graphicsLayer", m4);
                                m4.i(f10 * 14.0f * f5);
                                m4.c(E1.b.B(f11, 0.0f, 1.0f));
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p.f0(obj5);
                        obj4 = obj5;
                    } else {
                        obj4 = objL;
                        if (objL == C0119l.f2024a) {
                            Object obj6 = new D2.c() { // from class: V1.z3
                                @Override // D2.c
                                public final Object invoke(Object obj7) {
                                    p009c0.M m4 = (p009c0.M) obj7;
                                    E2.l.e("$this$graphicsLayer", m4);
                                    m4.i(f10 * 14.0f * f5);
                                    m4.c(E1.b.B(f11, 0.0f, 1.0f));
                                    return p064q2.y.f10150a;
                                }
                            };
                            c0127p.f0(obj6);
                            obj4 = obj6;
                        }
                    }
                    c0127p.q(z4);
                    V.q qVarA = androidx.compose.ui.graphics.a.a(qVarL, (D2.c) obj4);
                    float f12 = this.f3729f;
                    V.q qVarO = G2.a.o(G2.a.n(qVarA, p086x.e.a(0.32f * f12)));
                    p069s0.H hE = AbstractC0790n.e(V.b.f3661d, z4);
                    int i8 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarO);
                    InterfaceC0812k.f11355c.getClass();
                    D2.a aVar = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(aVar);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, hE);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                        p046m0.a.h(i8, c0127p, i8, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    V.q qVarU2 = androidx.compose.foundation.layout.a.u(nVar, fR0, fR1);
                    if (i7 == 0) {
                        i4 = 0;
                        f4 = 0;
                    } else {
                        i4 = 0;
                        f4 = -f8;
                    }
                    p046m0.d.r(this.f3730g, androidx.compose.foundation.layout.a.l(qVarU2, f4, i6 == 0 ? i4 : -f9), f12, c0127p, i4);
                    c0127p.q(true);
                    i7++;
                    z4 = i4;
                    i5 = 2;
                }
                boolean z5 = z4;
                c0127p.q(z5);
                i6++;
                z3 = z5 ? 1 : 0;
                i5 = 2;
            }
        }
        return p064q2.y.f10150a;
    }
}
