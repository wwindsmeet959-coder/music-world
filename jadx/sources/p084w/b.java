package p084w;

import p005b0.d;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f12174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f12175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f12178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f12179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12180j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, c cVar2) {
        super(cVar2);
        this.f12179i = cVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f12178h = obj;
        this.f12180j |= Integer.MIN_VALUE;
        return this.f12179i.a(null, this);
    }
}
