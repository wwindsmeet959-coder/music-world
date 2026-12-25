package p054o0;

import Q2.B;
import w2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class x extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B f9517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f9519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9520g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(A a3, a aVar) {
        super(aVar);
        this.f9519f = a3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9518e = obj;
        this.f9520g |= Integer.MIN_VALUE;
        return this.f9519f.k(0L, null, this);
    }
}
