package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.ProfileTheme;
import java.util.Iterator;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272n implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f4780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f4782g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0272n(InterfaceC0102c0 interfaceC0102c0, W1.a aVar, W1.b bVar) {
        this.f4779d = 3;
        this.f4781f = interfaceC0102c0;
        this.f4780e = aVar;
        this.f4782g = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0493  */
    /* JADX WARN: Code duplicated, block: B:104:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:28:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0433  */
    /* JADX WARN: Code duplicated, block: B:86:0x0437  */
    /* JADX WARN: Code duplicated, block: B:91:0x0452  */
    /* JADX WARN: Code duplicated, block: B:94:0x0460  */
    /* JADX WARN: Code duplicated, block: B:96:0x0478  */
    /* JADX WARN: Code duplicated, block: B:99:0x048c  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        InterfaceC0102c0 interfaceC0102c0;
        W1.a aVar;
        long j4;
        int i4;
        I0.y yVar;
        W1.a aVar2;
        long j5;
        J.W w3;
        int i5;
        C0810i c0810i;
        C0809h c0809h;
        J.W w4 = C0119l.f2024a;
        p064q2.y yVar2 = p064q2.y.f10150a;
        W1.b bVar = this.f4782g;
        boolean z3 = false;
        W1.a aVar3 = this.f4780e;
        V.n nVar = V.n.f3688a;
        InterfaceC0102c0 interfaceC0102c1 = this.f4781f;
        int i6 = 1;
        switch (this.f4779d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    int i7 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i2);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                    C0809h c0809h2 = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p, i7, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p, qVarD);
                    List list = AbstractC0287q.f4856a;
                    G.M.b(B.j.k("No guide section matches “", N2.o.b1((String) interfaceC0102c1.getValue()).toString(), "”."), null, aVar3.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 0, 65530);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 4));
                    G.M.b("Try a shorter word like play, lyrics, profile, launch, downloads or privacy.", null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 6, 0, 65530);
                    c0127p.q(true);
                }
                break;
            case 1:
                J.W w5 = w4;
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    Iterator it = ProfileKt.getPROFILE_THEMES().iterator();
                    while (it.hasNext()) {
                        ProfileTheme profileTheme = (ProfileTheme) it.next();
                        boolean zA = E2.l.a(profileTheme.getKey(), (String) interfaceC0102c1.getValue());
                        float f4 = 14;
                        V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(nVar, p086x.e.a(f4)), zA ? aVar3.f5181j : C0518u.f7298g, AbstractC0514p.f7286a);
                        float f5 = 1;
                        long j6 = aVar3.f5179h;
                        V.q qVarD2 = p013d1.S.d(qVarB, f5, zA ? C0518u.c(0.6f, j6) : aVar3.f5177f, p086x.e.a(f4));
                        c0127p2.V(1166948350);
                        boolean zG = c0127p2.g(interfaceC0102c1) | c0127p2.g(profileTheme);
                        Object objL = c0127p2.L();
                        if (zG || objL == w5) {
                            objL = new Y0(profileTheme, interfaceC0102c1, 7);
                            c0127p2.f0(objL);
                        }
                        c0127p2.q(false);
                        float f6 = 6;
                        V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD2, false, null, null, (D2.a) objL, 7), 8, f6);
                        p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(f6), V.b.f3671n, c0127p2, 54);
                        int i8 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                        V.q qVarD3 = V.a.d(c0127p2, qVarO);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i3 = C0811j.f11347b;
                        c0127p2.Z();
                        Iterator it2 = it;
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i3);
                        } else {
                            c0127p2.i0();
                        }
                        C0809h c0809h3 = C0811j.f11351f;
                        C0103d.V(c0809h3, c0127p2, e0VarB);
                        C0809h c0809h4 = C0811j.f11350e;
                        C0103d.V(c0809h4, c0127p2, interfaceC0124n0N2);
                        C0809h c0809h5 = C0811j.f11352g;
                        J.W w6 = w5;
                        if (c0127p2.f2058O) {
                            interfaceC0102c0 = interfaceC0102c1;
                        } else {
                            interfaceC0102c0 = interfaceC0102c1;
                            if (!E2.l.a(c0127p2.L(), Integer.valueOf(i8))) {
                            }
                            C0809h c0809h6 = C0811j.f11349d;
                            C0103d.V(c0809h6, c0127p2, qVarD3);
                            V.q qVarT = androidx.compose.foundation.layout.a.t(nVar, 22);
                            p086x.d dVar = p086x.e.f12236a;
                            aVar = aVar3;
                            p064q2.y yVar3 = yVar2;
                            W1.b bVar2 = bVar;
                            V.q qVarA = androidx.compose.foundation.a.a(G2.a.n(qVarT, dVar), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme.getC1())), new C0518u(AbstractC0514p.d(profileTheme.getC2())), new C0518u(AbstractC0514p.d(profileTheme.getC3()))), null, 0L, 9187343241974906880L, 0));
                            j4 = C0518u.f7295d;
                            V.q qVarD4 = p013d1.S.d(qVarA, f5, C0518u.c(0.35f, j4), dVar);
                            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                            i4 = c0127p2.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                            V.q qVarD5 = V.a.d(c0127p2, qVarD4);
                            c0127p2.Z();
                            if (c0127p2.f2058O) {
                                c0127p2.m(c0810i3);
                            } else {
                                c0127p2.i0();
                            }
                            C0103d.V(c0809h3, c0127p2, hE);
                            C0103d.V(c0809h4, c0127p2, interfaceC0124n0N3);
                            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                                p046m0.a.h(i4, c0127p2, i4, c0809h5);
                            }
                            C0103d.V(c0809h6, c0127p2, qVarD5);
                            c0127p2.V(912708102);
                            if (zA) {
                                AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar, 13), j4, c0127p2, 3504);
                            }
                            c0127p2.q(false);
                            c0127p2.q(true);
                            String label = profileTheme.getLabel();
                            D0.J j7 = bVar2.f5204k;
                            if (zA) {
                                yVar = I0.y.f1774j;
                            } else {
                                yVar = I0.y.f1772h;
                            }
                            D0.J jB = D0.J.b(j7, 0L, p3.l.L(12.5d), yVar, null, null, 0L, 0L, null, null, 16777209);
                            if (zA) {
                                j5 = j6;
                                aVar2 = aVar;
                            } else {
                                aVar2 = aVar;
                                j5 = aVar2.f5173b;
                            }
                            G.M.b(label, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p2, 0, 0, 65530);
                            c0127p2.q(true);
                            it = it2;
                            bVar = bVar2;
                            aVar3 = aVar2;
                            w5 = w6;
                            interfaceC0102c1 = interfaceC0102c0;
                            yVar2 = yVar3;
                        }
                        p046m0.a.h(i8, c0127p2, i8, c0809h5);
                        C0809h c0809h7 = C0811j.f11349d;
                        C0103d.V(c0809h7, c0127p2, qVarD3);
                        V.q qVarT2 = androidx.compose.foundation.layout.a.t(nVar, 22);
                        p086x.d dVar2 = p086x.e.f12236a;
                        aVar = aVar3;
                        p064q2.y yVar4 = yVar2;
                        W1.b bVar3 = bVar;
                        V.q qVarA2 = androidx.compose.foundation.a.a(G2.a.n(qVarT2, dVar2), new p009c0.C(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme.getC1())), new C0518u(AbstractC0514p.d(profileTheme.getC2())), new C0518u(AbstractC0514p.d(profileTheme.getC3()))), null, 0L, 9187343241974906880L, 0));
                        j4 = C0518u.f7295d;
                        V.q qVarD6 = p013d1.S.d(qVarA2, f5, C0518u.c(0.35f, j4), dVar2);
                        p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                        i4 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                        V.q qVarD7 = V.a.d(c0127p2, qVarD6);
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i3);
                        } else {
                            c0127p2.i0();
                        }
                        C0103d.V(c0809h3, c0127p2, hE2);
                        C0103d.V(c0809h4, c0127p2, interfaceC0124n0N4);
                        if (c0127p2.f2058O) {
                            p046m0.a.h(i4, c0127p2, i4, c0809h5);
                        } else {
                            p046m0.a.h(i4, c0127p2, i4, c0809h5);
                        }
                        C0103d.V(c0809h7, c0127p2, qVarD7);
                        c0127p2.V(912708102);
                        if (zA) {
                            AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar, 13), j4, c0127p2, 3504);
                        }
                        c0127p2.q(false);
                        c0127p2.q(true);
                        String label2 = profileTheme.getLabel();
                        D0.J j8 = bVar3.f5204k;
                        if (zA) {
                            yVar = I0.y.f1774j;
                        } else {
                            yVar = I0.y.f1772h;
                        }
                        D0.J jB2 = D0.J.b(j8, 0L, p3.l.L(12.5d), yVar, null, null, 0L, 0L, null, null, 16777209);
                        if (zA) {
                            j5 = j6;
                            aVar2 = aVar;
                        } else {
                            aVar2 = aVar;
                            j5 = aVar2.f5173b;
                        }
                        G.M.b(label2, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p2, 0, 0, 65530);
                        c0127p2.q(true);
                        it = it2;
                        bVar = bVar3;
                        aVar3 = aVar2;
                        w5 = w6;
                        interfaceC0102c1 = interfaceC0102c0;
                        yVar2 = yVar4;
                    }
                }
                break;
            case 2:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p3, 0);
                    int i9 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p3.n();
                    V.q qVarD8 = V.a.d(c0127p3, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i4 = C0811j.f11347b;
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i4);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p3, c0798wA2);
                    C0103d.V(C0811j.f11350e, c0127p3, interfaceC0124n0N5);
                    C0809h c0809h8 = C0811j.f11352g;
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p3, i9, c0809h8);
                    }
                    C0103d.V(C0811j.f11349d, c0127p3, qVarD8);
                    C0.i("Profile theme", null, null, c0127p3, 6, 6);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 4));
                    G.M.b("Tints your avatar monogram and profile identity. Preview updates instantly.", null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.M(12), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 6, 0, 65530);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 10));
                    float f7 = 8;
                    p072t.I.a(null, AbstractC0785i.h(f7), AbstractC0785i.h(f7), 0, 0, null, R.f.b(1212362682, new C0272n(aVar3, interfaceC0102c1, bVar), c0127p3), c0127p3, 1573296, 57);
                    c0127p3.q(true);
                }
                break;
            default:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue4 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    for (String str : (List) interfaceC0102c1.getValue()) {
                        p086x.d dVar3 = p086x.e.f12236a;
                        J.W w7 = w4;
                        V.q qVarD9 = p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(nVar, dVar3), aVar3.f5181j, AbstractC0514p.f7286a), i6, C0518u.c(0.4f, aVar3.f5179h), dVar3);
                        c0127p4 = c0127p4;
                        c0127p4.V(1167156612);
                        boolean zG2 = c0127p4.g(interfaceC0102c1) | c0127p4.g(str);
                        Object objL2 = c0127p4.L();
                        if (zG2) {
                            w3 = w7;
                        } else {
                            w3 = w7;
                            if (objL2 == w3) {
                            }
                            c0127p4.q(z3);
                            float f8 = 7;
                            V.q qVarQ = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarD9, false, null, null, (D2.a) objL2, 7), 12, f8, 8, f8);
                            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(5), V.b.f3671n, c0127p4, 54);
                            i5 = c0127p4.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N6 = c0127p4.n();
                            V.q qVarD10 = V.a.d(c0127p4, qVarQ);
                            InterfaceC0812k.f11355c.getClass();
                            c0810i = C0811j.f11347b;
                            c0127p4.Z();
                            if (c0127p4.f2058O) {
                                c0127p4.m(c0810i);
                            } else {
                                c0127p4.i0();
                            }
                            C0103d.V(C0811j.f11351f, c0127p4, e0VarB2);
                            C0103d.V(C0811j.f11350e, c0127p4, interfaceC0124n0N6);
                            c0809h = C0811j.f11352g;
                            if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i5))) {
                                p046m0.a.h(i5, c0127p4, i5, c0809h);
                            }
                            C0103d.V(C0811j.f11349d, c0127p4, qVarD10);
                            G.M.b(str, null, aVar3.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(12.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 3072, 57338);
                            AbstractC0078n.a(p046m0.d.M(), B.j.y("Remove ", str), androidx.compose.foundation.layout.a.t(nVar, 13), aVar3.f5179h, c0127p4, RendererCapabilities.DECODER_SUPPORT_MASK);
                            c0127p4.q(true);
                            w4 = w3;
                            i6 = 1;
                            z3 = false;
                        }
                        objL2 = new C0325x3(str, interfaceC0102c1, 1);
                        c0127p4.f0(objL2);
                        c0127p4.q(z3);
                        float f9 = 7;
                        V.q qVarQ2 = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarD9, false, null, null, (D2.a) objL2, 7), 12, f9, 8, f9);
                        p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(5), V.b.f3671n, c0127p4, 54);
                        i5 = c0127p4.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p4.n();
                        V.q qVarD11 = V.a.d(c0127p4, qVarQ2);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p4.Z();
                        if (c0127p4.f2058O) {
                            c0127p4.m(c0810i);
                        } else {
                            c0127p4.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p4, e0VarB3);
                        C0103d.V(C0811j.f11350e, c0127p4, interfaceC0124n0N7);
                        c0809h = C0811j.f11352g;
                        if (c0127p4.f2058O) {
                            p046m0.a.h(i5, c0127p4, i5, c0809h);
                        } else {
                            p046m0.a.h(i5, c0127p4, i5, c0809h);
                        }
                        C0103d.V(C0811j.f11349d, c0127p4, qVarD11);
                        G.M.b(str, null, aVar3.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(12.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 3072, 57338);
                        AbstractC0078n.a(p046m0.d.M(), B.j.y("Remove ", str), androidx.compose.foundation.layout.a.t(nVar, 13), aVar3.f5179h, c0127p4, RendererCapabilities.DECODER_SUPPORT_MASK);
                        c0127p4.q(true);
                        w4 = w3;
                        i6 = 1;
                        z3 = false;
                    }
                }
                break;
        }
        return yVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0272n(W1.a aVar, InterfaceC0102c0 interfaceC0102c0, W1.b bVar) {
        this.f4779d = 1;
        this.f4780e = aVar;
        this.f4781f = interfaceC0102c0;
        this.f4782g = bVar;
    }

    public /* synthetic */ C0272n(W1.b bVar, W1.a aVar, InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f4779d = i4;
        this.f4782g = bVar;
        this.f4780e = aVar;
        this.f4781f = interfaceC0102c0;
    }
}
