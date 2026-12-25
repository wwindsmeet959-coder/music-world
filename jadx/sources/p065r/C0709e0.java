package p065r;

import f3.d;
import w2.c;

/* JADX INFO: renamed from: r.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0709e0 extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f10384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10385g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0709e0(d dVar, c cVar) {
        super(cVar);
        this.f10384f = dVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10383e = obj;
        this.f10385g |= Integer.MIN_VALUE;
        return this.f10384f.d(0L, 0L, this);
    }
}
