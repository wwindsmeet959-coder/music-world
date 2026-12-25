package p035j1;

import u3.z;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f8618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z f8620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f8622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i f8623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8624j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, c cVar) {
        super(cVar);
        this.f8623i = iVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8622h = obj;
        this.f8624j |= Integer.MIN_VALUE;
        return this.f8623i.b(null, this);
    }
}
