package p057p;

import w2.c;

/* JADX INFO: renamed from: p.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0685k extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0688n f9895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0688n f9898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9899h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0685k(C0688n c0688n, c cVar) {
        super(cVar);
        this.f9898g = c0688n;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9897f = obj;
        this.f9899h |= Integer.MIN_VALUE;
        return this.f9898g.f(0L, null, this);
    }
}
