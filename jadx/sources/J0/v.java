package J0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2270b;

    public v(int i4, int i5) {
        this.f2269a = i4;
        this.f2270b = i5;
    }

    @Override // J0.i
    public final void a(j jVar) {
        int iC = E1.b.C(this.f2269a, 0, jVar.f2240a.b());
        int iC2 = E1.b.C(this.f2270b, 0, jVar.f2240a.b());
        if (iC < iC2) {
            jVar.f(iC, iC2);
        } else {
            jVar.f(iC2, iC);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f2269a == vVar.f2269a && this.f2270b == vVar.f2270b;
    }

    public final int hashCode() {
        return (this.f2269a * 31) + this.f2270b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f2269a);
        sb.append(", end=");
        return B.j.l(sb, this.f2270b, ')');
    }
}
