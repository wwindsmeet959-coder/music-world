package p065r;

import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class J extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0727n0 f10252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10255g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(C0727n0 c0727n0, c cVar) {
        super(cVar);
        this.f10254f = c0727n0;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10253e = obj;
        this.f10255g |= Integer.MIN_VALUE;
        return C0727n0.L0(this.f10254f, this);
    }
}
