package p090y;

import B0.a;
import B0.h;
import B0.i;
import B0.q;
import B0.s;
import B0.t;
import C.W;
import C.X;
import C.c0;
import D0.I;
import D2.c;
import E2.m;
import J0.D;
import J0.l;
import J0.w;
import L2.e;
import p001a0.p;
import p064q2.y;
import p081v0.C0879j0;

/* JADX INFO: loaded from: classes.dex */
public final class G extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f12305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f12306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f12308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ J0.m f12309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J0 f12311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X f12312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f12313m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(D d4, w wVar, boolean z3, boolean z4, J0.m mVar, C0914b0 c0914b0, J0 j4, X x3, p pVar) {
        super(1);
        this.f12305e = d4;
        this.f12306f = wVar;
        this.f12307g = z3;
        this.f12308h = z4;
        this.f12309i = mVar;
        this.f12310j = c0914b0;
        this.f12311k = j4;
        this.f12312l = x3;
        this.f12313m = pVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        i iVar = (i) obj;
        D d4 = this.f12305e;
        e[] eVarArr = s.f344a;
        t tVar = q.f339w;
        e[] eVarArr2 = s.f344a;
        e eVar = eVarArr2[16];
        tVar.a(iVar, d4.f2206a);
        w wVar = this.f12306f;
        t tVar2 = q.f340x;
        e eVar2 = eVarArr2[17];
        long j4 = wVar.f2272b;
        tVar2.a(iVar, new I(j4));
        y yVar = y.f10150a;
        boolean z3 = this.f12307g;
        if (!z3) {
            iVar.g(q.f325i, yVar);
        }
        boolean z4 = this.f12308h;
        boolean z5 = z3 && !z4;
        t tVar3 = q.E;
        e eVar3 = eVarArr2[23];
        tVar3.a(iVar, Boolean.valueOf(z5));
        C0914b0 c0914b0 = this.f12310j;
        s.c(iVar, new A(c0914b0, 2));
        if (z5) {
            iVar.g(h.f266i, new a(null, new A(c0914b0, iVar)));
            iVar.g(h.f270m, new a(null, new F(this.f12308h, this.f12307g, c0914b0, iVar, wVar)));
        }
        J0 j5 = this.f12311k;
        X x3 = this.f12312l;
        iVar.g(h.f265h, new a(null, new p061q.h(j5, this.f12307g, wVar, x3, c0914b0)));
        J0.m mVar = this.f12309i;
        int i4 = mVar.f2251e;
        c0 c0Var = new c0(c0914b0, mVar, 15);
        iVar.g(q.f341y, new l(i4));
        iVar.g(h.f271n, new a(null, c0Var));
        iVar.g(h.f259b, new a(null, new C0879j0(c0914b0, this.f12313m, z4)));
        iVar.g(h.f260c, new a(null, new W(x3, 5)));
        if (!I.b(j4)) {
            iVar.g(h.f272o, new a(null, new W(x3, 6)));
            if (z3 && !z4) {
                iVar.g(h.f273p, new a(null, new W(x3, 7)));
            }
        }
        if (z3 && !z4) {
            iVar.g(h.f274q, new a(null, new W(x3, 4)));
        }
        return yVar;
    }
}
