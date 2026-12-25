package J0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2239b;

    public h(int i4, int i5) {
        this.f2238a = i4;
        this.f2239b = i5;
        if (i4 < 0 || i5 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i4 + " and " + i5 + " respectively.").toString());
        }
    }

    @Override // J0.i
    public final void a(j jVar) {
        int i4 = 0;
        for (int i5 = 0; i5 < this.f2238a; i5++) {
            int i6 = i4 + 1;
            int i7 = jVar.f2241b;
            if (i7 <= i6) {
                i4 = i7;
                break;
            }
            i4 = (Character.isHighSurrogate(jVar.b((i7 - i6) + (-1))) && Character.isLowSurrogate(jVar.b(jVar.f2241b - i6))) ? i4 + 2 : i6;
        }
        int iB = 0;
        for (int i8 = 0; i8 < this.f2239b; i8++) {
            int i9 = iB + 1;
            int i10 = jVar.f2242c + i9;
            F0.f fVar = jVar.f2240a;
            if (i10 >= fVar.b()) {
                iB = fVar.b() - jVar.f2242c;
                break;
            }
            iB = (Character.isHighSurrogate(jVar.b((jVar.f2242c + i9) + (-1))) && Character.isLowSurrogate(jVar.b(jVar.f2242c + i9))) ? iB + 2 : i9;
        }
        int i11 = jVar.f2242c;
        jVar.a(i11, iB + i11);
        int i12 = jVar.f2241b;
        jVar.a(i12 - i4, i12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f2238a == hVar.f2238a && this.f2239b == hVar.f2239b;
    }

    public final int hashCode() {
        return (this.f2238a * 31) + this.f2239b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f2238a);
        sb.append(", lengthAfterCursor=");
        return B.j.l(sb, this.f2239b, ')');
    }
}
