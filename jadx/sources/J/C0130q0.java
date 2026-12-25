package J;

/* JADX INFO: renamed from: J.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0130q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0128p0 f2087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M0 f2089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2092f = true;

    public C0130q0(AbstractC0128p0 abstractC0128p0, Object obj, boolean z3, M0 m4, boolean z4) {
        this.f2087a = abstractC0128p0;
        this.f2088b = z3;
        this.f2089c = m4;
        this.f2090d = z4;
        this.f2091e = obj;
    }

    public final Object a() {
        if (this.f2088b) {
            return null;
        }
        Object obj = this.f2091e;
        if (obj != null) {
            return obj;
        }
        C0103d.z("Unexpected form of a provided value");
        throw null;
    }
}
