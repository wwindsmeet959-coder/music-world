package p028h1;

import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class W extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Y2.c f8073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Z f8075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8076h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Z z3, c cVar) {
        super(cVar);
        this.f8075g = z3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8074f = obj;
        this.f8076h |= Integer.MIN_VALUE;
        return this.f8075g.b(null, this);
    }
}
