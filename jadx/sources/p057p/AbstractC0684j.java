package p057p;

import A.z;
import B0.h;
import B0.q;
import B0.s;
import D2.a;
import E2.l;
import Q2.AbstractC0180y;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p001a0.c;
import p013d1.AbstractC0551d;
import p018f.b;
import p046m0.d;
import p046m0.e;
import p054o0.C;
import p054o0.w;
import p064q2.y;
import p068s.f;
import p068s.g;
import p068s.i;
import p068s.j;
import p068s.k;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.InterfaceC0814m;
import p077u0.k0;
import p077u0.m0;
import p077u0.p0;

/* JADX INFO: renamed from: p.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0684j extends AbstractC0815n implements k0, e, c, m0, p0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final n0 f9876J = new n0(2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C f9877A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC0814m f9878B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public k f9879C;
    public f D;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public i f9881G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f9882H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final n0 f9883I;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i f9884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0679e0 f9885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f9886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public B0.f f9887v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f9888w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public a f9889x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final M f9891z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final H f9890y = new H();
    public final LinkedHashMap E = new LinkedHashMap();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f9880F = 0;

    public AbstractC0684j(i iVar, InterfaceC0679e0 interfaceC0679e0, boolean z3, String str, B0.f fVar, a aVar) {
        this.f9884s = iVar;
        this.f9885t = interfaceC0679e0;
        this.f9886u = str;
        this.f9887v = fVar;
        this.f9888w = z3;
        this.f9889x = aVar;
        this.f9891z = new M(iVar);
        i iVar2 = this.f9884s;
        this.f9881G = iVar2;
        this.f9882H = iVar2 == null && this.f9885t != null;
        this.f9883I = f9876J;
    }

    @Override // V.p
    public final void A0() {
        if (!this.f9882H) {
            O0();
        }
        if (this.f9888w) {
            I0(this.f9890y);
            I0(this.f9891z);
        }
    }

    @Override // p077u0.m0
    public final void B(B0.i iVar) {
        B0.f fVar = this.f9887v;
        if (fVar != null) {
            s.e(iVar, fVar.f253a);
        }
        String str = this.f9886u;
        z zVar = new z(28, this);
        L2.e[] eVarArr = s.f344a;
        iVar.g(h.f259b, new B0.a(str, zVar));
        if (this.f9888w) {
            this.f9891z.B(iVar);
        } else {
            iVar.g(q.f325i, y.f10150a);
        }
        L0(iVar);
    }

    @Override // V.p
    public final void B0() {
        N0();
        if (this.f9881G == null) {
            this.f9884s = null;
        }
        InterfaceC0814m interfaceC0814m = this.f9878B;
        if (interfaceC0814m != null) {
            J0(interfaceC0814m);
        }
        this.f9878B = null;
    }

    public void L0(B0.i iVar) {
    }

    public abstract Object M0(C c4, C0683i c0683i);

    public final void N0() {
        i iVar = this.f9884s;
        LinkedHashMap linkedHashMap = this.E;
        if (iVar != null) {
            k kVar = this.f9879C;
            if (kVar != null) {
                iVar.b(new j(kVar));
            }
            f fVar = this.D;
            if (fVar != null) {
                iVar.b(new g(fVar));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                iVar.b(new j((k) it.next()));
            }
        }
        this.f9879C = null;
        this.D = null;
        linkedHashMap.clear();
    }

    public final void O0() {
        InterfaceC0679e0 interfaceC0679e0;
        if (this.f9878B == null && (interfaceC0679e0 = this.f9885t) != null) {
            if (this.f9884s == null) {
                this.f9884s = new i();
            }
            this.f9891z.L0(this.f9884s);
            i iVar = this.f9884s;
            l.b(iVar);
            InterfaceC0814m interfaceC0814mB = interfaceC0679e0.b(iVar);
            I0(interfaceC0814mB);
            this.f9878B = interfaceC0814mB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    public final void P0(i iVar, InterfaceC0679e0 interfaceC0679e0, boolean z3, String str, B0.f fVar, a aVar) {
        boolean z4;
        boolean z5;
        InterfaceC0814m interfaceC0814m;
        boolean z6 = false;
        if (l.a(this.f9881G, iVar)) {
            z4 = false;
        } else {
            N0();
            this.f9881G = iVar;
            this.f9884s = iVar;
            z4 = true;
        }
        if (!l.a(this.f9885t, interfaceC0679e0)) {
            this.f9885t = interfaceC0679e0;
            z4 = true;
        }
        boolean z7 = this.f9888w;
        M m4 = this.f9891z;
        if (z7 != z3) {
            InterfaceC0814m interfaceC0814m2 = this.f9890y;
            if (z3) {
                I0(interfaceC0814m2);
                I0(m4);
            } else {
                J0(interfaceC0814m2);
                J0(m4);
                N0();
            }
            AbstractC0807f.p(this);
            this.f9888w = z3;
        }
        if (!l.a(this.f9886u, str)) {
            this.f9886u = str;
            AbstractC0807f.p(this);
        }
        if (!l.a(this.f9887v, fVar)) {
            this.f9887v = fVar;
            AbstractC0807f.p(this);
        }
        this.f9889x = aVar;
        boolean z8 = this.f9882H;
        i iVar2 = this.f9881G;
        if (z8 != (iVar2 == null && this.f9885t != null)) {
            if (iVar2 == null && this.f9885t != null) {
                z6 = true;
            }
            this.f9882H = z6;
            z5 = (z6 || this.f9878B != null) ? z4 : true;
        }
        if (z5 && ((interfaceC0814m = this.f9878B) != null || !this.f9882H)) {
            if (interfaceC0814m != null) {
                J0(interfaceC0814m);
            }
            this.f9878B = null;
            O0();
        }
        m4.L0(this.f9884s);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // p046m0.e
    public final boolean U(KeyEvent keyEvent) {
        int iP;
        k kVar;
        int iP2;
        O0();
        boolean z3 = this.f9888w;
        LinkedHashMap linkedHashMap = this.E;
        if (z3) {
            int i4 = AbstractC0697x.f9978b;
            if (b.f(d.X(keyEvent), 2) && ((iP2 = (int) (d.P(keyEvent) >> 32)) == 23 || iP2 == 66 || iP2 == 160)) {
                if (linkedHashMap.containsKey(new p046m0.b(AbstractC0551d.a(keyEvent.getKeyCode())))) {
                    return false;
                }
                k kVar2 = new k(this.f9880F);
                linkedHashMap.put(new p046m0.b(AbstractC0551d.a(keyEvent.getKeyCode())), kVar2);
                if (this.f9884s != null) {
                    AbstractC0180y.q(w0(), null, null, new C0678e(this, kVar2, null), 3);
                }
            } else {
                if (this.f9888w) {
                    return false;
                }
                int i5 = AbstractC0697x.f9978b;
                if (b.f(d.X(keyEvent), 1)) {
                    return false;
                }
                iP = (int) (d.P(keyEvent) >> 32);
                if (iP == 23 && iP != 66 && iP != 160) {
                    return false;
                }
                kVar = (k) linkedHashMap.remove(new p046m0.b(AbstractC0551d.a(keyEvent.getKeyCode())));
                if (kVar != null && this.f9884s != null) {
                    AbstractC0180y.q(w0(), null, null, new C0680f(this, kVar, null), 3);
                }
                this.f9889x.a();
            }
        } else {
            if (this.f9888w) {
                return false;
            }
            int i6 = AbstractC0697x.f9978b;
            if (b.f(d.X(keyEvent), 1)) {
                return false;
            }
            iP = (int) (d.P(keyEvent) >> 32);
            if (iP == 23) {
            }
            kVar = (k) linkedHashMap.remove(new p046m0.b(AbstractC0551d.a(keyEvent.getKeyCode())));
            if (kVar != null) {
                AbstractC0180y.q(w0(), null, null, new C0680f(this, kVar, null), 3);
            }
            this.f9889x.a();
        }
        return true;
    }

    @Override // p001a0.c
    public final void Y(p001a0.s sVar) {
        if (sVar.a()) {
            O0();
        }
        if (this.f9888w) {
            this.f9891z.Y(sVar);
        }
    }

    @Override // p077u0.k0
    public final void f0() {
        f fVar;
        i iVar = this.f9884s;
        if (iVar != null && (fVar = this.D) != null) {
            iVar.b(new g(fVar));
        }
        this.D = null;
        C c4 = this.f9877A;
        if (c4 != null) {
            c4.f0();
        }
    }

    @Override // p077u0.m0
    public final boolean j0() {
        return true;
    }

    @Override // p046m0.e
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    @Override // p077u0.p0
    public final Object l() {
        return this.f9883I;
    }

    @Override // p077u0.k0
    public final void t0(p054o0.i iVar, p054o0.j jVar, long j4) {
        long j5 = ((j4 >> 33) << 32) | (((j4 << 32) >> 33) & 4294967295L);
        this.f9880F = p000a.a.P((int) (j5 >> 32), (int) (j5 & 4294967295L));
        O0();
        if (this.f9888w && jVar == p054o0.j.f9474e) {
            int i4 = iVar.f9472c;
            if (p054o0.q.d(i4, 4)) {
                AbstractC0180y.q(w0(), null, null, new C0681g(this, null), 3);
            } else if (p054o0.q.d(i4, 5)) {
                AbstractC0180y.q(w0(), null, null, new C0682h(this, null), 3);
            }
        }
        if (this.f9877A == null) {
            C0683i c0683i = new C0683i(this, null);
            p054o0.i iVar2 = w.f9516a;
            C c4 = new C(null, null, null, c0683i);
            I0(c4);
            this.f9877A = c4;
        }
        C c5 = this.f9877A;
        if (c5 != null) {
            c5.t0(iVar, jVar, j4);
        }
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
