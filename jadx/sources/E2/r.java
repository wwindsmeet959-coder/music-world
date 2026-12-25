package E2;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends d implements L2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f876j;

    public r(Object obj, Class cls, String str, String str2, int i4) {
        super(obj, cls, str, str2, (i4 & 1) == 1);
        this.f876j = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            return e().equals(rVar.e()) && this.f864g.equals(rVar.f864g) && this.f865h.equals(rVar.f865h) && l.a(this.f862e, rVar.f862e);
        }
        if (obj instanceof L2.e) {
            return obj.equals(g());
        }
        return false;
    }

    public final L2.a g() {
        if (this.f876j) {
            return this;
        }
        L2.a aVar = this.f861d;
        if (aVar != null) {
            return aVar;
        }
        L2.a aVarD = d();
        this.f861d = aVarD;
        return aVarD;
    }

    public final int hashCode() {
        return this.f865h.hashCode() + B.j.b(e().hashCode() * 31, 31, this.f864g);
    }

    public final String toString() {
        L2.a aVarG = g();
        return aVarG != this ? aVarG.toString() : B.j.n(new StringBuilder("property "), this.f864g, " (Kotlin reflection is not available)");
    }
}
