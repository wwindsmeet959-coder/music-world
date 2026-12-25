package J0;

/* JADX INFO: loaded from: classes.dex */
public final class t implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2266b;

    public t(int i4, int i5) {
        this.f2265a = i4;
        this.f2266b = i5;
    }

    @Override // J0.i
    public final void a(j jVar) {
        if (jVar.f2243d != -1) {
            jVar.f2243d = -1;
            jVar.f2244e = -1;
        }
        F0.f fVar = jVar.f2240a;
        int iC = E1.b.C(this.f2265a, 0, fVar.b());
        int iC2 = E1.b.C(this.f2266b, 0, fVar.b());
        if (iC != iC2) {
            if (iC < iC2) {
                jVar.e(iC, iC2);
            } else {
                jVar.e(iC2, iC);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f2265a == tVar.f2265a && this.f2266b == tVar.f2266b;
    }

    public final int hashCode() {
        return (this.f2265a * 31) + this.f2266b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f2265a);
        sb.append(", end=");
        return B.j.l(sb, this.f2266b, ')');
    }
}
