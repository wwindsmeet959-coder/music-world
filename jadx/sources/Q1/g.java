package Q1;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f2907c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.support.v4.media.session.b f2908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.support.v4.media.session.b f2909b;

    static {
        b bVar = b.f2897i;
        f2907c = new g(bVar, bVar);
    }

    public g(android.support.v4.media.session.b bVar, android.support.v4.media.session.b bVar2) {
        this.f2908a = bVar;
        this.f2909b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.a(this.f2908a, gVar.f2908a) && l.a(this.f2909b, gVar.f2909b);
    }

    public final int hashCode() {
        return this.f2909b.hashCode() + (this.f2908a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f2908a + ", height=" + this.f2909b + ')';
    }
}
