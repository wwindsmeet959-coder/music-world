package p081v0;

import p083v2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class O extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f11790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f11791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11792f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(Q q4, c cVar) {
        super(cVar);
        this.f11791e = q4;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f11790d = obj;
        this.f11792f |= Integer.MIN_VALUE;
        this.f11791e.a(null, this);
        return a.f12117d;
    }
}
