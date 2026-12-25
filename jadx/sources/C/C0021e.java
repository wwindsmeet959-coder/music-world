package C;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: C.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0021e extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0030n f472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O0.f f474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ V.q f477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f478k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0021e(InterfaceC0030n interfaceC0030n, boolean z3, O0.f fVar, boolean z4, long j4, V.q qVar, int i4) {
        super(2);
        this.f472e = interfaceC0030n;
        this.f473f = z3;
        this.f474g = fVar;
        this.f475h = z4;
        this.f476i = j4;
        this.f477j = qVar;
        this.f478k = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C0103d.Z(this.f478k | 1);
        O0.f fVar = this.f474g;
        boolean z3 = this.f475h;
        p3.d.k(this.f472e, this.f473f, fVar, z3, this.f476i, this.f477j, (C0127p) obj, iZ);
        return p064q2.y.f10150a;
    }
}
