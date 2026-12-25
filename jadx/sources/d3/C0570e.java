package d3;

/* JADX INFO: renamed from: d3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0570e extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0570e f7619c = new C0570e(C0571f.f7622a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        E2.l.e("<this>", zArr);
        return zArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        C0569d c0569d = (C0569d) obj;
        E2.l.e("builder", c0569d);
        boolean zE = aVar.e(this.f7597b, i4);
        c0569d.b(c0569d.d() + 1);
        boolean[] zArr = c0569d.f7615a;
        int i5 = c0569d.f7616b;
        c0569d.f7616b = i5 + 1;
        zArr[i5] = zE;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        E2.l.e("<this>", zArr);
        C0569d c0569d = new C0569d();
        c0569d.f7615a = zArr;
        c0569d.f7616b = zArr.length;
        c0569d.b(10);
        return c0569d;
    }

    @Override // d3.S
    public final Object j() {
        return new boolean[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        boolean[] zArr = (boolean[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", zArr);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).s(this.f7597b, i5, zArr[i5]);
        }
    }
}
