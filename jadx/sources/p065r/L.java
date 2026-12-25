package p065r;

import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class L extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0727n0 f10265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0739u f10266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10269h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(C0727n0 c0727n0, c cVar) {
        super(cVar);
        this.f10268g = c0727n0;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10267f = obj;
        this.f10269h |= Integer.MIN_VALUE;
        return C0727n0.N0(this.f10268g, null, this);
    }
}
