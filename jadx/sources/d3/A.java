package d3;

/* JADX INFO: loaded from: classes.dex */
public final class A extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f7560c = new A(B.f7561a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        E2.l.e("<this>", iArr);
        return iArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        C0590z c0590z = (C0590z) obj;
        E2.l.e("builder", c0590z);
        int iV = aVar.v(this.f7597b, i4);
        c0590z.b(c0590z.d() + 1);
        int[] iArr = c0590z.f7671a;
        int i5 = c0590z.f7672b;
        c0590z.f7672b = i5 + 1;
        iArr[i5] = iV;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        E2.l.e("<this>", iArr);
        C0590z c0590z = new C0590z();
        c0590z.f7671a = iArr;
        c0590z.f7672b = iArr.length;
        c0590z.b(10);
        return c0590z;
    }

    @Override // d3.S
    public final Object j() {
        return new int[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        int[] iArr = (int[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", iArr);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).w(i5, iArr[i5], this.f7597b);
        }
    }
}
