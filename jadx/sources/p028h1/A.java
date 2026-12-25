package p028h1;

import p079u2.d;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class A extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P f7983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f7984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f7986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P f7987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7988i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(P p4, d dVar) {
        super(dVar);
        this.f7987h = p4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f7986g = obj;
        this.f7988i |= Integer.MIN_VALUE;
        return P.d(this.f7987h, false, this);
    }
}
