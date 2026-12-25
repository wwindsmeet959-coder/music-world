package p065r;

import p068s.b;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class K extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0727n0 f10258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0737t f10259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f10260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10263i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(C0727n0 c0727n0, c cVar) {
        super(cVar);
        this.f10262h = c0727n0;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10261g = obj;
        this.f10263i |= Integer.MIN_VALUE;
        return C0727n0.M0(this.f10262h, null, this);
    }
}
