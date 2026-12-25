package p076u;

import D2.e;
import p057p.j0;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class s extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f11074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f11075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f11076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f11077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f11078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11079i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar, c cVar) {
        super(cVar);
        this.f11078h = wVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f11077g = obj;
        this.f11079i |= Integer.MIN_VALUE;
        return this.f11078h.b(null, null, this);
    }
}
