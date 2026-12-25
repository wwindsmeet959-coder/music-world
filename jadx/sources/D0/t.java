package D0;

import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0.n f705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O0.e f707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O0.o f710i;

    public t(int i4, int i5, long j4, O0.n nVar, v vVar, O0.e eVar, int i6, int i7, O0.o oVar) {
        this.f702a = i4;
        this.f703b = i5;
        this.f704c = j4;
        this.f705d = nVar;
        this.f706e = vVar;
        this.f707f = eVar;
        this.f708g = i6;
        this.f709h = i7;
        this.f710i = oVar;
        if (P0.m.a(j4, P0.m.f2776c) || P0.m.c(j4) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + P0.m.c(j4) + ')').toString());
    }

    public final t a(t tVar) {
        if (tVar == null) {
            return this;
        }
        return u.a(this, tVar.f702a, tVar.f703b, tVar.f704c, tVar.f705d, tVar.f706e, tVar.f707f, tVar.f708g, tVar.f709h, tVar.f710i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return O0.g.a(this.f702a, tVar.f702a) && O0.i.a(this.f703b, tVar.f703b) && P0.m.a(this.f704c, tVar.f704c) && E2.l.a(this.f705d, tVar.f705d) && E2.l.a(this.f706e, tVar.f706e) && E2.l.a(this.f707f, tVar.f707f) && this.f708g == tVar.f708g && android.support.v4.media.session.b.J(this.f709h, tVar.f709h) && E2.l.a(this.f710i, tVar.f710i);
    }

    public final int hashCode() {
        int iA = AbstractC0649j.a(this.f703b, Integer.hashCode(this.f702a) * 31, 31);
        P0.n[] nVarArr = P0.m.f2775b;
        int iC = p046m0.a.c(iA, this.f704c, 31);
        O0.n nVar = this.f705d;
        int iHashCode = (iC + (nVar != null ? nVar.hashCode() : 0)) * 31;
        v vVar = this.f706e;
        int iHashCode2 = (iHashCode + (vVar != null ? vVar.hashCode() : 0)) * 31;
        O0.e eVar = this.f707f;
        int iA2 = AbstractC0649j.a(this.f709h, AbstractC0649j.a(this.f708g, (iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31, 31), 31);
        O0.o oVar = this.f710i;
        return iA2 + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) O0.g.b(this.f702a)) + ", textDirection=" + ((Object) O0.i.b(this.f703b)) + ", lineHeight=" + ((Object) P0.m.d(this.f704c)) + ", textIndent=" + this.f705d + ", platformStyle=" + this.f706e + ", lineHeightStyle=" + this.f707f + ", lineBreak=" + ((Object) p3.l.a0(this.f708g)) + ", hyphens=" + ((Object) android.support.v4.media.session.b.a0(this.f709h)) + ", textMotion=" + this.f710i + ')';
    }
}
