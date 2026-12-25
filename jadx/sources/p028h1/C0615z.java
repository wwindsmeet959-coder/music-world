package p028h1;

import w2.c;

/* JADX INFO: renamed from: h1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0615z extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P f8165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ P f8168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8169h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0615z(P p4, c cVar) {
        super(cVar);
        this.f8168g = p4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8167f = obj;
        this.f8169h |= Integer.MIN_VALUE;
        return this.f8168g.g(this);
    }
}
