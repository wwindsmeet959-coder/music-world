package I0;

/* JADX INFO: renamed from: I0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0096m implements InterfaceC0094k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0085b f1749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f1750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A.A f1751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f1752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A.G f1753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A.J f1754f;

    public C0096m(C0085b c0085b, C0086c c0086c) {
        A.A a3 = n.f1755a;
        r rVar = new r(n.f1756b);
        A.G g4 = new A.G(4);
        this.f1749a = c0085b;
        this.f1750b = c0086c;
        this.f1751c = a3;
        this.f1752d = rVar;
        this.f1753e = g4;
        this.f1754f = new A.J(4, this);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final M a(J j4) {
        M m4;
        A.A a3 = this.f1751c;
        A.w wVar = new A.w(this, j4, 3);
        synchronized (((E) a3.f1e)) {
            m4 = (M) ((H0.b) a3.f2f).a(j4);
            if (m4 == null) {
                try {
                    m4 = (M) wVar.invoke(new A.w(a3, j4, 4));
                    synchronized (((E) a3.f1e)) {
                        if (((H0.b) a3.f2f).a(j4) == null && m4.b()) {
                            ((H0.b) a3.f2f).b(j4, m4);
                        }
                    }
                } catch (Exception e4) {
                    throw new IllegalStateException("Could not load font", e4);
                }
            } else if (!m4.b()) {
                m4 = (M) wVar.invoke(new A.w(a3, j4, 4));
                synchronized (((E) a3.f1e)) {
                    if (((H0.b) a3.f2f).a(j4) == null) {
                        ((H0.b) a3.f2f).b(j4, m4);
                    }
                }
            }
        }
        return m4;
    }

    public final M b(AbstractC0095l abstractC0095l, y yVar, int i4, int i5) {
        D d4 = this.f1750b;
        d4.getClass();
        y yVarA = d4.a(yVar);
        this.f1749a.getClass();
        return a(new J(abstractC0095l, yVarA, i4, i5, null));
    }
}
