package p028h1;

import E2.w;
import java.io.Serializable;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class D extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f7997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Serializable f7999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f8000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f8003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f8004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8005l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(P p4, c cVar) {
        super(cVar);
        this.f8004k = p4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8003j = obj;
        this.f8005l |= Integer.MIN_VALUE;
        return P.e(this.f8004k, false, this);
    }
}
