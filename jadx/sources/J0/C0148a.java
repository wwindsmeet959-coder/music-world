package J0;

import D0.C0048g;

/* JADX INFO: renamed from: J0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0148a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f2209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2210b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0148a(C0048g c0048g, int i4) {
        this.f2209a = c0048g;
        this.f2210b = i4;
    }

    @Override // J0.i
    public final void a(j jVar) {
        int i4 = jVar.f2243d;
        boolean z3 = i4 != -1;
        C0048g c0048g = this.f2209a;
        if (z3) {
            jVar.d(i4, jVar.f2244e, c0048g.f655a);
        } else {
            jVar.d(jVar.f2241b, jVar.f2242c, c0048g.f655a);
        }
        int i5 = jVar.f2241b;
        int i6 = jVar.f2242c;
        int i7 = i5 == i6 ? i6 : -1;
        int i8 = this.f2210b;
        int iC = E1.b.C(i8 > 0 ? (i7 + i8) - 1 : (i7 + i8) - c0048g.f655a.length(), 0, jVar.f2240a.b());
        jVar.f(iC, iC);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0148a)) {
            return false;
        }
        C0148a c0148a = (C0148a) obj;
        return E2.l.a(this.f2209a.f655a, c0148a.f2209a.f655a) && this.f2210b == c0148a.f2210b;
    }

    public final int hashCode() {
        return (this.f2209a.f655a.hashCode() * 31) + this.f2210b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f2209a.f655a);
        sb.append("', newCursorPosition=");
        return B.j.l(sb, this.f2210b, ')');
    }

    public C0148a(String str, int i4) {
        this(new C0048g(str, null, 6), i4);
    }
}
