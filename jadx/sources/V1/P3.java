package V1;

import G.AbstractC0078n;
import G1.C0082c;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.data.Settings;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class P3 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4122d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f4123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f4125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j4 f4126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4128j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public P3(S2 s3, j4 j4Var, W1.a aVar, W1.b bVar, d.i iVar, d.i iVar2) {
        this.f4126h = j4Var;
        this.f4125g = bVar;
        this.f4123e = aVar;
        this.f4124f = s3;
        this.f4127i = iVar;
        this.f4128j = iVar2;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        long j4;
        float f4;
        String strN;
        long j5;
        float f5;
        long jC;
        P3 p4 = this;
        p064q2.y yVar = p064q2.y.f10150a;
        Object obj3 = p4.f4128j;
        Object obj4 = p4.f4127i;
        V.n nVar = V.n.f3688a;
        switch (p4.f4122d) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    int i4 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, nVar);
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
                    C0.r("Streaming", "Playback source", null, null, null, c0127p, 54, 28);
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    float f6 = 28;
                    float f7 = 18;
                    p072t.Z z3 = new p072t.Z(f7, f7, f7, f7);
                    j4 j4Var = p4.f4126h;
                    W1.b bVar = p4.f4125g;
                    W1.a aVar = p4.f4123e;
                    S2 s3 = p4.f4124f;
                    C0.l(qVarH, f6, z3, 0.0f, 0.0f, R.f.b(-1435714151, new C0300s3(j4Var, bVar, aVar, s3, 1), c0127p), c0127p, 197046, 24);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 20));
                    C0.r("Local-first", "Your data", null, null, null, c0127p, 54, 28);
                    C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f6, new p072t.Z(f7, f7, f7, f7), 0.0f, 0.0f, R.f.b(872200912, new C0330y3(s3, j4Var, aVar, bVar, (d.i) obj4, (d.i) obj3), c0127p), c0127p, 197046, 24);
                    c0127p.q(true);
                }
                return yVar;
            default:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                    return yVar;
                }
                List listU = p067r2.m.u(new p064q2.o(TtmlNode.TEXT_EMPHASIS_AUTO, "Automatic", "Adapts to the display, Battery Saver and thermal state automatically."), new p064q2.o("balanced", "Balanced", "Full glass styling with a moderate render cost."), new p064q2.o("high", "High performance", "Full glass effects and requests the highest supported refresh rate up to 120 Hz."), new p064q2.o("battery", "Battery saver", "Removes shadows, simplifies glass and caps the refresh request at 60 Hz. Audio is unaffected."));
                float f8 = 8;
                C0782f c0782fH = AbstractC0785i.h(f8);
                V.g gVar = V.b.f3673p;
                C0798w c0798wA2 = AbstractC0796u.a(c0782fH, gVar, c0127p2, 6);
                int i5 = c0127p2.f2059P;
                InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                V.q qVarD2 = V.a.d(c0127p2, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i2 = C0811j.f11347b;
                c0127p2.Z();
                if (c0127p2.f2058O) {
                    c0127p2.m(c0810i2);
                } else {
                    c0127p2.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p2, c0798wA2);
                C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N2);
                C0809h c0809h2 = C0811j.f11352g;
                if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                    p046m0.a.h(i5, c0127p2, i5, c0809h2);
                }
                C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                c0127p2.V(261253026);
                Iterator it = p067r2.l.C(2, listU).iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    V.h hVar = V.b.f3671n;
                    W1.a aVar2 = p4.f4123e;
                    I0.E e4 = AbstractC0514p.f7286a;
                    W1.b bVar2 = p4.f4125g;
                    p064q2.y yVar2 = yVar;
                    Object obj5 = obj3;
                    long j6 = aVar2.f5177f;
                    boolean z4 = aVar2.f5172a;
                    long j7 = aVar2.f5179h;
                    if (!zHasNext) {
                        V.n nVar2 = nVar;
                        V.g gVar2 = gVar;
                        c0127p2.q(false);
                        c0127p2.q(true);
                        float f9 = 4;
                        float f10 = 18;
                        V.q qVarN = G2.a.n(B.j.e(nVar2, f9, c0127p2, nVar2, 1.0f), p086x.e.a(f10));
                        if (z4) {
                            j4 = C0518u.f7295d;
                            f4 = 0.04f;
                        } else {
                            j4 = C0518u.f7295d;
                            f4 = 0.45f;
                        }
                        V.q qVarN2 = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, C0518u.c(f4, j4), e4), 1, j6, p086x.e.a(f10)), 12);
                        C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.h(f9), gVar2, c0127p2, 6);
                        int i6 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                        V.q qVarD3 = V.a.d(c0127p2, qVarN2);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i3 = C0811j.f11347b;
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i3);
                        } else {
                            c0127p2.i0();
                        }
                        C0809h c0809h3 = C0811j.f11351f;
                        C0103d.V(c0809h3, c0127p2, c0798wA3);
                        C0809h c0809h4 = C0811j.f11350e;
                        C0103d.V(c0809h4, c0127p2, interfaceC0124n0N3);
                        C0809h c0809h5 = C0811j.f11352g;
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                            p046m0.a.h(i6, c0127p2, i6, c0809h5);
                        }
                        C0809h c0809h6 = C0811j.f11349d;
                        C0103d.V(c0809h6, c0127p2, qVarD3);
                        float f11 = 6;
                        p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(f11), hVar, c0127p2, 54);
                        int i7 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                        V.q qVarD4 = V.a.d(c0127p2, nVar2);
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i3);
                        } else {
                            c0127p2.i0();
                        }
                        C0103d.V(c0809h3, c0127p2, e0VarB);
                        C0103d.V(c0809h4, c0127p2, interfaceC0124n0N4);
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i7))) {
                            p046m0.a.h(i7, c0127p2, i7, c0809h5);
                        }
                        C0103d.V(c0809h6, c0127p2, qVarD4);
                        V.q qVarN3 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar2, f11), p086x.e.f12236a);
                        j4 j4Var2 = this.f4126h;
                        AbstractC0790n.a(androidx.compose.foundation.a.b(qVarN3, j4Var2.f4695V.f3589b == U1.o.HIGH ? aVar2.f5182k : j7, e4), c0127p2, 0);
                        U1.n nVar3 = j4Var2.f4695V;
                        G.M.b("Now: " + nVar3.f3589b.f3597d + " · target " + nVar3.f3590c + " Hz", null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p2, 0, 0, 65530);
                        c0127p2.q(true);
                        G.M.b(nVar3.f3592e, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 0, 0, 65530);
                        String strConcat = p067r2.l.M(nVar3.f3591d.f3542c, "/", null, null, new C0082c(3), 30).concat(" Hz");
                        String str = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(nVar3.f3591d.f3540a)}, 1));
                        U1.i iVar = U1.l.Companion;
                        int i8 = nVar3.f3591d.f3543d;
                        iVar.getClass();
                        String strA = U1.i.a(i8);
                        String str2 = nVar3.f3591d.f3544e ? "on" : "off";
                        StringBuilder sbQ = B.j.q("Display: ", strConcat, " (now ", str, " Hz) · Thermal: ");
                        sbQ.append(strA);
                        sbQ.append(" · Power save: ");
                        sbQ.append(str2);
                        G.M.b(sbQ.toString(), null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 0, 0, 65530);
                        List list = g4.f4618a;
                        InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) obj5;
                        if (((U1.c) interfaceC0102c0.getValue()).f3550a > 0) {
                            String str3 = ((U1.c) interfaceC0102c0.getValue()).f3558i.f3549d;
                            String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((U1.c) interfaceC0102c0.getValue()).f3553d)}, 1));
                            String str5 = String.format("%.0f", Arrays.copyOf(new Object[]{Float.valueOf(((U1.c) interfaceC0102c0.getValue()).f3556g)}, 1));
                            long j8 = ((U1.c) interfaceC0102c0.getValue()).f3551b;
                            long j9 = ((U1.c) interfaceC0102c0.getValue()).f3550a;
                            U1.c cVar = (U1.c) interfaceC0102c0.getValue();
                            long j10 = cVar.f3550a;
                            String str6 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j10 > 0 ? (cVar.f3551b * 100.0f) / j10 : 0.0f)}, 1));
                            String str7 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((U1.c) interfaceC0102c0.getValue()).f3554e)}, 1));
                            String str8 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(((U1.c) interfaceC0102c0.getValue()).f3555f)}, 1));
                            StringBuilder sbQ2 = B.j.q("Measured window (", str3, "): ", str4, " fps against a ");
                            sbQ2.append(str5);
                            sbQ2.append(" Hz budget · ");
                            sbQ2.append(j8);
                            sbQ2.append("/");
                            sbQ2.append(j9);
                            sbQ2.append(" frames over 1.15× budget (");
                            p046m0.a.l(sbQ2, str6, "%) · p95 ", str7, " ms · worst ");
                            strN = B.j.n(sbQ2, str8, " ms");
                        } else {
                            strN = "Measured frame timing: waiting for the first real frames from the Activity window…";
                        }
                        G.M.b(strN, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 0, 0, 65530);
                        c0127p2.q(true);
                        return yVar2;
                    }
                    List list2 = (List) it.next();
                    Iterator it2 = it;
                    V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    float f12 = f8;
                    W1.b bVar3 = bVar2;
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f8), V.b.f3670m, c0127p2, 6);
                    int i9 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p2.n();
                    V.q qVarD5 = V.a.d(c0127p2, qVarH2);
                    InterfaceC0812k.f11355c.getClass();
                    V.n nVar4 = nVar;
                    C0810i c0810i4 = C0811j.f11347b;
                    c0127p2.Z();
                    V.h hVar2 = hVar;
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i4);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, e0VarB2);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N5);
                    C0809h c0809h7 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p2, i9, c0809h7);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD5);
                    c0127p2.V(198873429);
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        p064q2.o oVar = (p064q2.o) it3.next();
                        String str9 = (String) oVar.f10138d;
                        String str10 = (String) oVar.f10139e;
                        String str11 = (String) oVar.f10140f;
                        boolean zA = E2.l.a(((Settings) obj4).getQuality(), str9);
                        Iterator it4 = it3;
                        Object obj6 = obj4;
                        float f13 = 18;
                        V.q qVarN4 = G2.a.n(p072t.g0.f10851b.g(1.0f, true), p086x.e.a(f13));
                        List list3 = list2;
                        if (zA) {
                            jC = aVar2.f5181j;
                        } else {
                            if (z4) {
                                j5 = C0518u.f7295d;
                                f5 = 0.05f;
                            } else {
                                j5 = C0518u.f7295d;
                                f5 = 0.52f;
                            }
                            jC = C0518u.c(f5, j5);
                        }
                        V.q qVarD6 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN4, jC, e4), 1, zA ? C0518u.c(0.45f, j7) : j6, p086x.e.a(f13));
                        c0127p2.V(-1869887812);
                        S2 s4 = p4.f4124f;
                        boolean zI = c0127p2.i(s4) | c0127p2.g(str9);
                        Object objL = c0127p2.L();
                        if (zI || objL == C0119l.f2024a) {
                            objL = new P1(s4, str9, 2);
                            c0127p2.f0(objL);
                        }
                        c0127p2.q(false);
                        V.q qVarN5 = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.f(qVarD6, false, null, null, (D2.a) objL, 7), 12);
                        C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar, c0127p2, 0);
                        int i10 = c0127p2.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N6 = c0127p2.n();
                        V.q qVarD7 = V.a.d(c0127p2, qVarN5);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i5 = C0811j.f11347b;
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i5);
                        } else {
                            c0127p2.i0();
                        }
                        C0809h c0809h8 = C0811j.f11351f;
                        C0103d.V(c0809h8, c0127p2, c0798wA4);
                        C0809h c0809h9 = C0811j.f11350e;
                        C0103d.V(c0809h9, c0127p2, interfaceC0124n0N6);
                        C0809h c0809h10 = C0811j.f11352g;
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i10))) {
                            p046m0.a.h(i10, c0127p2, i10, c0809h10);
                        }
                        C0809h c0809h11 = C0811j.f11349d;
                        C0103d.V(c0809h11, c0127p2, qVarD7);
                        V.h hVar3 = hVar2;
                        p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(6), hVar3, c0127p2, 54);
                        int i11 = c0127p2.f2059P;
                        I0.E e5 = e4;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p2.n();
                        V.n nVar5 = nVar4;
                        V.q qVarD8 = V.a.d(c0127p2, nVar5);
                        c0127p2.Z();
                        V.g gVar3 = gVar;
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i5);
                        } else {
                            c0127p2.i0();
                        }
                        C0103d.V(c0809h8, c0127p2, e0VarB3);
                        C0103d.V(c0809h9, c0127p2, interfaceC0124n0N7);
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i11))) {
                            p046m0.a.h(i11, c0127p2, i11, c0809h10);
                        }
                        C0103d.V(c0809h11, c0127p2, qVarD8);
                        W1.b bVar4 = bVar3;
                        boolean z5 = z4;
                        G.M.b(str10, p072t.g0.f10851b.g(1.0f, true), zA ? j7 : aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar4.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p2, 0, 0, 65528);
                        c0127p2.V(-772523989);
                        if (zA) {
                            AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar5, 15), aVar2.f5179h, c0127p2, 432);
                        }
                        c0127p2.q(false);
                        c0127p2.q(true);
                        AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar5, 4));
                        G.M.b(str11, null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar4.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, p3.l.M(16), null, null, 16646141), c0127p2, 0, 0, 65530);
                        c0127p2.q(true);
                        nVar4 = nVar5;
                        hVar2 = hVar3;
                        e4 = e5;
                        gVar = gVar3;
                        z4 = z5;
                        it3 = it4;
                        obj4 = obj6;
                        list2 = list3;
                        p4 = this;
                        bVar3 = bVar4;
                        j7 = j7;
                    }
                    Object obj7 = obj4;
                    V.g gVar4 = gVar;
                    V.n nVar6 = nVar4;
                    c0127p2.q(false);
                    c0127p2.V(198927363);
                    if (list2.size() == 1) {
                        AbstractC0778b.b(c0127p2, p072t.g0.f10851b.g(1.0f, true));
                    }
                    c0127p2.q(false);
                    c0127p2.q(true);
                    gVar = gVar4;
                    yVar = yVar2;
                    obj3 = obj5;
                    it = it2;
                    f8 = f12;
                    obj4 = obj7;
                    nVar = nVar6;
                    p4 = this;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public P3(W1.a aVar, Settings settings, S2 s3, W1.b bVar, j4 j4Var, InterfaceC0102c0 interfaceC0102c0) {
        this.f4123e = aVar;
        this.f4127i = settings;
        this.f4124f = s3;
        this.f4125g = bVar;
        this.f4126h = j4Var;
        this.f4128j = interfaceC0102c0;
    }
}
