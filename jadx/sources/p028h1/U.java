package p028h1;

import Y2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class U extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0603m f8064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f8065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0603m f8067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8068h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(C0603m c0603m, c cVar) {
        super(cVar);
        this.f8067g = c0603m;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8066f = obj;
        this.f8068h |= Integer.MIN_VALUE;
        return this.f8067g.k(this);
    }
}
