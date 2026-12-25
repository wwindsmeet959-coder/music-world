package I0;

import java.util.List;

/* JADX INFO: renamed from: I0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0087d extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0088e f1728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f1729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0084a f1730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0088e f1734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1735k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0087d(C0088e c0088e, w2.c cVar) {
        super(cVar);
        this.f1734j = c0088e;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f1733i = obj;
        this.f1735k |= Integer.MIN_VALUE;
        return this.f1734j.a(this);
    }
}
