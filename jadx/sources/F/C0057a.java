package F;

import J.A0;
import J.C0103d;
import J.C0116j0;
import J.InterfaceC0102c0;
import J.W;
import android.view.ViewGroup;
import java.util.LinkedHashMap;
import p009c0.AbstractC0502d;
import p009c0.C0518u;
import p057p.InterfaceC0671a0;

/* JADX INFO: renamed from: F.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0057a implements A0, s, InterfaceC0671a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0102c0 f910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC0102c0 f911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewGroup f912j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r f913k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0116j0 f914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0116j0 f915m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f916n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f917o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A.z f918p;

    public C0057a(boolean z3, float f4, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, ViewGroup viewGroup) {
        this.f906d = z3;
        this.f907e = new F(new v(interfaceC0102c1, 0), z3);
        this.f908f = z3;
        this.f909g = f4;
        this.f910h = interfaceC0102c0;
        this.f911i = interfaceC0102c1;
        this.f912j = viewGroup;
        W w3 = W.f1975i;
        this.f914l = C0103d.N(null, w3);
        this.f915m = C0103d.N(Boolean.TRUE, w3);
        this.f916n = 0L;
        this.f917o = -1;
        this.f918p = new A.z(5, this);
    }

    @Override // J.A0
    public final void a() {
    }

    @Override // p057p.InterfaceC0671a0
    public final void b(p077u0.F f4) {
        int iS;
        float fE;
        p015e0.b bVar = f4.f11158d;
        this.f916n = bVar.b();
        float f5 = this.f909g;
        if (Float.isNaN(f5)) {
            iS = G2.a.H(q.a(f4, this.f908f, bVar.b()));
        } else {
            iS = bVar.S(f5);
        }
        this.f917o = iS;
        long j4 = ((C0518u) this.f910h.getValue()).f7301a;
        float f6 = ((C0064h) this.f911i.getValue()).f937d;
        f4.c();
        if (Float.isNaN(f5)) {
            fE = q.a(f4, this.f906d, bVar.b());
        } else {
            fE = f4.E(f5);
        }
        this.f907e.b(f4, fE, j4);
        p009c0.r rVarJ = bVar.f7680e.j();
        ((Boolean) this.f915m.getValue()).booleanValue();
        u uVar = (u) this.f914l.getValue();
        if (uVar != null) {
            uVar.e(bVar.b(), j4, f6);
            uVar.draw(AbstractC0502d.a(rVarJ));
        }
    }

    @Override // J.A0
    public final void c() {
        r rVar = this.f913k;
        if (rVar != null) {
            i0();
            A.A a3 = rVar.f969g;
            u uVar = (u) ((LinkedHashMap) a3.f1e).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) a3.f1e;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f968f.add(uVar);
            }
        }
    }

    @Override // J.A0
    public final void d() {
        r rVar = this.f913k;
        if (rVar != null) {
            i0();
            A.A a3 = rVar.f969g;
            u uVar = (u) ((LinkedHashMap) a3.f1e).get(this);
            if (uVar != null) {
                uVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) a3.f1e;
                u uVar2 = (u) linkedHashMap.get(this);
                if (uVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f968f.add(uVar);
            }
        }
    }

    @Override // F.s
    public final void i0() {
        this.f914l.setValue(null);
    }
}
