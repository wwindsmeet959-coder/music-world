package B0;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D2.e f346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f347c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(String str, D2.e eVar) {
        this.f345a = str;
        this.f346b = eVar;
    }

    public final void a(i iVar, Object obj) {
        iVar.g(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f345a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 java.lang.String), (wrap B0.p:0x0000: SGET  A[WRAPPED] (LINE:4) B0.p.p B0.p) A[MD:(java.lang.String, D2.e):void (m)] (LINE:5) call: B0.t.<init>(java.lang.String, D2.e):void type: THIS */
    public /* synthetic */ t(String str) {
        this(str, p.f311p);
    }

    public t(String str, boolean z3, D2.e eVar) {
        this(str, eVar);
        this.f347c = z3;
    }
}
