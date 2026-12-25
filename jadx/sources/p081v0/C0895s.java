package p081v0;

import p083v2.a;
import w2.c;

/* JADX INFO: renamed from: v0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0895s extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0897t f12001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12002f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0895s(C0897t c0897t, c cVar) {
        super(cVar);
        this.f12001e = c0897t;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f12000d = obj;
        this.f12002f |= Integer.MIN_VALUE;
        this.f12001e.I(null, this);
        return a.f12117d;
    }
}
