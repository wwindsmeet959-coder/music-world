package p031i0;

import A.G;
import A.z;
import I0.C0091h;
import J.C0103d;
import J.C0110g0;
import J.C0116j0;
import J.W;
import P0.k;
import p005b0.f;
import p009c0.C0510l;
import p027h0.b;
import p046m0.a;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public final class I extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0116j0 f8412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0116j0 f8413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final E f8414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0110g0 f8415k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8416l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0510l f8417m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8418n;

    public I(C0618c c0618c) {
        f fVar = new f(0L);
        W w3 = W.f1975i;
        this.f8412h = C0103d.N(fVar, w3);
        this.f8413i = C0103d.N(Boolean.FALSE, w3);
        E e4 = new E(c0618c);
        e4.f8393f = new z(22, this);
        this.f8414j = e4;
        this.f8415k = C0103d.M(0);
        this.f8416l = 1.0f;
        this.f8418n = -1;
    }

    @Override // p027h0.b
    public final void b(float f4) {
        this.f8416l = f4;
    }

    @Override // p027h0.b
    public final void e(C0510l c0510l) {
        this.f8417m = c0510l;
    }

    @Override // p027h0.b
    public final long h() {
        return ((f) this.f8412h.getValue()).f7074a;
    }

    @Override // p027h0.b
    public final void i(F f4) {
        C0510l c0510l = this.f8417m;
        E e4 = this.f8414j;
        if (c0510l == null) {
            c0510l = (C0510l) e4.f8394g.getValue();
        }
        if (((Boolean) this.f8413i.getValue()).booleanValue() && f4.getLayoutDirection() == k.f2772e) {
            p015e0.b bVar = f4.f11158d;
            long jW = bVar.W();
            C0091h c0091h = bVar.f7680e;
            long jO = c0091h.o();
            c0091h.j().n();
            try {
                ((G) c0091h.f1744e).x(-1.0f, 1.0f, jW);
                e4.e(f4, this.f8416l, c0510l);
                a.j(c0091h, jO);
            } catch (Throwable th) {
                a.j(c0091h, jO);
                throw th;
            }
        } else {
            e4.e(f4, this.f8416l, c0510l);
        }
        this.f8418n = this.f8415k.f();
    }
}
