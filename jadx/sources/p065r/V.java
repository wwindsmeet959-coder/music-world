package p065r;

import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class V extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W f10336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W f10338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10339g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(W w3, c cVar) {
        super(cVar);
        this.f10338f = w3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10337e = obj;
        this.f10339g |= Integer.MIN_VALUE;
        return this.f10338f.d(this);
    }
}
