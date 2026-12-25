package p090y;

import C.X;
import D2.c;
import E2.m;
import J0.w;
import p001a0.p;
import p046m0.d;
import p064q2.y;
import p081v0.C0873g0;
import p081v0.I0;

/* JADX INFO: loaded from: classes.dex */
public final class E extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f12292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f12294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f12295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ J0 f12296j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(C0914b0 c0914b0, p pVar, boolean z3, boolean z4, X x3, J0 j4) {
        super(1);
        this.f12291e = c0914b0;
        this.f12292f = pVar;
        this.f12293g = z3;
        this.f12294h = z4;
        this.f12295i = x3;
        this.f12296j = j4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        I0 i1;
        long j4 = ((p005b0.c) obj).f7060a;
        C0914b0 c0914b0 = this.f12291e;
        if (!c0914b0.b()) {
            this.f12292f.b();
        } else if (!this.f12293g && (i1 = c0914b0.f12396c) != null) {
            ((C0873g0) i1).b();
        }
        if (c0914b0.b() && this.f12294h) {
            if (c0914b0.a() != P.f12355e) {
                D0 d0D = c0914b0.d();
                if (d0D != null) {
                    int iB = d0D.b(j4, true);
                    this.f12296j.b(iB);
                    c0914b0.f12413t.invoke(w.a((w) c0914b0.f12397d.f1e, null, d.p(iB, iB), 5));
                    if (c0914b0.f12394a.f12519a.f655a.length() > 0) {
                        c0914b0.f12404k.setValue(P.f12356f);
                    }
                }
            } else {
                this.f12295i.e(new p005b0.c(j4));
            }
        }
        return y.f10150a;
    }
}
