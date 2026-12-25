package E2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends d implements i, L2.a, p064q2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f872k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(int i4, Class cls, String str, String str2, int i5) {
        this(i4, i5, cls, c.f860d, str, str2);
    }

    @Override // E2.d
    public final L2.a d() {
        x.f882a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.f864g.equals(jVar.f864g) && this.f865h.equals(jVar.f865h) && this.f872k == jVar.f872k && this.f871j == jVar.f871j && l.a(this.f862e, jVar.f862e) && e().equals(jVar.e());
        }
        if (!(obj instanceof j)) {
            return false;
        }
        L2.a aVar = this.f861d;
        if (aVar == null) {
            d();
            this.f861d = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    @Override // E2.i
    public final int getArity() {
        return this.f871j;
    }

    public final int hashCode() {
        e();
        return this.f865h.hashCode() + B.j.b(e().hashCode() * 31, 31, this.f864g);
    }

    public final String toString() {
        L2.a aVar = this.f861d;
        if (aVar == null) {
            d();
            this.f861d = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f864g;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : B.j.k("function ", str, " (Kotlin reflection is not available)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public j(int i4, int i5, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f871j = i4;
        this.f872k = 0;
    }
}
