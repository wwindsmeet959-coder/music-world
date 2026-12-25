package p081v0;

import p041l.t;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class A extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D f11674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f11675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S2.c f11676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f11677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D f11678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11679i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(D d4, c cVar) {
        super(cVar);
        this.f11678h = d4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f11677g = obj;
        this.f11679i |= Integer.MIN_VALUE;
        return this.f11678h.d(this);
    }
}
