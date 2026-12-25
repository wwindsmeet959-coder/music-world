package V1;

import G.C0070f;
import G1.C0082c;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.ts.TsExtractor;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p072t.C0799x;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class H implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3880f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public H(InterfaceC0102c0 interfaceC0102c0, S2 s3) {
        this.f3878d = 1;
        this.f3879e = interfaceC0102c0;
        this.f3880f = s3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: J.p */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v33 */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        boolean z3;
        boolean z4;
        ?? r4;
        boolean z5;
        boolean z6;
        ?? r5;
        boolean z7;
        switch (this.f3878d) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
                    boolean z8 = ((Configuration) c0127p.l(AndroidCompositionLocals_androidKt.f5870a)).screenWidthDp >= 1024;
                    Activity activityB = W1.c.b(context, c0127p);
                    c0127p.V(-706159105);
                    boolean zI = c0127p.i(activityB);
                    S2 s3 = (S2) this.f3880f;
                    boolean zI2 = zI | c0127p.i(s3);
                    Object objL = c0127p.L();
                    Object obj3 = C0119l.f2024a;
                    if (zI2 || objL == obj3) {
                        objL = new R2.c(activityB, s3, 1);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0103d.c(activityB, (D2.c) objL, c0127p);
                    InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f3879e;
                    Integer numValueOf = Integer.valueOf(((j4) interfaceC0102c0.getValue()).f4695V.f3590c);
                    Boolean boolValueOf = Boolean.valueOf(((j4) interfaceC0102c0.getValue()).f4695V.f3591d.f3544e);
                    c0127p.V(-706140900);
                    boolean zI3 = c0127p.i(activityB) | c0127p.g(interfaceC0102c0);
                    Object objL2 = c0127p.L();
                    if (zI3 || objL2 == obj3) {
                        objL2 = new C(activityB, interfaceC0102c0, null);
                        c0127p.f0(objL2);
                    }
                    c0127p.q(false);
                    C0103d.i(numValueOf, boolValueOf, activityB, (D2.e) objL2, c0127p);
                    boolean z9 = ((j4) interfaceC0102c0.getValue()).f4720y || ((j4) interfaceC0102c0.getValue()).f4721z;
                    boolean z10 = (((j4) interfaceC0102c0.getValue()).f4696a || z9) ? false : true;
                    Boolean bool = (Boolean) c0127p.l(W1.c.f5210e);
                    boolean zBooleanValue = bool.booleanValue();
                    Boolean boolValueOf2 = Boolean.valueOf(z10);
                    c0127p.V(-706124005);
                    boolean zI4 = c0127p.i(activityB) | c0127p.h(z10) | c0127p.h(zBooleanValue);
                    Object objL3 = c0127p.L();
                    if (zI4 || objL3 == obj3) {
                        objL3 = new D(activityB, z10, zBooleanValue, null);
                        c0127p.f0(objL3);
                    }
                    c0127p.q(false);
                    C0103d.i(bool, boolValueOf2, activityB, (D2.e) objL3, c0127p);
                    c0127p.V(-706099666);
                    V.i iVar = V.b.f3661d;
                    FillElement fillElement = androidx.compose.foundation.layout.a.f5764c;
                    if (z10) {
                        Object objF = B.j.f(c0127p, false, -706072798);
                        J.W w3 = J.W.f1975i;
                        if (objF == obj3) {
                            objF = C0103d.N(Boolean.FALSE, w3);
                            c0127p.f0(objF);
                        }
                        InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) objF;
                        Object objF2 = B.j.f(c0127p, false, -706070590);
                        if (objF2 == obj3) {
                            objF2 = C0103d.N(Boolean.FALSE, w3);
                            c0127p.f0(objF2);
                        }
                        InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) objF2;
                        c0127p.q(false);
                        p022g.a aVar = new p022g.a(3);
                        c0127p.V(-706065685);
                        boolean zI5 = c0127p.i(s3);
                        Object objL4 = c0127p.L();
                        if (zI5 || objL4 == obj3) {
                            objL4 = new A(s3, 0);
                            c0127p.f0(objL4);
                        }
                        c0127p.q(false);
                        d.i iVarN = p3.d.N(aVar, (D2.c) objL4, c0127p, 0);
                        p022g.a aVar2 = new p022g.a(3);
                        c0127p.V(-706059357);
                        Object objL5 = c0127p.L();
                        if (objL5 == obj3) {
                            objL5 = new C0082c(4);
                            c0127p.f0(objL5);
                        }
                        c0127p.q(false);
                        d.i iVarN2 = p3.d.N(aVar2, (D2.c) objL5, c0127p, 48);
                        Boolean boolValueOf3 = Boolean.valueOf(((j4) interfaceC0102c0.getValue()).f4698c);
                        c0127p.V(-706057068);
                        boolean zG = c0127p.g(interfaceC0102c0) | c0127p.i(context) | c0127p.i(s3) | c0127p.i(iVarN2);
                        Object objL6 = c0127p.L();
                        if (zG || objL6 == obj3) {
                            objL6 = new E(context, (S2) this.f3880f, interfaceC0102c0, interfaceC0102c2, iVarN2, null);
                            c0127p.f0(objL6);
                        }
                        c0127p.q(false);
                        C0103d.g((D2.e) objL6, c0127p, boolValueOf3);
                        Boolean boolValueOf4 = Boolean.valueOf(((j4) interfaceC0102c0.getValue()).f4697b.getVisualizer());
                        Boolean boolValueOf5 = Boolean.valueOf(((j4) interfaceC0102c0.getValue()).f4698c);
                        Boolean boolValueOf6 = Boolean.valueOf(((j4) interfaceC0102c0.getValue()).f4694U);
                        c0127p.V(-706032175);
                        boolean zG2 = c0127p.g(interfaceC0102c0) | c0127p.i(iVarN);
                        Object objL7 = c0127p.L();
                        if (zG2 || objL7 == obj3) {
                            objL7 = new F(interfaceC0102c0, interfaceC0102c1, iVarN, null);
                            c0127p.f0(objL7);
                        }
                        c0127p.q(false);
                        C0103d.i(boolValueOf4, boolValueOf5, boolValueOf6, (D2.e) objL7, c0127p);
                        boolean z11 = !(((j4) interfaceC0102c0.getValue()).f4710o || ((j4) interfaceC0102c0.getValue()).f4712q || ((j4) interfaceC0102c0.getValue()).f4713r || ((j4) interfaceC0102c0.getValue()).f4719x != null || ((j4) interfaceC0102c0.getValue()).f4718w || ((j4) interfaceC0102c0.getValue()).f4714s || ((j4) interfaceC0102c0.getValue()).f4715t || ((j4) interfaceC0102c0.getValue()).f4716u);
                        c0127p.V(-706011618);
                        boolean zG3 = c0127p.g(interfaceC0102c0) | c0127p.i(s3);
                        Object objL8 = c0127p.L();
                        if (zG3 || objL8 == obj3) {
                            objL8 = new B(s3, interfaceC0102c0, 0);
                            c0127p.f0(objL8);
                        }
                        c0127p.q(false);
                        p3.l.c(z11, (D2.a) objL8, c0127p, 0, 0);
                        V.n nVar = V.n.f3688a;
                        p069s0.H hE = AbstractC0790n.e(iVar, false);
                        int i4 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                        V.q qVarD = V.a.d(c0127p, fillElement);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i);
                        } else {
                            c0127p.i0();
                        }
                        C0809h c0809h = C0811j.f11351f;
                        C0103d.V(c0809h, c0127p, hE);
                        C0809h c0809h2 = C0811j.f11350e;
                        C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
                        C0809h c0809h3 = C0811j.f11352g;
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                            p046m0.a.h(i4, c0127p, i4, c0809h3);
                        }
                        C0809h c0809h4 = C0811j.f11349d;
                        C0103d.V(c0809h4, c0127p, qVarD);
                        C0.a(null, c0127p, 0);
                        if (z8) {
                            c0127p.V(3807165);
                            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p, 0);
                            int i5 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                            V.q qVarD2 = V.a.d(c0127p, fillElement);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h, c0127p, e0VarB);
                            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                                p046m0.a.h(i5, c0127p, i5, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD2);
                            android.support.v4.media.session.b.l((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                            V.q qVarF = androidx.compose.foundation.layout.a.f(p072t.g0.f10851b.g(1.0f, true), 1.0f);
                            p069s0.H hE2 = AbstractC0790n.e(iVar, false);
                            int i6 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                            V.q qVarD3 = V.a.d(c0127p, qVarF);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h, c0127p, hE2);
                            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                                p046m0.a.h(i6, c0127p, i6, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD3);
                            android.support.v4.media.session.b.e((j4) interfaceC0102c0.getValue(), s3, androidx.compose.foundation.layout.a.c(14, 0.0f, 30, 5), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            c0127p.q(true);
                            c0127p.q(true);
                            c0127p.q(false);
                        } else {
                            c0127p.V(4142368);
                            p069s0.H hE3 = AbstractC0790n.e(iVar, false);
                            int i7 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                            V.q qVarD4 = V.a.d(c0127p, fillElement);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h, c0127p, hE3);
                            C0103d.V(c0809h2, c0127p, interfaceC0124n0N4);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                                p046m0.a.h(i7, c0127p, i7, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD4);
                            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f5765a;
                            C0779c c0779c = AbstractC0785i.f10861c;
                            C0798w c0798wA = AbstractC0796u.a(c0779c, V.b.f3673p, c0127p, 0);
                            int i8 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                            V.q qVarD5 = V.a.d(c0127p, fillElement);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h, c0127p, c0798wA);
                            C0103d.V(c0809h2, c0127p, interfaceC0124n0N5);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                                p046m0.a.h(i8, c0127p, i8, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD5);
                            android.support.v4.media.session.b.h((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                            V.q qVarH = androidx.compose.foundation.layout.a.h(C0799x.a(nVar), 1.0f);
                            p069s0.H hE4 = AbstractC0790n.e(iVar, false);
                            int i9 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N6 = c0127p.n();
                            V.q qVarD6 = V.a.d(c0127p, qVarH);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h, c0127p, hE4);
                            C0103d.V(c0809h2, c0127p, interfaceC0124n0N6);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                                p046m0.a.h(i9, c0127p, i9, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD6);
                            float f4 = 2;
                            android.support.v4.media.session.b.e((j4) interfaceC0102c0.getValue(), s3, androidx.compose.foundation.layout.a.c(f4, 0.0f, ((j4) interfaceC0102c0.getValue()).f4700e.get(((j4) interfaceC0102c0.getValue()).E) != null ? TsExtractor.TS_PACKET_SIZE : 110, 5), c0127p, 0);
                            c0127p.q(true);
                            c0127p.q(true);
                            V.q qVarR = androidx.compose.foundation.layout.a.r(V.a.b(androidx.compose.foundation.layout.a.h(bVar.a(nVar, V.b.f3668k), 1.0f), new p072t.M(3, 4)), 0.0f, 0.0f, 0.0f, 6, 7);
                            C0798w c0798wA2 = AbstractC0796u.a(c0779c, V.b.f3674q, c0127p, 48);
                            int i10 = c0127p.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N7 = c0127p.n();
                            V.q qVarD7 = V.a.d(c0127p, qVarR);
                            c0127p.Z();
                            if (c0127p.f2058O) {
                                c0127p.m(c0810i);
                            } else {
                                c0127p.i0();
                            }
                            C0103d.V(c0809h, c0127p, c0798wA2);
                            C0103d.V(c0809h2, c0127p, interfaceC0124n0N7);
                            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                                p046m0.a.h(i10, c0127p, i10, c0809h3);
                            }
                            C0103d.V(c0809h4, c0127p, qVarD7);
                            c0127p.V(-616474887);
                            if (((j4) interfaceC0102c0.getValue()).f4700e.get(((j4) interfaceC0102c0.getValue()).E) != null) {
                                p046m0.d.f((j4) interfaceC0102c0.getValue(), s3, androidx.compose.foundation.layout.a.o(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 10, f4), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                            }
                            c0127p.q(false);
                            android.support.v4.media.session.b.b((j4) interfaceC0102c0.getValue(), s3, androidx.compose.foundation.layout.a.p(nVar, 12, 0.0f, 2), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
                            c0127p.q(true);
                            c0127p.q(true);
                            c0127p.q(false);
                        }
                        c0127p.V(1385656749);
                        if (((j4) interfaceC0102c0.getValue()).f4710o) {
                            z3 = false;
                            p046m0.d.j((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                        } else {
                            z3 = false;
                        }
                        c0127p.q(z3);
                        c0127p.V(1385659660);
                        if (((j4) interfaceC0102c0.getValue()).f4712q) {
                            z4 = false;
                            p000a.a.I((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                        } else {
                            z4 = false;
                        }
                        c0127p.q(z4);
                        c0127p.V(1385662545);
                        if (((j4) interfaceC0102c0.getValue()).f4713r) {
                            r4 = 0;
                            g4.f((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                        } else {
                            r4 = 0;
                        }
                        c0127p.q(r4);
                        android.support.v4.media.session.b.q((j4) interfaceC0102c0.getValue(), s3, c0127p, r4);
                        android.support.v4.media.session.b.i((j4) interfaceC0102c0.getValue(), s3, c0127p, r4);
                        c0127p.V(1385668018);
                        if (((j4) interfaceC0102c0.getValue()).f4714s) {
                            z5 = false;
                            AbstractC0287q.b((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                        } else {
                            z5 = false;
                        }
                        c0127p.q(z5);
                        c0127p.V(1385670059);
                        if (((j4) interfaceC0102c0.getValue()).f4715t) {
                            z6 = false;
                            AbstractC0287q.f((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                        } else {
                            z6 = false;
                        }
                        c0127p.q(z6);
                        c0127p.V(1385671899);
                        if (((j4) interfaceC0102c0.getValue()).f4716u) {
                            r5 = 0;
                            p3.l.l((j4) interfaceC0102c0.getValue(), s3, c0127p, 0);
                        } else {
                            r5 = 0;
                        }
                        c0127p.q(r5);
                        android.support.v4.media.session.b.p((j4) interfaceC0102c0.getValue(), s3, c0127p, r5);
                        c0127p.q(true);
                    } else {
                        c0127p.V(-706098285);
                        boolean zI6 = c0127p.i(s3);
                        Object objL9 = c0127p.L();
                        if (zI6 || objL9 == obj3) {
                            objL9 = new C0232f(s3, 13);
                            c0127p.f0(objL9);
                        }
                        c0127p.q(false);
                        p3.l.c(z9, (D2.a) objL9, c0127p, 0, 0);
                        V.q qVarB = androidx.compose.foundation.a.b(fillElement, C0518u.f7293b, AbstractC0514p.f7286a);
                        p069s0.H hE5 = AbstractC0790n.e(iVar, false);
                        int i11 = c0127p.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N8 = c0127p.n();
                        V.q qVarD8 = V.a.d(c0127p, qVarB);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i2 = C0811j.f11347b;
                        c0127p.Z();
                        if (c0127p.f2058O) {
                            c0127p.m(c0810i2);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p, hE5);
                        C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N8);
                        C0809h c0809h5 = C0811j.f11352g;
                        if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                            p046m0.a.h(i11, c0127p, i11, c0809h5);
                        }
                        C0103d.V(C0811j.f11349d, c0127p, qVarD8);
                        c0127p.V(1385503821);
                        if (z9) {
                            c0127p.R(1385504950, 0, Integer.valueOf(((j4) interfaceC0102c0.getValue()).f4676A), null);
                            boolean z12 = ((j4) interfaceC0102c0.getValue()).f4697b.getReducedMotion() && !((j4) interfaceC0102c0.getValue()).f4721z;
                            boolean launchSound = ((j4) interfaceC0102c0.getValue()).f4697b.getLaunchSound();
                            float launchDuration = ((j4) interfaceC0102c0.getValue()).f4697b.getLaunchDuration();
                            int i12 = ((j4) interfaceC0102c0.getValue()).f4676A;
                            c0127p.V(1385517301);
                            boolean zI7 = c0127p.i(s3);
                            Object objL10 = c0127p.L();
                            if (zI7 || objL10 == obj3) {
                                objL10 = new C0232f(s3, 14);
                                c0127p.f0(objL10);
                            }
                            c0127p.q(false);
                            G2.a.b(z12, launchSound, launchDuration, i12, (D2.a) objL10, c0127p, 0);
                            z7 = false;
                            c0127p.q(false);
                        } else {
                            z7 = false;
                        }
                        c0127p.q(z7);
                        c0127p.q(true);
                        c0127p.q(z7);
                    }
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    InterfaceC0102c0 interfaceC0102c3 = (InterfaceC0102c0) this.f3879e;
                    W1.c.a(((j4) interfaceC0102c3.getValue()).f4697b, R.f.b(914110047, new H((S2) this.f3880f, interfaceC0102c3, 0), c0127p2), c0127p2, 48);
                }
                break;
            default:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    G.q.a((C0070f) this.f3880f, null, (G.N) c0127p3.l(G.O.f1131a), (R.a) this.f3879e, c0127p3, 0);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ H(Object obj, Object obj2, int i4) {
        this.f3878d = i4;
        this.f3880f = obj;
        this.f3879e = obj2;
    }
}
