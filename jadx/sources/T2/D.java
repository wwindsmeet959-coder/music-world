package T2;

import Q2.X;

/* JADX INFO: loaded from: classes.dex */
public final class D extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E f3405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0193g f3406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G f3407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X f3408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f3409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E f3410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3411j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(E e4, p079u2.d dVar) {
        super(dVar);
        this.f3410i = e4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f3409h = obj;
        this.f3411j |= Integer.MIN_VALUE;
        E.k(this.f3410i, null, this);
        return p083v2.a.f12117d;
    }
}
