package p015e0;

import E2.l;
import P0.b;
import P0.k;
import p005b0.f;
import p009c0.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f7675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f7676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f7677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7678d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f7675a, aVar.f7675a) && this.f7676b == aVar.f7676b && l.a(this.f7677c, aVar.f7677c) && f.a(this.f7678d, aVar.f7678d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f7678d) + ((this.f7677c.hashCode() + ((this.f7676b.hashCode() + (this.f7675a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f7675a + ", layoutDirection=" + this.f7676b + ", canvas=" + this.f7677c + ", size=" + ((Object) f.g(this.f7678d)) + ')';
    }
}
