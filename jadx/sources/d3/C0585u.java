package d3;

/* JADX INFO: renamed from: d3.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0585u extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0585u f7666c = new C0585u(C0586v.f7667a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        E2.l.e("<this>", fArr);
        return fArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        C0584t c0584t = (C0584t) obj;
        E2.l.e("builder", c0584t);
        float fC = aVar.C(this.f7597b, i4);
        c0584t.b(c0584t.d() + 1);
        float[] fArr = c0584t.f7664a;
        int i5 = c0584t.f7665b;
        c0584t.f7665b = i5 + 1;
        fArr[i5] = fC;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        E2.l.e("<this>", fArr);
        C0584t c0584t = new C0584t();
        c0584t.f7664a = fArr;
        c0584t.f7665b = fArr.length;
        c0584t.b(10);
        return c0584t;
    }

    @Override // d3.S
    public final Object j() {
        return new float[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        float[] fArr = (float[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", fArr);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).u(this.f7597b, i5, fArr[i5]);
        }
    }
}
