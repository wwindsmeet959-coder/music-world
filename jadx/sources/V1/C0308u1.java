package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ModelsKt;
import java.util.List;
import p009c0.AbstractC0514p;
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

/* JADX INFO: renamed from: V1.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0308u1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W1.a f4941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f4942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f4943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f4944g;

    public C0308u1(W1.a aVar, List list, long j4, W1.b bVar) {
        this.f4941d = aVar;
        this.f4942e = list;
        this.f4943f = j4;
        this.f4944g = bVar;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.h hVar = V.b.f3671n;
            C0782f c0782fH = AbstractC0785i.h(14);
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
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 50), p086x.e.a(16));
            W1.a aVar = this.f4941d;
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
            AbstractC0078n.a(E1.b.J(), null, androidx.compose.foundation.layout.a.t(nVar, 24), aVar.f5179h, c0127p, 432);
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
            C0.i("Available offline", null, null, c0127p, 6, 6);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 3));
            List list = this.f4942e;
            int size = list.size();
            String str = list.size() == 1 ? "download" : "downloads";
            String bytes = ModelsKt.formatBytes(this.f4943f);
            if (N2.o.G0(bytes)) {
                bytes = "0 KB";
            }
            String str2 = size + " " + str + " · " + ((Object) bytes);
            W1.b bVar = this.f4944g;
            G.M.b(str2, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5202i, c0127p, 0, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 2));
            G.M.b("High-quality audio saved on this device. Copies also land in your Downloads/AR MUSIC folder on Android 10+.", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 6, 0, 65530);
            c0127p.q(true);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }
}
