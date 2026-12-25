package F1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f1023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P1.a f1024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public P1.i f1025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f1026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f1027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l f1029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1030k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, w2.c cVar) {
        super(cVar);
        this.f1029j = lVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f1028i = obj;
        this.f1030k |= Integer.MIN_VALUE;
        return l.a(this.f1029j, null, 0, this);
    }
}
