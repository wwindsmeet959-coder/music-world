package p090y;

import C.X;
import C.g0;
import D2.c;
import D2.f;
import E2.j;
import E2.m;
import J.C0119l;
import J.C0127p;
import J.W;
import J0.w;
import Q2.a0;
import V.q;
import androidx.compose.ui.input.key.a;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ X f12590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f12591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f12592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f12593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ J0 f12594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I0 f12595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ A f12596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f12597m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(C0914b0 c0914b0, X x3, w wVar, boolean z3, boolean z4, J0 j4, I0 i1, A a3, int i4) {
        super(3);
        this.f12589e = c0914b0;
        this.f12590f = x3;
        this.f12591g = wVar;
        this.f12592h = z3;
        this.f12593i = z4;
        this.f12594j = j4;
        this.f12595k = i1;
        this.f12596l = a3;
        this.f12597m = i4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p = (C0127p) obj2;
        ((Number) obj3).intValue();
        c0127p.V(851809892);
        Object objL = c0127p.L();
        W w3 = C0119l.f2024a;
        if (objL == w3) {
            objL = new g0();
            c0127p.f0(objL);
        }
        g0 g0Var = (g0) objL;
        Object objL2 = c0127p.L();
        if (objL2 == w3) {
            objL2 = new N();
            c0127p.f0(objL2);
        }
        C0914b0 c0914b0 = this.f12589e;
        X x3 = this.f12590f;
        w wVar = this.f12591g;
        J0 j4 = this.f12594j;
        I0 i1 = this.f12595k;
        r0 r0Var = new r0(c0914b0, x3, wVar, this.f12592h, this.f12593i, g0Var, j4, i1, (N) objL2, this.f12596l, this.f12597m);
        boolean zI = c0127p.i(r0Var);
        Object objL3 = c0127p.L();
        if (zI || objL3 == w3) {
            objL3 = new a0(1, r0Var, r0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 3);
            c0127p.f0(objL3);
        }
        q qVarA = a.a((c) ((j) objL3));
        c0127p.q(false);
        return qVarA;
    }
}
