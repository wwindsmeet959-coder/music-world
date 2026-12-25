package p065r;

import E2.v;
import w2.c;

/* JADX INFO: renamed from: r.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0733q0 extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f10478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0744w0 f10480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10481g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0733q0(C0744w0 c0744w0, c cVar) {
        super(cVar);
        this.f10480f = c0744w0;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10479e = obj;
        this.f10481g |= Integer.MIN_VALUE;
        return this.f10480f.b(0L, this);
    }
}
