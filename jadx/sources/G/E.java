package G;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p086x.d f1059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p086x.d f1060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p086x.d f1061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p086x.d f1062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p086x.d f1063e;

    public E() {
        p086x.d dVar = D.f1054a;
        p086x.d dVar2 = D.f1055b;
        p086x.d dVar3 = D.f1056c;
        p086x.d dVar4 = D.f1057d;
        p086x.d dVar5 = D.f1058e;
        this.f1059a = dVar;
        this.f1060b = dVar2;
        this.f1061c = dVar3;
        this.f1062d = dVar4;
        this.f1063e = dVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e4 = (E) obj;
        return E2.l.a(this.f1059a, e4.f1059a) && E2.l.a(this.f1060b, e4.f1060b) && E2.l.a(this.f1061c, e4.f1061c) && E2.l.a(this.f1062d, e4.f1062d) && E2.l.a(this.f1063e, e4.f1063e);
    }

    public final int hashCode() {
        return this.f1063e.hashCode() + ((this.f1062d.hashCode() + ((this.f1061c.hashCode() + ((this.f1060b.hashCode() + (this.f1059a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f1059a + ", small=" + this.f1060b + ", medium=" + this.f1061c + ", large=" + this.f1062d + ", extraLarge=" + this.f1063e + ')';
    }
}
