package p050n0;

import I0.C0091h;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0091h f9117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9118f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C0091h c0091h, c cVar) {
        super(cVar);
        this.f9117e = c0091h;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9116d = obj;
        this.f9118f |= Integer.MIN_VALUE;
        return this.f9117e.g(0L, this);
    }
}
