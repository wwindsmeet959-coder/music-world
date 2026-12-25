package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0300s3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f4906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.b f4907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.a f4908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S2 f4909h;

    public /* synthetic */ C0300s3(j4 j4Var, W1.b bVar, W1.a aVar, S2 s3, int i4) {
        this.f4905d = i4;
        this.f4906e = j4Var;
        this.f4907f = bVar;
        this.f4908g = aVar;
        this.f4909h = s3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0451  */
    /* JADX WARN: Code duplicated, block: B:183:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:184:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:189:0x0814  */
    /* JADX WARN: Code duplicated, block: B:68:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x02df  */
    /* JADX WARN: Code duplicated, block: B:74:0x02e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0317  */
    /* JADX WARN: Code duplicated, block: B:80:0x031a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0383  */
    /* JADX WARN: Code duplicated, block: B:85:0x0388  */
    /* JADX WARN: Code duplicated, block: B:88:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:95:0x040e  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p;
        boolean z3;
        float f4;
        int i4;
        C0810i c0810i;
        C0810i c0810i2;
        C0809h c0809h;
        C0809h c0809h2;
        long j4;
        String str;
        long j5;
        C0810i c0810i3;
        String str2;
        int i5;
        S2 s3;
        boolean zI;
        Object objL;
        switch (this.f4905d) {
            case 0:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    C0779c c0779c = AbstractC0785i.f10861c;
                    V.g gVar = V.b.f3673p;
                    C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
                    int i6 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
                    V.q qVarD = V.a.d(c0127p2, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i4 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i4);
                    } else {
                        c0127p2.i0();
                    }
                    C0809h c0809h3 = C0811j.f11351f;
                    C0103d.V(c0809h3, c0127p2, c0798wA);
                    C0809h c0809h4 = C0811j.f11350e;
                    C0103d.V(c0809h4, c0127p2, interfaceC0124n0N);
                    C0809h c0809h5 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p2, i6, c0809h5);
                    }
                    C0809h c0809h6 = C0811j.f11349d;
                    C0103d.V(c0809h6, c0127p2, qVarD);
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    V.h hVar = V.b.f3671n;
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, hVar, c0127p2, 54);
                    int i7 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
                    V.q qVarD2 = V.a.d(c0127p2, qVarH);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i4);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h3, c0127p2, e0VarB);
                    C0103d.V(c0809h4, c0127p2, interfaceC0124n0N2);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p2, i7, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p2, qVarD2);
                    C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
                    int i8 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                    V.q qVarD3 = V.a.d(c0127p2, nVar);
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i4);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(c0809h3, c0127p2, c0798wA2);
                    C0103d.V(c0809h4, c0127p2, interfaceC0124n0N3);
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i8))) {
                        p046m0.a.h(i8, c0127p2, i8, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p2, qVarD3);
                    C0.i("Up next", null, null, c0127p2, 6, 6);
                    j4 j4Var = this.f4906e;
                    int size = j4Var.f4681H.size();
                    List list = j4Var.f4681H;
                    String str3 = list.size() == 1 ? "track" : "tracks";
                    int size2 = list.size();
                    int i9 = j4Var.f4682I;
                    int i10 = (size2 - i9) - 1;
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    W1.b bVar = this.f4907f;
                    D0.J j6 = bVar.f5204k;
                    W1.a aVar = this.f4908g;
                    List list2 = list;
                    V.h hVar2 = hVar;
                    V.g gVar2 = gVar;
                    j4 j4Var2 = j4Var;
                    G.M.b(size + " " + str3 + " · " + i10 + " up next", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j6, c0127p2, 0, 0, 65530);
                    C0127p c0127p3 = c0127p2;
                    c0127p3.q(true);
                    c0127p3.V(2059738670);
                    S2 s4 = this.f4909h;
                    boolean zI2 = c0127p3.i(s4);
                    Object objL2 = c0127p3.L();
                    J.W w3 = C0119l.f2024a;
                    if (zI2 || objL2 == w3) {
                        objL2 = new C0246h3(s4, 8);
                        c0127p3.f0(objL2);
                    }
                    boolean z4 = false;
                    c0127p3.q(false);
                    C0.t("View queue", (D2.a) objL2, null, null, null, false, c0127p3, 6, 60);
                    c0127p3.q(true);
                    float f5 = 6;
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f5));
                    List listU = p067r2.l.U(E1.b.h0(i9 + 1, list2.size()), 3);
                    ArrayList<Track> arrayList = new ArrayList();
                    Iterator it = listU.iterator();
                    while (it.hasNext()) {
                        List list3 = list2;
                        String str4 = (String) p067r2.l.J(((Number) it.next()).intValue(), list3);
                        j4 j4Var3 = j4Var2;
                        Track track = str4 != null ? (Track) j4Var3.f4700e.get(str4) : null;
                        if (track != null) {
                            arrayList.add(track);
                        }
                        j4Var2 = j4Var3;
                        list2 = list3;
                    }
                    List list4 = list2;
                    float f6 = 0.0f;
                    if (arrayList.isEmpty()) {
                        c0127p3.V(-1045696384);
                        G.M.b("End of queue — radio will keep it going when active.", androidx.compose.foundation.layout.a.p(nVar, 0.0f, 8, 1), aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p3, 54, 0, 65528);
                        c0127p3.q(false);
                        c0127p = c0127p3;
                        z3 = true;
                    } else {
                        V.n nVar2 = nVar;
                        W1.a aVar2 = aVar;
                        c0127p3.V(-1045453220);
                        for (Track track2 : arrayList) {
                            int iIndexOf = list4.indexOf(track2.getId());
                            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), p086x.e.a(14));
                            c0127p3.V(2059765038);
                            boolean zI3 = c0127p3.i(s4) | c0127p3.e(iIndexOf);
                            Object objL3 = c0127p3.L();
                            if (zI3 || objL3 == w3) {
                                objL3 = new C0256j3(s4, iIndexOf, 3);
                                c0127p3.f0(objL3);
                            }
                            c0127p3.q(z4);
                            V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.f(qVarN, false, null, null, (D2.a) objL3, 7), f6, f5, 1);
                            S2 s5 = s4;
                            V.h hVar3 = hVar2;
                            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, hVar3, c0127p3, 48);
                            int i11 = c0127p3.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N4 = c0127p3.n();
                            V.q qVarD4 = V.a.d(c0127p3, qVarP);
                            InterfaceC0812k.f11355c.getClass();
                            C0810i c0810i5 = C0811j.f11347b;
                            c0127p3.Z();
                            if (c0127p3.f2058O) {
                                c0127p3.m(c0810i5);
                            } else {
                                c0127p3.i0();
                            }
                            C0809h c0809h7 = C0811j.f11351f;
                            C0103d.V(c0809h7, c0127p3, e0VarB2);
                            C0809h c0809h8 = C0811j.f11350e;
                            C0103d.V(c0809h8, c0127p3, interfaceC0124n0N4);
                            C0809h c0809h9 = C0811j.f11352g;
                            if (c0127p3.f2058O) {
                                f4 = f5;
                            } else {
                                f4 = f5;
                                if (!E2.l.a(c0127p3.L(), Integer.valueOf(i11))) {
                                }
                                C0809h c0809h10 = C0811j.f11349d;
                                C0103d.V(c0809h10, c0127p3, qVarD4);
                                p046m0.d.r(track2, androidx.compose.foundation.layout.a.t(nVar2, 40), 11, c0127p3, 432);
                                AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.x(nVar2, 10));
                                V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                                V.n nVar3 = nVar2;
                                V.g gVar3 = gVar2;
                                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar3, c0127p3, 0);
                                i4 = c0127p3.f2059P;
                                List list5 = list4;
                                InterfaceC0124n0 interfaceC0124n0N5 = c0127p3.n();
                                V.q qVarD5 = V.a.d(c0127p3, qVarG);
                                c0127p3.Z();
                                J.W w4 = w3;
                                if (c0127p3.f2058O) {
                                    c0127p3.m(c0810i5);
                                } else {
                                    c0127p3.i0();
                                }
                                C0103d.V(c0809h7, c0127p3, c0798wA3);
                                C0103d.V(c0809h8, c0127p3, interfaceC0124n0N5);
                                if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i4))) {
                                    p046m0.a.h(i4, c0127p3, i4, c0809h9);
                                }
                                C0103d.V(c0809h10, c0127p3, qVarD5);
                                W1.a aVar3 = aVar2;
                                C0127p c0127p4 = c0127p3;
                                G.M.b(track2.getTitle(), null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p4, 0, 3120, 55290);
                                G.M.b(track2.getArtistLineDisplay(), null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 3120, 55290);
                                c0127p4.q(true);
                                G.M.b(ModelsKt.formatDuration(Integer.valueOf(track2.getDurationSec())), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 0, 65530);
                                c0127p4.q(true);
                                aVar2 = aVar3;
                                c0127p3 = c0127p4;
                                f6 = 0.0f;
                                list4 = list5;
                                w3 = w4;
                                hVar2 = hVar3;
                                s4 = s5;
                                nVar2 = nVar3;
                                gVar2 = gVar3;
                                f5 = f4;
                                z4 = false;
                            }
                            p046m0.a.h(i11, c0127p3, i11, c0809h9);
                            C0809h c0809h11 = C0811j.f11349d;
                            C0103d.V(c0809h11, c0127p3, qVarD4);
                            p046m0.d.r(track2, androidx.compose.foundation.layout.a.t(nVar2, 40), 11, c0127p3, 432);
                            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.x(nVar2, 10));
                            V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                            V.n nVar4 = nVar2;
                            V.g gVar4 = gVar2;
                            C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar4, c0127p3, 0);
                            i4 = c0127p3.f2059P;
                            List list6 = list4;
                            InterfaceC0124n0 interfaceC0124n0N6 = c0127p3.n();
                            V.q qVarD6 = V.a.d(c0127p3, qVarG2);
                            c0127p3.Z();
                            J.W w5 = w3;
                            if (c0127p3.f2058O) {
                                c0127p3.m(c0810i5);
                            } else {
                                c0127p3.i0();
                            }
                            C0103d.V(c0809h7, c0127p3, c0798wA4);
                            C0103d.V(c0809h8, c0127p3, interfaceC0124n0N6);
                            if (c0127p3.f2058O) {
                                p046m0.a.h(i4, c0127p3, i4, c0809h9);
                            } else {
                                p046m0.a.h(i4, c0127p3, i4, c0809h9);
                            }
                            C0103d.V(c0809h11, c0127p3, qVarD6);
                            W1.a aVar4 = aVar2;
                            C0127p c0127p5 = c0127p3;
                            G.M.b(track2.getTitle(), null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p5, 0, 3120, 55290);
                            G.M.b(track2.getArtistLineDisplay(), null, aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p5, 0, 3120, 55290);
                            c0127p5.q(true);
                            G.M.b(ModelsKt.formatDuration(Integer.valueOf(track2.getDurationSec())), null, aVar4.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p5, 0, 0, 65530);
                            c0127p5.q(true);
                            aVar2 = aVar4;
                            c0127p3 = c0127p5;
                            f6 = 0.0f;
                            list4 = list6;
                            w3 = w5;
                            hVar2 = hVar3;
                            s4 = s5;
                            nVar2 = nVar4;
                            gVar2 = gVar4;
                            f5 = f4;
                            z4 = false;
                        }
                        c0127p = c0127p3;
                        z3 = true;
                        c0127p.q(z4);
                    }
                    c0127p.q(z3);
                }
                break;
            default:
                C0127p c0127p6 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    V.n nVar5 = V.n.f3688a;
                    C0779c c0779c2 = AbstractC0785i.f10861c;
                    V.g gVar5 = V.b.f3673p;
                    C0798w c0798wA5 = AbstractC0796u.a(c0779c2, gVar5, c0127p6, 0);
                    int i12 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N7 = c0127p6.n();
                    V.q qVarD7 = V.a.d(c0127p6, nVar5);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i6 = C0811j.f11347b;
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i6);
                    } else {
                        c0127p6.i0();
                    }
                    C0809h c0809h12 = C0811j.f11351f;
                    C0103d.V(c0809h12, c0127p6, c0798wA5);
                    C0809h c0809h13 = C0811j.f11350e;
                    C0103d.V(c0809h13, c0127p6, interfaceC0124n0N7);
                    C0809h c0809h14 = C0811j.f11352g;
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i12))) {
                        p046m0.a.h(i12, c0127p6, i12, c0809h14);
                    }
                    C0809h c0809h15 = C0811j.f11349d;
                    C0103d.V(c0809h15, c0127p6, qVarD7);
                    V.h hVar4 = V.b.f3671n;
                    p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.f10859a, hVar4, c0127p6, 48);
                    int i13 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p6.n();
                    V.q qVarD8 = V.a.d(c0127p6, nVar5);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i6);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h12, c0127p6, e0VarB3);
                    C0103d.V(c0809h13, c0127p6, interfaceC0124n0N8);
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i13))) {
                        p046m0.a.h(i13, c0127p6, i13, c0809h14);
                    }
                    C0103d.V(c0809h15, c0127p6, qVarD8);
                    V.q qVarT = androidx.compose.foundation.layout.a.t(nVar5, 42);
                    p086x.d dVar = p086x.e.f12236a;
                    V.q qVarN2 = G2.a.n(qVarT, dVar);
                    W1.a aVar5 = this.f4908g;
                    long j7 = aVar5.f5181j;
                    I0.E e4 = AbstractC0514p.f7286a;
                    V.q qVarB = androidx.compose.foundation.a.b(qVarN2, j7, e4);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                    int i14 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p6.n();
                    V.q qVarD9 = V.a.d(c0127p6, qVarB);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i6);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h12, c0127p6, hE);
                    C0103d.V(c0809h13, c0127p6, interfaceC0124n0N9);
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i14))) {
                        p046m0.a.h(i14, c0127p6, i14, c0809h14);
                    }
                    C0103d.V(c0809h15, c0127p6, qVarD9);
                    AbstractC0078n.a(G2.a.x(), null, androidx.compose.foundation.layout.a.t(nVar5, 19), aVar5.f5179h, c0127p6, 432);
                    c0127p6.q(true);
                    AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.x(nVar5, 11));
                    V.q qVarG3 = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA6 = AbstractC0796u.a(c0779c2, gVar5, c0127p6, 0);
                    int i15 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p6.n();
                    V.q qVarD10 = V.a.d(c0127p6, qVarG3);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i6);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h12, c0127p6, c0798wA6);
                    C0103d.V(c0809h13, c0127p6, interfaceC0124n0N10);
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i15))) {
                        p046m0.a.h(i15, c0127p6, i15, c0809h14);
                    }
                    C0103d.V(c0809h15, c0127p6, qVarD10);
                    W1.b bVar2 = this.f4907f;
                    G.M.b("AR Stream", null, aVar5.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5202i, c0127p6, 6, 0, 65530);
                    G.M.b("On-device streaming", null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p6, 6, 0, 65530);
                    c0127p6.q(true);
                    j4 j4Var4 = this.f4906e;
                    Boolean bool = j4Var4.D;
                    V.q qVarN3 = G2.a.n(nVar5, dVar);
                    Boolean bool2 = Boolean.FALSE;
                    boolean zA = E2.l.a(bool, bool2);
                    long j8 = aVar5.f5182k;
                    long j9 = aVar5.f5183l;
                    float f7 = 5;
                    V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.b(qVarN3, C0518u.c(0.13f, zA ? j9 : j8), e4), 9, f7);
                    p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(f7), hVar4, c0127p6, 54);
                    int i16 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N11 = c0127p6.n();
                    V.q qVarD11 = V.a.d(c0127p6, qVarO);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0810i = c0810i6;
                        c0127p6.m(c0810i);
                    } else {
                        c0810i = c0810i6;
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h12, c0127p6, e0VarB4);
                    C0103d.V(c0809h13, c0127p6, interfaceC0124n0N11);
                    if (c0127p6.f2058O) {
                        c0810i2 = c0810i;
                    } else {
                        c0810i2 = c0810i;
                        if (E2.l.a(c0127p6.L(), Integer.valueOf(i16))) {
                            c0809h = c0809h14;
                        }
                        C0103d.V(c0809h15, c0127p6, qVarD11);
                        float f8 = 6;
                        c0809h2 = c0809h;
                        V.q qVarN4 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar5, f8), dVar);
                        if (E2.l.a(bool, bool2)) {
                            j4 = j9;
                        } else {
                            j4 = j8;
                        }
                        AbstractC0790n.a(androidx.compose.foundation.a.b(qVarN4, j4, e4), c0127p6, 0);
                        if (E2.l.a(bool, bool2)) {
                            str = "Offline";
                        } else if (bool == null) {
                            str = "Checking";
                        } else {
                            str = "Live";
                        }
                        D0.J jB = D0.J.b(bVar2.f5198e, 0L, p3.l.M(9), null, null, null, p3.l.L(0.5d), 0L, null, null, 16777085);
                        if (E2.l.a(bool, bool2)) {
                            j5 = j9;
                        } else {
                            j5 = j8;
                        }
                        c0810i3 = c0810i2;
                        G.M.b(str, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p6, 0, 0, 65530);
                        c0127p6.q(true);
                        c0127p6.q(true);
                        float f9 = 12;
                        AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar5, f9));
                        if (E2.l.a(j4Var4.D, bool2)) {
                            str2 = "AR Stream could not be reached yet. Your library is saved on this device and will be ready when the connection returns.";
                        } else {
                            str2 = "Songs are searched, streamed and downloaded on this device through the built-in engine. Your library and downloads live on this device.";
                        }
                        G.M.b(str2, null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p6, 0, 0, 65530);
                        AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar5, f9));
                        C0798w c0798wA7 = AbstractC0796u.a(AbstractC0785i.h(f8), gVar5, c0127p6, 6);
                        i5 = c0127p6.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N12 = c0127p6.n();
                        V.q qVarD12 = V.a.d(c0127p6, nVar5);
                        c0127p6.Z();
                        if (c0127p6.f2058O) {
                            c0127p6.m(c0810i3);
                        } else {
                            c0127p6.i0();
                        }
                        C0103d.V(c0809h12, c0127p6, c0798wA7);
                        C0103d.V(c0809h13, c0127p6, interfaceC0124n0N12);
                        if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i5))) {
                            p046m0.a.h(i5, c0127p6, i5, c0809h2);
                        }
                        C0103d.V(c0809h15, c0127p6, qVarD12);
                        E1.b.c("On-device catalogue and stream resolution", c0127p6, 6);
                        E1.b.c("Offline downloads", c0127p6, 6);
                        E1.b.c("Local-first library", c0127p6, 6);
                        c0127p6.q(true);
                        AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar5, 14));
                        c0127p6.V(-289490696);
                        s3 = this.f4909h;
                        zI = c0127p6.i(s3);
                        objL = c0127p6.L();
                        if (zI || objL == C0119l.f2024a) {
                            objL = new C0246h3(s3, 22);
                            c0127p6.f0(objL);
                        }
                        c0127p6.q(false);
                        C0.j("Open playback settings", (D2.a) objL, null, null, p000a.a.m0(), false, false, false, false, false, c0127p6, 6, 1004);
                        c0127p6.q(true);
                    }
                    c0809h = c0809h14;
                    p046m0.a.h(i16, c0127p6, i16, c0809h);
                    C0103d.V(c0809h15, c0127p6, qVarD11);
                    float f10 = 6;
                    c0809h2 = c0809h;
                    V.q qVarN5 = G2.a.n(androidx.compose.foundation.layout.a.t(nVar5, f10), dVar);
                    if (E2.l.a(bool, bool2)) {
                        j4 = j9;
                    } else {
                        j4 = j8;
                    }
                    AbstractC0790n.a(androidx.compose.foundation.a.b(qVarN5, j4, e4), c0127p6, 0);
                    if (E2.l.a(bool, bool2)) {
                        str = "Offline";
                    } else if (bool == null) {
                        str = "Checking";
                    } else {
                        str = "Live";
                    }
                    D0.J jB2 = D0.J.b(bVar2.f5198e, 0L, p3.l.M(9), null, null, null, p3.l.L(0.5d), 0L, null, null, 16777085);
                    if (E2.l.a(bool, bool2)) {
                        j5 = j9;
                    } else {
                        j5 = j8;
                    }
                    c0810i3 = c0810i2;
                    G.M.b(str, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB2, c0127p6, 0, 0, 65530);
                    c0127p6.q(true);
                    c0127p6.q(true);
                    float f11 = 12;
                    AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar5, f11));
                    if (E2.l.a(j4Var4.D, bool2)) {
                        str2 = "AR Stream could not be reached yet. Your library is saved on this device and will be ready when the connection returns.";
                    } else {
                        str2 = "Songs are searched, streamed and downloaded on this device through the built-in engine. Your library and downloads live on this device.";
                    }
                    G.M.b(str2, null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p6, 0, 0, 65530);
                    AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar5, f11));
                    C0798w c0798wA8 = AbstractC0796u.a(AbstractC0785i.h(f10), gVar5, c0127p6, 6);
                    i5 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N13 = c0127p6.n();
                    V.q qVarD13 = V.a.d(c0127p6, nVar5);
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i3);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(c0809h12, c0127p6, c0798wA8);
                    C0103d.V(c0809h13, c0127p6, interfaceC0124n0N13);
                    if (c0127p6.f2058O) {
                        p046m0.a.h(i5, c0127p6, i5, c0809h2);
                    } else {
                        p046m0.a.h(i5, c0127p6, i5, c0809h2);
                    }
                    C0103d.V(c0809h15, c0127p6, qVarD13);
                    E1.b.c("On-device catalogue and stream resolution", c0127p6, 6);
                    E1.b.c("Offline downloads", c0127p6, 6);
                    E1.b.c("Local-first library", c0127p6, 6);
                    c0127p6.q(true);
                    AbstractC0778b.b(c0127p6, androidx.compose.foundation.layout.a.j(nVar5, 14));
                    c0127p6.V(-289490696);
                    s3 = this.f4909h;
                    zI = c0127p6.i(s3);
                    objL = c0127p6.L();
                    if (zI) {
                        objL = new C0246h3(s3, 22);
                        c0127p6.f0(objL);
                    } else {
                        objL = new C0246h3(s3, 22);
                        c0127p6.f0(objL);
                    }
                    c0127p6.q(false);
                    C0.j("Open playback settings", (D2.a) objL, null, null, p000a.a.m0(), false, false, false, false, false, c0127p6, 6, 1004);
                    c0127p6.q(true);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
