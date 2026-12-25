package T2;

/* JADX INFO: renamed from: T2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0196j extends w2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0197k f3479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC0193g f3481h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0196j(C0197k c0197k, p079u2.d dVar) {
        super(dVar);
        this.f3479f = c0197k;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f3477d = obj;
        this.f3478e |= Integer.MIN_VALUE;
        return this.f3479f.collect(null, this);
    }
}
