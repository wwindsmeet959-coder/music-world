package S0;

import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class s extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E2.v f3125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f3126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ P0.i f3127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f3128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3129i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(E2.v vVar, t tVar, P0.i iVar, long j4, long j5) {
        super(0);
        this.f3125e = vVar;
        this.f3126f = tVar;
        this.f3127g = iVar;
        this.f3128h = j4;
        this.f3129i = j5;
    }

    @Override // D2.a
    public final Object a() {
        t tVar = this.f3126f;
        w positionProvider = tVar.getPositionProvider();
        P0.k parentLayoutDirection = tVar.getParentLayoutDirection();
        this.f3125e.f880d = positionProvider.a(this.f3127g, this.f3128h, parentLayoutDirection, this.f3129i);
        return y.f10150a;
    }
}
