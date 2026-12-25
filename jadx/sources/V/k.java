package V;

/* JADX INFO: loaded from: classes.dex */
public final class k implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f3685b;

    public k(q qVar, q qVar2) {
        this.f3684a = qVar;
        this.f3685b = qVar2;
    }

    @Override // V.q
    public final Object a(Object obj, D2.e eVar) {
        return this.f3685b.a(this.f3684a.a(obj, eVar), eVar);
    }

    @Override // V.q
    public final boolean b(D2.c cVar) {
        return this.f3684a.b(cVar) && this.f3685b.b(cVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (E2.l.a(this.f3684a, kVar.f3684a) && E2.l.a(this.f3685b, kVar.f3685b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f3685b.hashCode() * 31) + this.f3684a.hashCode();
    }

    public final String toString() {
        return B.j.m(new StringBuilder("["), (String) a("", j.f3683e), ']');
    }
}
