package C;

/* JADX INFO: renamed from: C.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0035t extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0031o f532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S f535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f536i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0035t(C0031o c0031o, int i4, int i5, S s3, p064q2.f fVar) {
        super(0);
        this.f532e = c0031o;
        this.f533f = i4;
        this.f534g = i5;
        this.f535h = s3;
        this.f536i = fVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, q2.f] */
    @Override // D2.a
    public final Object a() {
        int iIntValue = ((Number) this.f536i.getValue()).intValue();
        S s3 = this.f535h;
        boolean z3 = s3.c() == 1;
        C0031o c0031o = this.f532e;
        D0.G g4 = (D0.G) c0031o.f517e;
        int i4 = this.f533f;
        long jK = g4.k(i4);
        int i5 = D0.I.f626c;
        int iH = (int) (jK >> 32);
        int iE = g4.e(iH);
        int i6 = g4.f616b.f682f;
        if (iE != iIntValue) {
            iH = iIntValue >= i6 ? g4.h(i6 - 1) : g4.h(iIntValue);
        }
        int iD = (int) (jK & 4294967295L);
        if (g4.e(iD) != iIntValue) {
            iD = iIntValue >= i6 ? g4.d(i6 - 1, false) : g4.d(iIntValue, false);
        }
        int i7 = this.f534g;
        if (iH == i7) {
            return c0031o.a(iD);
        }
        if (iD == i7) {
            return c0031o.a(iH);
        }
        if (!(s3.f403b ^ z3) ? i4 >= iH : i4 > iD) {
            iH = iD;
        }
        return c0031o.a(iH);
    }
}
