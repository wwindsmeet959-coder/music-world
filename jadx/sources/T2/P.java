package T2;

import Q2.X;

/* JADX INFO: loaded from: classes.dex */
public final class P extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q f3443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0193g f3444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f3445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X f3446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f3447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f3448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Q f3449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3450k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Q q4, p079u2.d dVar) {
        super(dVar);
        this.f3449j = q4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3448i = obj;
        this.f3450k |= Integer.MIN_VALUE;
        this.f3449j.collect(null, this);
        return p083v2.a.f12117d;
    }
}
