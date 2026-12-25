package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.Track;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0620e;
import p031i0.C0621f;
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

/* JADX INFO: renamed from: V1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0282p implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4831h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0282p(Q3 q4, W1.b bVar, W1.a aVar, S2 s3) {
        this.f4827d = 3;
        this.f4830g = q4;
        this.f4829f = bVar;
        this.f4828e = aVar;
        this.f4831h = s3;
    }

    private final Object d(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.h hVar = V.b.f3671n;
            C0782f c0782fH = AbstractC0785i.h(12);
            V.n nVar = V.n.f3688a;
            p072t.e0 e0VarB = p072t.d0.b(c0782fH, hVar, c0127p, 54);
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
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, e0VarB);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p, i4, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 38), p086x.e.f12236a);
            W1.a aVar = (W1.a) this.f4828e;
            V.q qVarB = androidx.compose.foundation.a.b(qVarN, aVar.f5181j, AbstractC0514p.f7286a);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, qVarB);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p, i5, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 18), aVar.f5179h, c0127p, 432);
            c0127p.q(true);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            W1.b bVar = (W1.b) this.f4829f;
            G.M.b((String) this.f4831h, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 3));
            G.M.b((String) this.f4830g, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 0, 0, 65530);
            c0127p.q(true);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$FlowRow", (p072t.P) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            for (String str : ((j4) this.f4830g).f4699d.getRecentSearches()) {
                C0621f c0621fB = p000a.a.f5546f;
                if (c0621fB == null) {
                    C0620e c0620e = new C0620e("Rounded.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i4 = p031i0.G.f8411a;
                    p009c0.S s3 = new p009c0.S(C0518u.f7293b);
                    E2.z zVarD = B.j.d(13.26f, 3.0f);
                    zVarD.g(8.17f, 2.86f, 4.0f, 6.95f, 4.0f, 12.0f);
                    zVarD.k(2.21f, 12.0f);
                    zVarD.h(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
                    zVarD.l(2.79f, 2.8f);
                    zVarD.h(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
                    zVarD.l(2.79f, -2.8f);
                    zVarD.h(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
                    zVarD.k(6.0f, 12.0f);
                    zVarD.h(0.0f, -3.9f, 3.18f, -7.05f, 7.1f, -7.0f);
                    zVarD.h(3.72f, 0.05f, 6.85f, 3.18f, 6.9f, 6.9f);
                    zVarD.h(0.05f, 3.91f, -3.1f, 7.1f, -7.0f, 7.1f);
                    zVarD.h(-1.61f, 0.0f, -3.1f, -0.55f, -4.28f, -1.48f);
                    zVarD.h(-0.4f, -0.31f, -0.96f, -0.28f, -1.32f, 0.08f);
                    zVarD.h(-0.42f, 0.42f, -0.39f, 1.13f, 0.08f, 1.49f);
                    zVarD.g(9.0f, 20.29f, 10.91f, 21.0f, 13.0f, 21.0f);
                    zVarD.h(5.05f, 0.0f, 9.14f, -4.17f, 9.0f, -9.26f);
                    zVarD.h(-0.13f, -4.69f, -4.05f, -8.61f, -8.74f, -8.74f);
                    zVarD.f();
                    zVarD.m(12.75f, 8.0f);
                    zVarD.h(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
                    zVarD.r(3.68f);
                    zVarD.h(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
                    zVarD.l(3.12f, 1.85f);
                    zVarD.h(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
                    zVarD.h(0.21f, -0.36f, 0.09f, -0.82f, -0.26f, -1.03f);
                    zVarD.l(-2.88f, -1.71f);
                    zVarD.r(-3.4f);
                    zVarD.h(0.0f, -0.4f, -0.34f, -0.74f, -0.75f, -0.74f);
                    zVarD.f();
                    C0620e.a(c0620e, zVarD.f883d, s3);
                    c0621fB = c0620e.b();
                    p000a.a.f5546f = c0621fB;
                }
                C0621f c0621f = c0621fB;
                c0127p.V(-1924902825);
                S2 s4 = (S2) this.f4831h;
                boolean zI = c0127p.i(s4);
                p001a0.h hVar = (p001a0.h) this.f4828e;
                boolean zI2 = zI | c0127p.i(hVar) | c0127p.g(str);
                Object objL = c0127p.L();
                if (zI2 || objL == C0119l.f2024a) {
                    T3 t4 = new T3(str, s4, hVar, (InterfaceC0102c0) this.f4829f, 1);
                    c0127p.f0(t4);
                    objL = t4;
                }
                c0127p.q(false);
                V3.e(c0621f, str, (D2.a) objL, c0127p, 0);
            }
        }
        return p064q2.y.f10150a;
    }

    /* JADX WARN: Type inference failed for: r2v133, types: [java.lang.Object, java.util.Map] */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        int i4;
        W1.a aVar;
        long j4;
        long j5;
        float f4;
        long jC;
        long jC2;
        long jD;
        float f5;
        switch (this.f4827d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
                    int i5 = c0127p.f2059P;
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
                    C0809h c0809h = C0811j.f11351f;
                    C0103d.V(c0809h, c0127p, c0798wA);
                    C0809h c0809h2 = C0811j.f11350e;
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
                    C0809h c0809h3 = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p, i5, c0809h3);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p, qVarD);
                    float f6 = 10;
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(f6), V.b.f3671n, c0127p, 54);
                    int i6 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h, c0127p, e0VarB);
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p, i6, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD2);
                    V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 34), p086x.e.f12236a);
                    W1.a aVar2 = (W1.a) this.f4828e;
                    long j6 = aVar2.f5181j;
                    I0.E e4 = AbstractC0514p.f7286a;
                    V.q qVarB = androidx.compose.foundation.a.b(qVarN, j6, e4);
                    V.i iVar = V.b.f3665h;
                    p069s0.H hE = AbstractC0790n.e(iVar, false);
                    int i7 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    V.q qVarD3 = V.a.d(c0127p, qVarB);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h, c0127p, hE);
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p, i7, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD3);
                    Q0 q4 = (Q0) this.f4830g;
                    AbstractC0078n.a(q4.f4141c, null, androidx.compose.foundation.layout.a.t(nVar, 17), aVar2.f5179h, c0127p, 432);
                    c0127p.q(true);
                    W1.b bVar = (W1.b) this.f4829f;
                    V.i iVar2 = iVar;
                    I0.E e5 = e4;
                    G.M.b(q4.f4140b, p072t.g0.f10851b.g(1.0f, true), aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5202i, 0L, p3.l.M(18), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65528);
                    W1.a aVar3 = aVar2;
                    W1.b bVar2 = bVar;
                    G.M.b(B.j.k("GUIDE ", N2.o.L0(2, String.valueOf(AbstractC0287q.f4856a.indexOf(q4) + 1)), "/08"), null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(8.5d), null, null, null, p3.l.L(0.8d), 0L, null, null, 16777085), c0127p, 0, 0, 65530);
                    C0127p c0127p2 = c0127p;
                    c0127p2.q(true);
                    float f7 = f6;
                    V.n nVar2 = nVar;
                    AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, f7));
                    c0127p2.V(-451412913);
                    Iterator it = q4.f4142d.iterator();
                    int i8 = 0;
                    while (true) {
                        int i9 = 20;
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i10 = i8 + 1;
                            if (i8 < 0) {
                                p067r2.m.x();
                                throw null;
                            }
                            String str = (String) next;
                            c0127p2.V(-451411757);
                            if (i8 > 0) {
                                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar2, 8));
                            }
                            c0127p2.q(false);
                            W1.b bVar3 = bVar2;
                            W1.a aVar4 = aVar3;
                            C0127p c0127p3 = c0127p2;
                            G.M.b(str, null, aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar3.f5204k, 0L, p3.l.M(13), null, null, null, 0L, p3.l.M(20), null, null, 16646141), c0127p3, 0, 0, 65530);
                            c0127p2 = c0127p3;
                            i8 = i10;
                            aVar3 = aVar4;
                            bVar2 = bVar3;
                            f7 = f7;
                            nVar2 = nVar2;
                        } else {
                            float f8 = f7;
                            V.n nVar3 = nVar2;
                            W1.a aVar5 = aVar3;
                            W1.b bVar4 = bVar2;
                            boolean z3 = false;
                            c0127p2.q(false);
                            c0127p2.V(-451405579);
                            List list = q4.f4143e;
                            if (!list.isEmpty()) {
                                V.n nVar4 = nVar3;
                                AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar4, f8));
                                int i11 = 0;
                                for (Object obj4 : list) {
                                    int i12 = i11 + 1;
                                    if (i11 < 0) {
                                        p067r2.m.x();
                                        throw null;
                                    }
                                    String str2 = (String) obj4;
                                    V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(nVar4, 1.0f), 0.0f, 3, 1);
                                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p2, 48);
                                    int i13 = c0127p2.f2059P;
                                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
                                    V.q qVarD4 = V.a.d(c0127p2, qVarP);
                                    InterfaceC0812k.f11355c.getClass();
                                    C0810i c0810i2 = C0811j.f11347b;
                                    c0127p2.Z();
                                    if (c0127p2.f2058O) {
                                        c0127p2.m(c0810i2);
                                    } else {
                                        c0127p2.i0();
                                    }
                                    C0809h c0809h5 = C0811j.f11351f;
                                    C0103d.V(c0809h5, c0127p2, e0VarB2);
                                    C0809h c0809h6 = C0811j.f11350e;
                                    C0103d.V(c0809h6, c0127p2, interfaceC0124n0N4);
                                    C0809h c0809h7 = C0811j.f11352g;
                                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i13))) {
                                        p046m0.a.h(i13, c0127p2, i13, c0809h7);
                                    }
                                    C0809h c0809h8 = C0811j.f11349d;
                                    C0103d.V(c0809h8, c0127p2, qVarD4);
                                    W1.a aVar6 = aVar5;
                                    I0.E e6 = e5;
                                    V.q qVarB2 = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar4, i9), p086x.e.f12236a), aVar6.f5181j, e6);
                                    V.i iVar3 = iVar2;
                                    p069s0.H hE2 = AbstractC0790n.e(iVar3, z3);
                                    int i14 = c0127p2.f2059P;
                                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p2.n();
                                    V.q qVarD5 = V.a.d(c0127p2, qVarB2);
                                    c0127p2.Z();
                                    if (c0127p2.f2058O) {
                                        c0127p2.m(c0810i2);
                                    } else {
                                        c0127p2.i0();
                                    }
                                    C0103d.V(c0809h5, c0127p2, hE2);
                                    C0103d.V(c0809h6, c0127p2, interfaceC0124n0N5);
                                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i14))) {
                                        p046m0.a.h(i14, c0127p2, i14, c0809h7);
                                    }
                                    C0103d.V(c0809h8, c0127p2, qVarD5);
                                    W1.b bVar5 = bVar4;
                                    V.n nVar5 = nVar4;
                                    C0127p c0127p4 = c0127p2;
                                    G.M.b(String.valueOf(i12), null, aVar6.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar5.f5198e, 0L, p3.l.M(9), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 0, 65530);
                                    c0127p4.q(true);
                                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.x(nVar5, 9));
                                    G.M.b(str2, p072t.g0.f10851b.g(1.0f, true), aVar6.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar5.f5204k, 0L, p3.l.M(13), null, null, null, 0L, p3.l.M(19), null, null, 16646141), c0127p4, 0, 0, 65528);
                                    c0127p2 = c0127p4;
                                    c0127p2.q(true);
                                    i11 = i12;
                                    e5 = e6;
                                    iVar2 = iVar3;
                                    i9 = 20;
                                    aVar5 = aVar6;
                                    bVar4 = bVar5;
                                    nVar4 = nVar5;
                                    z3 = false;
                                }
                            }
                            boolean z4 = z3;
                            c0127p2.q(z4);
                            String str3 = (String) this.f4831h;
                            if (str3.length() > 0) {
                                String lowerCase = q4.f4140b.toLowerCase(Locale.ROOT);
                                E2.l.d("toLowerCase(...)", lowerCase);
                                N2.o.v0(lowerCase, str3, z4);
                            }
                            c0127p2.q(true);
                        }
                    }
                }
                return p064q2.y.f10150a;
            case 1:
                C0127p c0127p5 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    V.n nVar6 = V.n.f3688a;
                    float f9 = 1.0f;
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar6, 1.0f);
                    p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p5, 48);
                    int i15 = c0127p5.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p5.n();
                    V.q qVarD6 = V.a.d(c0127p5, qVarH);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i3 = C0811j.f11347b;
                    c0127p5.Z();
                    if (c0127p5.f2058O) {
                        c0127p5.m(c0810i3);
                    } else {
                        c0127p5.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p5, e0VarB3);
                    C0103d.V(C0811j.f11350e, c0127p5, interfaceC0124n0N6);
                    C0809h c0809h9 = C0811j.f11352g;
                    if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i15))) {
                        p046m0.a.h(i15, c0127p5, i15, c0809h9);
                    }
                    C0103d.V(C0811j.f11349d, c0127p5, qVarD6);
                    c0127p5.V(-802441322);
                    for (T2 t4 : T2.f4276j) {
                        boolean z5 = ((T2) this.f4830g) == t4;
                        V.q qVarN2 = G2.a.n(p072t.g0.f10851b.g(f9, true), p086x.e.f12236a);
                        W1.a aVar7 = (W1.a) this.f4828e;
                        V.q qVarB3 = androidx.compose.foundation.a.b(qVarN2, z5 ? aVar7.f5173b : C0518u.f7298g, AbstractC0514p.f7286a);
                        c0127p5.V(-1702942570);
                        S2 s3 = (S2) this.f4831h;
                        boolean zI = c0127p5.i(s3) | c0127p5.g(t4);
                        Object objL = c0127p5.L();
                        if (zI || objL == C0119l.f2024a) {
                            objL = new C0331z(s3, t4, 1);
                            c0127p5.f0(objL);
                        }
                        c0127p5.q(false);
                        V.q qVarP2 = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(qVarB3, false, null, null, (D2.a) objL, 7), 0.0f, 7, 1);
                        C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.h(2), V.b.f3674q, c0127p5, 54);
                        int i16 = c0127p5.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N7 = c0127p5.n();
                        V.q qVarD7 = V.a.d(c0127p5, qVarP2);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i4 = C0811j.f11347b;
                        c0127p5.Z();
                        if (c0127p5.f2058O) {
                            c0127p5.m(c0810i4);
                        } else {
                            c0127p5.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p5, c0798wA2);
                        C0103d.V(C0811j.f11350e, c0127p5, interfaceC0124n0N7);
                        C0809h c0809h10 = C0811j.f11352g;
                        if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i16))) {
                            p046m0.a.h(i16, c0127p5, i16, c0809h10);
                        }
                        C0103d.V(C0811j.f11349d, c0127p5, qVarD7);
                        C0621f c0621fV = android.support.v4.media.session.b.V(t4);
                        long jD2 = (z5 && aVar7.f5172a) ? AbstractC0514p.d(4279505942L) : z5 ? C0518u.f7295d : aVar7.f5174c;
                        V.q qVarT = androidx.compose.foundation.layout.a.t(nVar6, 19);
                        String str4 = t4.f4277d;
                        AbstractC0078n.a(c0621fV, str4, qVarT, jD2, c0127p5, RendererCapabilities.DECODER_SUPPORT_MASK);
                        D0.J jB = D0.J.b(((W1.b) this.f4829f).f5204k, 0L, p3.l.M(10), z5 ? I0.y.f1774j : I0.y.f1773i, null, null, 0L, 0L, null, null, 16777209);
                        C0127p c0127p6 = c0127p5;
                        G.M.b(str4, null, (z5 && aVar7.f5172a) ? AbstractC0514p.d(4279505942L) : z5 ? C0518u.f7295d : aVar7.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB, c0127p6, 0, 3072, 57338);
                        c0127p6.q(true);
                        c0127p5 = c0127p6;
                        f9 = f9;
                    }
                    C0127p c0127p7 = c0127p5;
                    c0127p7.q(false);
                    c0127p7.q(true);
                }
                return p064q2.y.f10150a;
            case 2:
                C0127p c0127p8 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p8.C()) {
                    c0127p8.Q();
                } else {
                    V.h hVar = V.b.f3671n;
                    V.n nVar7 = V.n.f3688a;
                    p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p8, 48);
                    int i17 = c0127p8.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p8.n();
                    V.q qVarD8 = V.a.d(c0127p8, nVar7);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i5 = C0811j.f11347b;
                    c0127p8.Z();
                    if (c0127p8.f2058O) {
                        c0127p8.m(c0810i5);
                    } else {
                        c0127p8.i0();
                    }
                    C0809h c0809h11 = C0811j.f11351f;
                    C0103d.V(c0809h11, c0127p8, e0VarB4);
                    C0809h c0809h12 = C0811j.f11350e;
                    C0103d.V(c0809h12, c0127p8, interfaceC0124n0N8);
                    C0809h c0809h13 = C0811j.f11352g;
                    if (c0127p8.f2058O || !E2.l.a(c0127p8.L(), Integer.valueOf(i17))) {
                        p046m0.a.h(i17, c0127p8, i17, c0809h13);
                    }
                    C0809h c0809h14 = C0811j.f11349d;
                    C0103d.V(c0809h14, c0127p8, qVarD8);
                    Boolean bool = Boolean.TRUE;
                    Boolean bool2 = (Boolean) this.f4830g;
                    boolean zA = E2.l.a(bool2, bool);
                    W1.a aVar8 = (W1.a) this.f4828e;
                    if (zA) {
                        c0127p8.V(1359465764);
                        i4 = 0;
                        C0.o(aVar8.f5182k, 0.0f, c0127p8, 0, 2);
                        c0127p8.q(false);
                        aVar = aVar8;
                    } else {
                        i4 = 0;
                        c0127p8.V(1359520789);
                        V.q qVarN3 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar7, 7), p086x.e.f12236a);
                        if (E2.l.a(bool2, Boolean.FALSE)) {
                            aVar = aVar8;
                            j4 = aVar.f5183l;
                        } else {
                            aVar = aVar8;
                            j4 = aVar.f5175d;
                        }
                        AbstractC0790n.a(androidx.compose.foundation.a.b(qVarN3, j4, AbstractC0514p.f7286a), c0127p8, 0);
                        c0127p8.q(false);
                    }
                    AbstractC0778b.b(c0127p8, androidx.compose.foundation.layout.a.x(nVar7, 9));
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p8, i4);
                    int i18 = c0127p8.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p8.n();
                    V.q qVarD9 = V.a.d(c0127p8, qVarG);
                    c0127p8.Z();
                    if (c0127p8.f2058O) {
                        c0127p8.m(c0810i5);
                    } else {
                        c0127p8.i0();
                    }
                    C0103d.V(c0809h11, c0127p8, c0798wA3);
                    C0103d.V(c0809h12, c0127p8, interfaceC0124n0N9);
                    if (c0127p8.f2058O || !E2.l.a(c0127p8.L(), Integer.valueOf(i18))) {
                        p046m0.a.h(i18, c0127p8, i18, c0809h13);
                    }
                    C0103d.V(c0809h14, c0127p8, qVarD9);
                    String str5 = E2.l.a(bool2, bool) ? "Connected" : E2.l.a(bool2, Boolean.FALSE) ? "Offline" : "Checking…";
                    W1.b bVar6 = (W1.b) this.f4829f;
                    W1.a aVar9 = aVar;
                    G.M.b(str5, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(bVar6.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p8, 0, 3072, 57338);
                    G.M.b(E2.l.a(bool2, bool) ? "AR Stream · Live" : E2.l.a(bool2, Boolean.FALSE) ? "AR Stream · Unavailable" : "AR Stream", null, aVar9.f5175d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar6.f5204k, 0L, p3.l.L(10.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p8, 0, 3120, 55290);
                    c0127p8.q(true);
                    C0.g(((j4) this.f4831h).f4679F, null, aVar9.f5179h, 3, 2, 12, c0127p8, 224256, 2);
                    c0127p8.q(true);
                }
                return p064q2.y.f10150a;
            case 3:
                C0127p c0127p9 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue4 & 17) == 16 && c0127p9.C()) {
                    c0127p9.Q();
                } else {
                    V.q qVarH2 = androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f);
                    p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3671n, c0127p9, 54);
                    int i19 = c0127p9.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p9.n();
                    V.q qVarD10 = V.a.d(c0127p9, qVarH2);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i6 = C0811j.f11347b;
                    c0127p9.Z();
                    if (c0127p9.f2058O) {
                        c0127p9.m(c0810i6);
                    } else {
                        c0127p9.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p9, e0VarB5);
                    C0103d.V(C0811j.f11350e, c0127p9, interfaceC0124n0N10);
                    C0809h c0809h15 = C0811j.f11352g;
                    if (c0127p9.f2058O || !E2.l.a(c0127p9.L(), Integer.valueOf(i19))) {
                        p046m0.a.h(i19, c0127p9, i19, c0809h15);
                    }
                    C0103d.V(C0811j.f11349d, c0127p9, qVarD10);
                    String str6 = ((Q3) this.f4830g).f4152c;
                    if (str6 == null) {
                        str6 = "Could not load recommendations right now.";
                    }
                    G.M.b(str6, p072t.g0.f10851b.g(1.0f, true), ((W1.a) this.f4828e).f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((W1.b) this.f4829f).f5203j, c0127p9, 0, 0, 65528);
                    c0127p9.V(720884059);
                    S2 s4 = (S2) this.f4831h;
                    boolean zI2 = c0127p9.i(s4);
                    Object objL2 = c0127p9.L();
                    if (zI2 || objL2 == C0119l.f2024a) {
                        objL2 = new C0219c1(s4, 1);
                        c0127p9.f0(objL2);
                    }
                    c0127p9.q(false);
                    C0.t("Try again", (D2.a) objL2, null, null, null, false, c0127p9, 6, 60);
                    c0127p9.q(true);
                }
                return p064q2.y.f10150a;
            case 4:
                C0127p c0127p10 = (C0127p) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue5 & 17) == 16 && c0127p10.C()) {
                    c0127p10.Q();
                } else {
                    Iterator it2 = ((List) this.f4830g).iterator();
                    while (it2.hasNext()) {
                        B1.f((Track) it2.next(), (j4) this.f4831h, (S2) this.f4828e, (List) this.f4829f, c0127p10, Track.$stable | 576);
                    }
                }
                return p064q2.y.f10150a;
            case 5:
                C0127p c0127p11 = (C0127p) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue6 & 17) == 16 && c0127p11.C()) {
                    c0127p11.Q();
                } else {
                    C0782f c0782fH = AbstractC0785i.h(12);
                    V.n nVar8 = V.n.f3688a;
                    C0798w c0798wA4 = AbstractC0796u.a(c0782fH, V.b.f3673p, c0127p11, 6);
                    int i20 = c0127p11.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p11.n();
                    V.q qVarD11 = V.a.d(c0127p11, nVar8);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i7 = C0811j.f11347b;
                    c0127p11.Z();
                    if (c0127p11.f2058O) {
                        c0127p11.m(c0810i7);
                    } else {
                        c0127p11.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p11, c0798wA4);
                    C0103d.V(C0811j.f11350e, c0127p11, interfaceC0124n0N11);
                    C0809h c0809h16 = C0811j.f11352g;
                    if (c0127p11.f2058O || !E2.l.a(c0127p11.L(), Integer.valueOf(i20))) {
                        p046m0.a.h(i20, c0127p11, i20, c0809h16);
                    }
                    C0103d.V(C0811j.f11349d, c0127p11, qVarD11);
                    InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f4830g;
                    String str7 = (String) interfaceC0102c0.getValue();
                    c0127p11.V(-969161371);
                    boolean zG = c0127p11.g(interfaceC0102c0);
                    Object objL3 = c0127p11.L();
                    J.W w3 = C0119l.f2024a;
                    if (zG || objL3 == w3) {
                        objL3 = new C0262l(interfaceC0102c0, 4);
                        c0127p11.f0(objL3);
                    }
                    c0127p11.q(false);
                    p3.l.m("Display name", str7, (D2.c) objL3, "How your name appears on this device", null, false, 40, null, null, c0127p11, 1575942, 432);
                    InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) this.f4831h;
                    String str8 = (String) interfaceC0102c1.getValue();
                    c0127p11.V(-969152318);
                    boolean zG2 = c0127p11.g(interfaceC0102c1);
                    Object objL4 = c0127p11.L();
                    if (zG2 || objL4 == w3) {
                        objL4 = new C0262l(interfaceC0102c1, 5);
                        c0127p11.f0(objL4);
                    }
                    c0127p11.q(false);
                    p3.l.m("Username", str8, (D2.c) objL4, "e.g. nishant.music (unique on this device)", null, false, 20, "@", "Unique only among profiles saved on this device — it is not a global account handle.", c0127p11, 114822150, 48);
                    InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) this.f4828e;
                    String str9 = (String) interfaceC0102c2.getValue();
                    c0127p11.V(-969138422);
                    boolean zG3 = c0127p11.g(interfaceC0102c2);
                    Object objL5 = c0127p11.L();
                    if (zG3 || objL5 == w3) {
                        objL5 = new C0262l(interfaceC0102c2, 6);
                        c0127p11.f0(objL5);
                    }
                    c0127p11.q(false);
                    p3.l.m("Bio", str9, (D2.c) objL5, "A short line about your taste in music (optional)", null, false, ProfileKt.PROFILE_BIO_MAX, null, null, c0127p11, 1772550, 400);
                    InterfaceC0102c0 interfaceC0102c3 = (InterfaceC0102c0) this.f4829f;
                    String str10 = (String) interfaceC0102c3.getValue();
                    c0127p11.V(-969131852);
                    boolean zG4 = c0127p11.g(interfaceC0102c3);
                    Object objL6 = c0127p11.L();
                    if (zG4 || objL6 == w3) {
                        objL6 = new C0262l(interfaceC0102c3, 7);
                        c0127p11.f0(objL6);
                    }
                    c0127p11.q(false);
                    p3.l.m("Location", str10, (D2.c) objL6, "Optional — e.g. a city or region", null, false, 40, null, null, c0127p11, 1575942, 432);
                    c0127p11.q(true);
                }
                return p064q2.y.f10150a;
            case 6:
                return d(obj, obj2, obj3);
            case 7:
                return e(obj, obj2, obj3);
            default:
                C0127p c0127p12 = (C0127p) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue7 & 17) == 16 && c0127p12.C()) {
                    c0127p12.Q();
                } else {
                    for (p064q2.i iVar4 : V3.f4328b) {
                        String str11 = (String) iVar4.f10128d;
                        String str12 = (String) iVar4.f10129e;
                        InterfaceC0102c0 interfaceC0102c4 = (InterfaceC0102c0) this.f4830g;
                        boolean zA2 = E2.l.a((String) interfaceC0102c4.getValue(), str11);
                        V.n nVar9 = V.n.f3688a;
                        p086x.d dVar = p086x.e.f12236a;
                        V.q qVarN4 = G2.a.n(nVar9, dVar);
                        W1.a aVar10 = (W1.a) this.f4828e;
                        boolean z6 = aVar10.f5172a;
                        if (zA2) {
                            jC = aVar10.f5173b;
                        } else {
                            if (z6) {
                                j5 = C0518u.f7295d;
                                f4 = 0.07f;
                            } else {
                                j5 = C0518u.f7295d;
                                f4 = 0.6f;
                            }
                            jC = C0518u.c(f4, j5);
                        }
                        V.q qVarD12 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN4, jC, AbstractC0514p.f7286a), 1, zA2 ? C0518u.f7298g : aVar10.f5177f, dVar);
                        c0127p12.V(-1924811787);
                        boolean zG5 = c0127p12.g(str11);
                        Object objL7 = c0127p12.L();
                        if (zG5 || objL7 == C0119l.f2024a) {
                            objL7 = new C0325x3(str11, interfaceC0102c4, 2);
                            c0127p12.f0(objL7);
                        }
                        c0127p12.q(false);
                        V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD12, false, null, null, (D2.a) objL7, 7), 14, 8);
                        p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.h(6), V.b.f3671n, c0127p12, 54);
                        int i21 = c0127p12.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N12 = c0127p12.n();
                        V.q qVarD13 = V.a.d(c0127p12, qVarO);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i8 = C0811j.f11347b;
                        c0127p12.Z();
                        if (c0127p12.f2058O) {
                            c0127p12.m(c0810i8);
                        } else {
                            c0127p12.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p12, e0VarB6);
                        C0103d.V(C0811j.f11350e, c0127p12, interfaceC0124n0N12);
                        C0809h c0809h17 = C0811j.f11352g;
                        if (c0127p12.f2058O || !E2.l.a(c0127p12.L(), Integer.valueOf(i21))) {
                            p046m0.a.h(i21, c0127p12, i21, c0809h17);
                        }
                        C0103d.V(C0811j.f11349d, c0127p12, qVarD13);
                        W1.b bVar7 = (W1.b) this.f4829f;
                        D0.J jB2 = D0.J.b(bVar7.f5205l, 0L, p3.l.M(12), null, null, null, 0L, 0L, null, null, 16777213);
                        C0127p c0127p13 = c0127p12;
                        G.M.b(str12, null, zA2 ? z6 ? AbstractC0514p.d(4279505942L) : C0518u.f7295d : aVar10.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p13, 0, 0, 65530);
                        String strValueOf = String.valueOf(this.f4831h.get(str11));
                        D0.J jB3 = D0.J.b(bVar7.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085);
                        if (zA2) {
                            if (z6) {
                                jD = AbstractC0514p.d(4279505942L);
                                f5 = 0.65f;
                            } else {
                                jD = C0518u.f7295d;
                                f5 = 0.7f;
                            }
                            jC2 = C0518u.c(f5, jD);
                        } else {
                            jC2 = aVar10.f5175d;
                        }
                        G.M.b(strValueOf, null, jC2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB3, c0127p13, 0, 0, 65530);
                        c0127p13.q(true);
                        c0127p12 = c0127p13;
                    }
                }
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0282p(W1.a aVar, InterfaceC0102c0 interfaceC0102c0, W1.b bVar, Map map) {
        this.f4827d = 8;
        this.f4828e = aVar;
        this.f4830g = interfaceC0102c0;
        this.f4829f = bVar;
        this.f4831h = map;
    }

    public C0282p(W1.a aVar, W1.b bVar, String str, String str2) {
        this.f4827d = 6;
        this.f4828e = aVar;
        this.f4829f = bVar;
        this.f4831h = str;
        this.f4830g = str2;
    }

    public /* synthetic */ C0282p(Object obj, W1.a aVar, Object obj2, W1.b bVar, int i4) {
        this.f4827d = i4;
        this.f4830g = obj;
        this.f4828e = aVar;
        this.f4831h = obj2;
        this.f4829f = bVar;
    }

    public /* synthetic */ C0282p(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f4827d = i4;
        this.f4830g = obj;
        this.f4831h = obj2;
        this.f4828e = obj3;
        this.f4829f = obj4;
    }
}
