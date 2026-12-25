package p050n0;

import I0.C0091h;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0091h f9114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9115f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C0091h c0091h, c cVar) {
        super(cVar);
        this.f9114e = c0091h;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f9113d = obj;
        this.f9115f |= Integer.MIN_VALUE;
        return this.f9114e.f(0L, 0L, this);
    }
}
