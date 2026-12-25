package V1;

import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Track;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013d1.AbstractC0551d;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p072t.C0799x;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0252j implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4662h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0252j(Object obj, j4 j4Var, S2 s3, boolean z3, int i4) {
        this.f4658d = i4;
        this.f4660f = obj;
        this.f4661g = j4Var;
        this.f4662h = s3;
        this.f4659e = z3;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4658d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    C0779c c0779c = AbstractC0785i.f10861c;
                    V.g gVar = V.b.f3673p;
                    C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    int i4 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, androidx.compose.foundation.layout.a.f5764c);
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
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p, i4, c0809h3);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p, qVarD);
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    boolean z3 = this.f4659e;
                    V.q qVarQ = androidx.compose.foundation.layout.a.q(qVarH, z3 ? 18 : 28, z3 ? 16 : 24, z3 ? 12 : 20, 12);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p, 48);
                    int i5 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, qVarQ);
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
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
                    int i6 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
                    V.q qVarD3 = V.a.d(c0127p, qVarG);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h, c0127p, c0798wA2);
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p, i6, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD3);
                    C0.i("About the Creator", null, null, c0127p, 6, 6);
                    float f4 = 4;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
                    W1.b bVar = (W1.b) this.f4661g;
                    D0.J jB = D0.J.b(bVar.f5200g, 0L, z3 ? p3.l.M(28) : p3.l.M(36), null, null, null, 0L, 0L, null, null, 16777213);
                    W1.a aVar = (W1.a) this.f4662h;
                    G.M.b("The person behind AR MUSIC", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 6, 0, 65530);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
                    G.M.b("The story, vision and message from the founder of AR MUSIC.", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 6, 0, 65530);
                    c0127p.q(true);
                    float f5 = 18;
                    C0.k(p046m0.d.M(), (D2.a) this.f4660f, null, "Close About the Creator", false, false, 38, f5, null, false, c0127p, 14158848, 820);
                    c0127p.q(true);
                    C0.e(0, 1, c0127p, null);
                    V.q qVarO = androidx.compose.foundation.layout.a.o(AbstractC0551d.r(C0799x.a(nVar), AbstractC0551d.o(c0127p)), z3 ? 14 : 26, f5);
                    C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.h(14), gVar, c0127p, 6);
                    int i7 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                    V.q qVarD4 = V.a.d(c0127p, qVarO);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h, c0127p, c0798wA3);
                    C0103d.V(c0809h2, c0127p, interfaceC0124n0N4);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p, i7, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p, qVarD4);
                    V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    float f6 = 28;
                    float f7 = z3 ? f5 : 24;
                    C0.l(qVarH2, f6, new p072t.Z(f7, f7, f7, f7), 8, 1.15f, R.f.b(1568921029, new C0242h(z3, bVar, aVar), c0127p), c0127p, 224310, 0);
                    AbstractC0287q.d(G2.a.x(), "Developer story", "AR MUSIC was created by Nishant, an independent young developer who started building this project at just 17 years old.\n\nDriven by a passion for music, technology and beautiful user experiences, Nishant set out to create a music platform that combines immersive Liquid Glass design, smooth animations and a powerful music-listening experience.\n\nAR MUSIC represents his vision of making music feel more personal, beautiful and enjoyable.\n\nWhat started as an idea became a project built through experimentation, learning, creativity and continuous improvement.", false, c0127p, 432, 8);
                    AbstractC0287q.d(p3.l.E(), "Vision", "To build a premium music experience that brings beautiful design, powerful technology and the joy of music together.", true, c0127p, 3504, 0);
                    AbstractC0287q.d(p3.d.D(), "A message from the developer", "“Thank you for being part of the AR MUSIC journey. Every listener and every bit of feedback helps this project grow.”", true, c0127p, 3120, 0);
                    C0.l(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 26, new p072t.Z(f5, f5, f5, f5), f4, 0.0f, R.f.b(-1879415314, new C0247i(bVar, aVar, 0), c0127p), c0127p, 200118, 16);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 6));
                    c0127p.q(true);
                    c0127p.q(true);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    List list = (List) this.f4660f;
                    ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Track) it.next()).getId());
                    }
                    ArrayList arrayList2 = new ArrayList(p067r2.n.y(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Track) it2.next()).getId());
                    }
                    E1.b.l(arrayList, (j4) this.f4661g, (S2) this.f4662h, arrayList2, true, this.f4659e, null, null, c0127p2, 25152);
                }
                break;
            default:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Q3 q4 = (Q3) this.f4660f;
                    boolean z4 = this.f4659e;
                    List list2 = q4.f4151b;
                    E1.b.l(list2, (j4) this.f4661g, (S2) this.f4662h, list2, true, z4, null, null, c0127p3, 25152);
                }
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0252j(boolean z3, D2.a aVar, W1.b bVar, W1.a aVar2) {
        this.f4658d = 0;
        this.f4659e = z3;
        this.f4660f = aVar;
        this.f4661g = bVar;
        this.f4662h = aVar2;
    }
}
