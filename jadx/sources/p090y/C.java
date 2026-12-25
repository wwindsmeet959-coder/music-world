package p090y;

import C.X;
import D2.c;
import E2.m;
import J0.w;
import J0.x;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p001a0.s;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class C extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x f12269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f12270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ J0.m f12271j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J0 f12272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X f12273l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0178w f12274m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p084w.c f12275n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C0914b0 c0914b0, boolean z3, boolean z4, x xVar, w wVar, J0.m mVar, J0 j4, X x3, InterfaceC0178w interfaceC0178w, p084w.c cVar) {
        super(1);
        this.f12266e = c0914b0;
        this.f12267f = z3;
        this.f12268g = z4;
        this.f12269h = xVar;
        this.f12270i = wVar;
        this.f12271j = mVar;
        this.f12272k = j4;
        this.f12273l = x3;
        this.f12274m = interfaceC0178w;
        this.f12275n = cVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        D0 d0D;
        s sVar = (s) obj;
        C0914b0 c0914b0 = this.f12266e;
        if (c0914b0.b() != sVar.a()) {
            c0914b0.f12399f.setValue(Boolean.valueOf(sVar.a()));
            boolean zB = c0914b0.b();
            J0 j4 = this.f12272k;
            w wVar = this.f12270i;
            if (zB && this.f12267f && !this.f12268g) {
                X.m(this.f12269h, c0914b0, wVar, this.f12271j, j4);
            } else {
                X.i(c0914b0);
            }
            if (sVar.a() && (d0D = c0914b0.d()) != null) {
                AbstractC0180y.q(this.f12274m, null, null, new B(this.f12275n, wVar, c0914b0, d0D, j4, null), 3);
            }
            if (!sVar.a()) {
                this.f12273l.e(null);
            }
        }
        return y.f10150a;
    }
}
