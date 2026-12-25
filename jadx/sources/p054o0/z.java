package p054o0;

import w2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class z extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f9525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9526f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(A a3, a aVar) {
        super(aVar);
        this.f9525e = a3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9524d = obj;
        this.f9526f |= Integer.MIN_VALUE;
        return this.f9525e.l(0L, null, this);
    }
}
