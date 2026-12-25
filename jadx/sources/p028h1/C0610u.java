package p028h1;

import Q2.C0170n;
import w2.c;

/* JADX INFO: renamed from: h1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0610u extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P f8150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0170n f8151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f8152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P f8153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8154i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0610u(P p4, c cVar) {
        super(cVar);
        this.f8153h = p4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8152g = obj;
        this.f8154i |= Integer.MIN_VALUE;
        return P.c(this.f8153h, null, this);
    }
}
