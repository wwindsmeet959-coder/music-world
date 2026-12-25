package p077u0;

import D2.a;
import E2.m;
import V.p;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f11272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f11273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0805d f11274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f11275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f11276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f11277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f11278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f11279m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Z z3, p pVar, C0805d c0805d, long j4, r rVar, boolean z4, boolean z5, float f4, int i4) {
        super(0);
        this.f11271e = i4;
        this.f11272f = z3;
        this.f11273g = pVar;
        this.f11274h = c0805d;
        this.f11275i = j4;
        this.f11276j = rVar;
        this.f11277k = z4;
        this.f11278l = z5;
        this.f11279m = f4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f11271e) {
            case 0:
                p pVarE = AbstractC0807f.e(this.f11273g, this.f11274h.a());
                boolean z3 = this.f11278l;
                Z z4 = this.f11272f;
                C0805d c0805d = this.f11274h;
                long j4 = this.f11275i;
                r rVar = this.f11276j;
                boolean z5 = this.f11277k;
                if (pVarE == null) {
                    z4.a1(c0805d, j4, rVar, z5, z3);
                } else {
                    z4.getClass();
                    float f4 = this.f11279m;
                    rVar.g(pVarE, f4, z3, new Y(z4, pVarE, c0805d, j4, rVar, z5, z3, f4, 0));
                }
                break;
            default:
                this.f11272f.l1(AbstractC0807f.e(this.f11273g, this.f11274h.a()), this.f11274h, this.f11275i, this.f11276j, this.f11277k, this.f11278l, this.f11279m);
                break;
        }
        return y.f10150a;
    }
}
