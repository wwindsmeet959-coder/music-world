package P1;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f2877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f2878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H1.f f2879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N1.b f2880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2883g;

    public p(Drawable drawable, i iVar, H1.f fVar, N1.b bVar, String str, boolean z3, boolean z4) {
        this.f2877a = drawable;
        this.f2878b = iVar;
        this.f2879c = fVar;
        this.f2880d = bVar;
        this.f2881e = str;
        this.f2882f = z3;
        this.f2883g = z4;
    }

    @Override // P1.j
    public final i a() {
        return this.f2878b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (E2.l.a(this.f2877a, pVar.f2877a)) {
                if (E2.l.a(this.f2878b, pVar.f2878b) && this.f2879c == pVar.f2879c && E2.l.a(this.f2880d, pVar.f2880d) && E2.l.a(this.f2881e, pVar.f2881e) && this.f2882f == pVar.f2882f && this.f2883g == pVar.f2883g) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f2879c.hashCode() + ((this.f2878b.hashCode() + (this.f2877a.hashCode() * 31)) * 31)) * 31;
        N1.b bVar = this.f2880d;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f2881e;
        return Boolean.hashCode(this.f2883g) + p046m0.a.b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f2882f);
    }
}
