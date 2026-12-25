package p035j1;

import u3.C;
import u3.u;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f8631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f8632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C f8633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f8634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k f8635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8636i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, c cVar) {
        super(cVar);
        this.f8635h = kVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8634g = obj;
        this.f8636i |= Integer.MIN_VALUE;
        return this.f8635h.b(null, this);
    }
}
