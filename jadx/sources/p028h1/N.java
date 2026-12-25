package p028h1;

import E2.u;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class N extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f8036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f8038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8039g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(P p4, c cVar) {
        super(cVar);
        this.f8038f = p4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8037e = obj;
        this.f8039g |= Integer.MIN_VALUE;
        return this.f8038f.i(null, false, this);
    }
}
