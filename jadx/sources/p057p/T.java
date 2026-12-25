package p057p;

import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class T extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W f9802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W f9804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9805g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(W w3, c cVar) {
        super(cVar);
        this.f9804f = w3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9803e = obj;
        this.f9805g |= Integer.MIN_VALUE;
        return W.J0(this.f9804f, this);
    }
}
