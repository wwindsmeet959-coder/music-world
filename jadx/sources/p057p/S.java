package p057p;

import p068s.f;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class S extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W f9797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f9798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W f9800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9801h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(W w3, c cVar) {
        super(cVar);
        this.f9800g = w3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9799f = obj;
        this.f9801h |= Integer.MIN_VALUE;
        return W.I0(this.f9800g, this);
    }
}
