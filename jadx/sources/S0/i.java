package S0;

import J.C0103d;
import J.C0127p;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class i extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f3107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.a f3108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f3109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ R.a f3110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3112j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(w wVar, D2.a aVar, x xVar, R.a aVar2, int i4, int i5) {
        super(2);
        this.f3107e = wVar;
        this.f3108f = aVar;
        this.f3109g = xVar;
        this.f3110h = aVar2;
        this.f3111i = i4;
        this.f3112j = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C0103d.Z(this.f3111i | 1);
        R.a aVar = this.f3110h;
        D2.a aVar2 = this.f3108f;
        k.a(this.f3107e, aVar2, this.f3109g, aVar, (C0127p) obj, iZ, this.f3112j);
        return y.f10150a;
    }
}
