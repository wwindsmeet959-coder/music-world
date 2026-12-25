package p028h1;

import w2.c;

/* JADX INFO: renamed from: h1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0599i extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0603m f8108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0603m f8110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8111g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0599i(C0603m c0603m, c cVar) {
        super(cVar);
        this.f8110f = c0603m;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8109e = obj;
        this.f8111g |= Integer.MIN_VALUE;
        return this.f8110f.b(this);
    }
}
