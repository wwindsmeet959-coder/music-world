package p035j1;

import u3.D;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f8595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D f8596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f8598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8599h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, c cVar2) {
        super(cVar2);
        this.f8598g = cVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8597f = obj;
        this.f8599h |= Integer.MIN_VALUE;
        return c.a(this.f8598g, this);
    }
}
