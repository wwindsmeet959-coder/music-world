package J;

/* JADX INFO: renamed from: J.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0146z extends AbstractC0128p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2175b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2176c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0146z(M0 m4, D2.a aVar) {
        super(aVar);
        this.f2176c = m4;
    }

    @Override // J.AbstractC0128p0
    public final C0130q0 a(Object obj) {
        switch (this.f2175b) {
            case 0:
                return new C0130q0(this, obj, obj == null, null, true);
            default:
                return new C0130q0(this, obj, obj == null, (M0) this.f2176c, true);
        }
    }

    @Override // J.AbstractC0128p0
    public a1 b() {
        switch (this.f2175b) {
            case 0:
                return (A) this.f2176c;
            default:
                return super.b();
        }
    }

    public C0146z() {
        super(C0097a.f1984g);
        this.f2176c = new A();
    }
}
