package J0;

import D0.C0048g;

/* JADX INFO: loaded from: classes.dex */
public final class u implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f2267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2268b;

    public u(String str, int i4) {
        this.f2267a = new C0048g(str, null, 6);
        this.f2268b = i4;
    }

    @Override // J0.i
    public final void a(j jVar) {
        int i4 = jVar.f2243d;
        boolean z3 = i4 != -1;
        C0048g c0048g = this.f2267a;
        if (z3) {
            jVar.d(i4, jVar.f2244e, c0048g.f655a);
            String str = c0048g.f655a;
            if (str.length() > 0) {
                jVar.e(i4, str.length() + i4);
            }
        } else {
            int i5 = jVar.f2241b;
            jVar.d(i5, jVar.f2242c, c0048g.f655a);
            String str2 = c0048g.f655a;
            if (str2.length() > 0) {
                jVar.e(i5, str2.length() + i5);
            }
        }
        int i6 = jVar.f2241b;
        int i7 = jVar.f2242c;
        int i8 = i6 == i7 ? i7 : -1;
        int i9 = this.f2268b;
        int iC = E1.b.C(i9 > 0 ? (i8 + i9) - 1 : (i8 + i9) - c0048g.f655a.length(), 0, jVar.f2240a.b());
        jVar.f(iC, iC);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return E2.l.a(this.f2267a.f655a, uVar.f2267a.f655a) && this.f2268b == uVar.f2268b;
    }

    public final int hashCode() {
        return (this.f2267a.f655a.hashCode() * 31) + this.f2268b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f2267a.f655a);
        sb.append("', newCursorPosition=");
        return B.j.l(sb, this.f2268b, ')');
    }
}
