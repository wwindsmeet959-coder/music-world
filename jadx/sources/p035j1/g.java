package p035j1;

import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f8612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f8615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f8616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8617i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, c cVar) {
        super(cVar);
        this.f8616h = iVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8615g = obj;
        this.f8617i |= Integer.MIN_VALUE;
        return this.f8616h.a(null, this);
    }
}
