package J0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2237b;

    public g(int i4, int i5) {
        this.f2236a = i4;
        this.f2237b = i5;
        if (i4 < 0 || i5 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i4 + " and " + i5 + " respectively.").toString());
        }
    }

    @Override // J0.i
    public final void a(j jVar) {
        int i4 = jVar.f2242c;
        int i5 = this.f2237b;
        int iB = i4 + i5;
        int i6 = (i4 ^ iB) & (i5 ^ iB);
        F0.f fVar = jVar.f2240a;
        if (i6 < 0) {
            iB = fVar.b();
        }
        jVar.a(jVar.f2242c, Math.min(iB, fVar.b()));
        int i7 = jVar.f2241b;
        int i8 = this.f2236a;
        int i9 = i7 - i8;
        if (((i7 ^ i9) & (i8 ^ i7)) < 0) {
            i9 = 0;
        }
        jVar.a(Math.max(0, i9), jVar.f2241b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f2236a == gVar.f2236a && this.f2237b == gVar.f2237b;
    }

    public final int hashCode() {
        return (this.f2236a * 31) + this.f2237b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f2236a);
        sb.append(", lengthAfterCursor=");
        return B.j.l(sb, this.f2237b, ')');
    }
}
