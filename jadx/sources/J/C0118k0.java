package J;

/* JADX INFO: renamed from: J.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0118k0 extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0120l0 f2019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D2.c f2020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0120l0 f2022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2023h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0118k0(C0120l0 c0120l0, p079u2.d dVar) {
        super(dVar);
        this.f2022g = c0120l0;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f2021f = obj;
        this.f2023h |= Integer.MIN_VALUE;
        return this.f2022g.c(null, this);
    }
}
