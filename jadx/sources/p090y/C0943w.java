package p090y;

import C.X;
import D2.c;
import D2.e;
import E2.l;
import E2.m;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import J0.w;
import P0.b;
import V.a;
import V.n;
import V.q;
import p064q2.y;
import p069s0.r;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: y.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0943w extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X f12622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f12625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f12626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f12627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J0 f12628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b f12629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f12630m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0943w(X x3, C0914b0 c0914b0, boolean z3, boolean z4, c cVar, w wVar, J0 j4, b bVar, int i4) {
        super(2);
        this.f12622e = x3;
        this.f12623f = c0914b0;
        this.f12624g = z3;
        this.f12625h = z4;
        this.f12626i = cVar;
        this.f12627j = wVar;
        this.f12628k = j4;
        this.f12629l = bVar;
        this.f12630m = i4;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0098  */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        boolean z3;
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            w wVar = this.f12627j;
            J0 j4 = this.f12628k;
            C0914b0 c0914b0 = this.f12623f;
            C0942v c0942v = new C0942v(c0914b0, this.f12626i, wVar, j4, this.f12629l, this.f12630m);
            n nVar = n.f3688a;
            int i4 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = a.d(c0127p, nVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, c0942v);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p, i4, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            c0127p.q(true);
            P pA = c0914b0.a();
            P p4 = P.f12354d;
            boolean z4 = this.f12624g;
            if (pA != p4 && c0914b0.c() != null) {
                r rVarC = c0914b0.c();
                l.b(rVarC);
                z3 = rVarC.U() && z4;
            }
            X x3 = this.f12622e;
            X.h(x3, z3, c0127p, 0);
            if (c0914b0.a() == P.f12356f && !this.f12625h && z4) {
                c0127p.V(-2032274);
                X.g(x3, c0127p, 0);
                c0127p.q(false);
            } else {
                c0127p.V(-1955394);
                c0127p.q(false);
            }
        }
        return y.f10150a;
    }
}
