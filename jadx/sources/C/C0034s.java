package C;

/* JADX INFO: renamed from: C.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0034s implements InterfaceC0027k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0034s f525b = new C0034s(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0034s f526c = new C0034s(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f527d = new r(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f528e = new r(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f529f = new r(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f530g = new r(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f531a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [C.s.<clinit>():void] */
    public /* synthetic */ C0034s(int i4) {
        this.f531a = i4;
    }

    @Override // C.InterfaceC0027k
    public long a(C0031o c0031o, int i4) {
        switch (this.f531a) {
            case 0:
                String str = ((D0.G) c0031o.f517e).f615a.f605a.f655a;
                return p046m0.d.p(p090y.X.r(str, i4), p090y.X.q(str, i4));
            default:
                return ((D0.G) c0031o.f517e).k(i4);
        }
    }
}
