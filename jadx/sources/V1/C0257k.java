package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ProfileTheme;
import com.ar.music.app.data.UserProfile;
import java.util.ArrayList;
import java.util.Iterator;
import p009c0.AbstractC0514p;
import p031i0.C0621f;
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

/* JADX INFO: renamed from: V1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0257k implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4722d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.b f4724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.a f4725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f4728j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0257k(ProfileTheme profileTheme, UserProfile userProfile, S2 s3, boolean z3, W1.b bVar, W1.a aVar) {
        this.f4726h = profileTheme;
        this.f4727i = userProfile;
        this.f4728j = s3;
        this.f4723e = z3;
        this.f4724f = bVar;
        this.f4725g = aVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:125:0x04a5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p;
        ?? R0;
        C0127p c0127p2;
        switch (this.f4722d) {
            case 0:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    V.n nVar = V.n.f3688a;
                    boolean z3 = false;
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p3, 0);
                    int i4 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p3.n();
                    V.q qVarD = V.a.d(c0127p3, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i = C0811j.f11347b;
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i);
                    } else {
                        c0127p3.i0();
                    }
                    C0809h c0809h = C0811j.f11351f;
                    C0103d.V(c0809h, c0127p3, c0798wA);
                    C0809h c0809h2 = C0811j.f11350e;
                    C0103d.V(c0809h2, c0127p3, interfaceC0124n0N);
                    C0809h c0809h3 = C0811j.f11352g;
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p3, i4, c0809h3);
                    }
                    C0809h c0809h4 = C0811j.f11349d;
                    C0103d.V(c0809h4, c0127p3, qVarD);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(8), V.b.f3671n, c0127p3, 54);
                    int i5 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p3.n();
                    V.q qVarD2 = V.a.d(c0127p3, nVar);
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h, c0127p3, e0VarB);
                    C0103d.V(c0809h2, c0127p3, interfaceC0124n0N2);
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p3, i5, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p3, qVarD2);
                    V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 30), p086x.e.f12236a);
                    W1.a aVar = this.f4725g;
                    V.q qVarB = androidx.compose.foundation.a.b(qVarN, aVar.f5181j, AbstractC0514p.f7286a);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                    int i6 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p3.n();
                    V.q qVarD3 = V.a.d(c0127p3, qVarB);
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h, c0127p3, hE);
                    C0103d.V(c0809h2, c0127p3, interfaceC0124n0N3);
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p3, i6, c0809h3);
                    }
                    C0103d.V(c0809h4, c0127p3, qVarD3);
                    AbstractC0078n.a((C0621f) this.f4728j, null, androidx.compose.foundation.layout.a.t(nVar, 15), aVar.f5179h, c0127p3, 432);
                    boolean z4 = true;
                    c0127p3.q(true);
                    C0.i((String) this.f4727i, null, null, c0127p3, 0, 6);
                    c0127p3.q(true);
                    float f4 = 10;
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f4));
                    String str = (String) this.f4726h;
                    boolean zV0 = N2.o.v0(str, "\n\n", false);
                    W1.b bVar = this.f4724f;
                    boolean z5 = this.f4723e;
                    if (zV0) {
                        c0127p3.V(1342996272);
                        String[] strArr = {"\n\n"};
                        String str2 = strArr[0];
                        if (str2.length() == 0) {
                            M2.n nVar2 = new M2.n(0, N2.o.M0(str, strArr, false, 0));
                            R0 = new ArrayList(p067r2.n.y(nVar2, 10));
                            Iterator it = nVar2.iterator();
                            while (true) {
                                N2.b bVar2 = (N2.b) it;
                                if (bVar2.hasNext()) {
                                    R0.add(N2.o.U0(str, (K2.d) bVar2.next()));
                                }
                            }
                        } else {
                            R0 = N2.o.R0(0, str, str2, false);
                        }
                        int i7 = 0;
                        ?? r8 = z5;
                        for (Object obj4 : R0) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                p067r2.m.x();
                                throw null;
                            }
                            String str3 = (String) obj4;
                            c0127p3.V(1844440388);
                            if (i7 > 0) {
                                AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, f4));
                            }
                            c0127p3.q(z3);
                            C0127p c0127p4 = c0127p3;
                            G.M.b(str3, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, p3.l.L(14.5d), null, new I0.s(r8), null, 0L, p3.l.M(23), null, null, 16646133), c0127p4, 0, 0, 65530);
                            c0127p3 = c0127p4;
                            i7 = i8;
                            f4 = f4;
                            bVar = bVar;
                            r8 = r8 == true ? 1 : 0;
                            aVar = aVar;
                            z4 = true;
                            z3 = false;
                        }
                        c0127p = c0127p3;
                        c0127p.q(z3);
                    } else {
                        c0127p = c0127p3;
                        c0127p.V(1343436069);
                        G.M.b(str, null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, p3.l.L(14.5d), null, new I0.s(z5 ? 1 : 0), null, 0L, p3.l.M(23), null, null, 16646133), c0127p, 0, 0, 65530);
                        c0127p.q(false);
                    }
                    c0127p.q(true);
                }
                return p064q2.y.f10150a;
            default:
                C0127p c0127p5 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    V.n nVar3 = V.n.f3688a;
                    C0779c c0779c = AbstractC0785i.f10861c;
                    V.g gVar = V.b.f3673p;
                    C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p5, 0);
                    int i9 = c0127p5.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p5.n();
                    V.q qVarD4 = V.a.d(c0127p5, nVar3);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p5.Z();
                    if (c0127p5.f2058O) {
                        c0127p5.m(c0810i2);
                    } else {
                        c0127p5.i0();
                    }
                    C0809h c0809h5 = C0811j.f11351f;
                    C0103d.V(c0809h5, c0127p5, c0798wA2);
                    C0809h c0809h6 = C0811j.f11350e;
                    C0103d.V(c0809h6, c0127p5, interfaceC0124n0N4);
                    C0809h c0809h7 = C0811j.f11352g;
                    if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p5, i9, c0809h7);
                    }
                    C0809h c0809h8 = C0811j.f11349d;
                    C0103d.V(c0809h8, c0127p5, qVarD4);
                    C0.i(B.j.k("Live preview · ", ((ProfileTheme) this.f4726h).getLabel(), " theme"), null, null, c0127p5, 0, 6);
                    float f5 = 10;
                    AbstractC0778b.b(c0127p5, androidx.compose.foundation.layout.a.j(nVar3, f5));
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p5, 48);
                    int i10 = c0127p5.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p5.n();
                    V.q qVarD5 = V.a.d(c0127p5, nVar3);
                    c0127p5.Z();
                    if (c0127p5.f2058O) {
                        c0127p5.m(c0810i2);
                    } else {
                        c0127p5.i0();
                    }
                    C0103d.V(c0809h5, c0127p5, e0VarB2);
                    C0103d.V(c0809h6, c0127p5, interfaceC0124n0N5);
                    if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p5, i10, c0809h7);
                    }
                    C0103d.V(c0809h8, c0127p5, qVarD5);
                    boolean z6 = this.f4723e;
                    float f6 = z6 ? 68 : 78;
                    long jM = z6 ? p3.l.M(24) : p3.l.M(28);
                    UserProfile userProfile = (UserProfile) this.f4727i;
                    p3.d.j(userProfile, (S2) this.f4728j, f6, null, true, jM, c0127p5, 24576, 8);
                    AbstractC0778b.b(c0127p5, androidx.compose.foundation.layout.a.x(nVar3, 14));
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p5, 0);
                    int i11 = c0127p5.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p5.n();
                    V.q qVarD6 = V.a.d(c0127p5, qVarG);
                    c0127p5.Z();
                    if (c0127p5.f2058O) {
                        c0127p5.m(c0810i2);
                    } else {
                        c0127p5.i0();
                    }
                    C0103d.V(c0809h5, c0127p5, c0798wA3);
                    C0103d.V(c0809h6, c0127p5, interfaceC0124n0N6);
                    if (c0127p5.f2058O || !E2.l.a(c0127p5.L(), Integer.valueOf(i11))) {
                        p046m0.a.h(i11, c0127p5, i11, c0809h7);
                    }
                    C0103d.V(c0809h8, c0127p5, qVarD6);
                    String displayName = userProfile.getDisplayName();
                    W1.b bVar3 = this.f4724f;
                    D0.J jB = D0.J.b(bVar3.f5201h, 0L, z6 ? p3.l.M(20) : p3.l.M(24), null, null, null, 0L, 0L, null, null, 16777213);
                    W1.a aVar2 = this.f4725g;
                    G.M.b(displayName, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p5, 0, 3120, 55290);
                    G.M.b(B.j.y("@", userProfile.getUsername()), null, aVar2.f5179h, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar3.f5204k, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p5, 0, 3120, 55290);
                    c0127p5.V(1166772130);
                    if (N2.o.G0(userProfile.getBio())) {
                        c0127p2 = c0127p5;
                    } else {
                        AbstractC0778b.b(c0127p5, androidx.compose.foundation.layout.a.j(nVar3, 3));
                        G.M.b(userProfile.getBio(), null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar3.f5204k, 0L, p3.l.M(12), null, null, null, 0L, 0L, null, null, 16777213), c0127p5, 0, 3120, 55290);
                        c0127p2 = c0127p5;
                    }
                    c0127p2.q(false);
                    c0127p2.q(true);
                    c0127p2.q(true);
                    c0127p2.V(-969247173);
                    if (!userProfile.getGenres().isEmpty() || !userProfile.getFavoriteArtists().isEmpty()) {
                        AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar3, f5));
                        float f7 = 6;
                        p072t.I.a(null, AbstractC0785i.h(f7), AbstractC0785i.h(f7), 0, 0, null, R.f.b(-640951506, new G3(0, userProfile), c0127p2), c0127p2, 1573296, 57);
                    }
                    c0127p2.q(false);
                    c0127p2.q(true);
                }
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0257k(String str, W1.b bVar, boolean z3, W1.a aVar, String str2, C0621f c0621f) {
        this.f4726h = str;
        this.f4724f = bVar;
        this.f4723e = z3;
        this.f4725g = aVar;
        this.f4727i = str2;
        this.f4728j = c0621f;
    }
}
