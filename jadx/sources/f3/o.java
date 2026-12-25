package f3;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p064q2.b f7924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f7925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMap f7926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f7928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f7929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7930j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, w2.a aVar) {
        super(aVar);
        this.f7929i = pVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f7928h = obj;
        this.f7930j |= Integer.MIN_VALUE;
        return p.a(this.f7929i, null, this);
    }
}
