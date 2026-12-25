package p028h1;

import E2.w;
import w2.c;

/* JADX INFO: renamed from: h1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0600j extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f8115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public P f8116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f8117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0601k f8118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8119k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0600j(C0601k c0601k, c cVar) {
        super(cVar);
        this.f8118j = c0601k;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8117i = obj;
        this.f8119k |= Integer.MIN_VALUE;
        return this.f8118j.a(null, this);
    }
}
