package d3;

/* JADX INFO: renamed from: d3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0581p extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0581p f7654c = new C0581p(C0582q.f7655a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        E2.l.e("<this>", dArr);
        return dArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        C0580o c0580o = (C0580o) obj;
        E2.l.e("builder", c0580o);
        double dJ = aVar.j(this.f7597b, i4);
        c0580o.b(c0580o.d() + 1);
        double[] dArr = c0580o.f7650a;
        int i5 = c0580o.f7651b;
        c0580o.f7651b = i5 + 1;
        dArr[i5] = dJ;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        E2.l.e("<this>", dArr);
        C0580o c0580o = new C0580o();
        c0580o.f7650a = dArr;
        c0580o.f7651b = dArr.length;
        c0580o.b(10);
        return c0580o;
    }

    @Override // d3.S
    public final Object j() {
        return new double[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        double[] dArr = (double[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", dArr);
        for (int i5 = 0; i5 < i4; i5++) {
            double d4 = dArr[i5];
            f3.r rVar = (f3.r) bVar;
            Q q4 = this.f7597b;
            E2.l.e("descriptor", q4);
            rVar.t(q4, i5);
            rVar.e(d4);
        }
    }
}
