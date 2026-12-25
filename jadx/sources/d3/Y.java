package d3;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y f7606c = new Y(Z.f7607a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        E2.l.e("<this>", sArr);
        return sArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        X x3 = (X) obj;
        E2.l.e("builder", x3);
        short s3 = aVar.s(this.f7597b, i4);
        x3.b(x3.d() + 1);
        short[] sArr = x3.f7604a;
        int i5 = x3.f7605b;
        x3.f7605b = i5 + 1;
        sArr[i5] = s3;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        E2.l.e("<this>", sArr);
        X x3 = new X();
        x3.f7604a = sArr;
        x3.f7605b = sArr.length;
        x3.b(10);
        return x3;
    }

    @Override // d3.S
    public final Object j() {
        return new short[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        short[] sArr = (short[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", sArr);
        for (int i5 = 0; i5 < i4; i5++) {
            short s3 = sArr[i5];
            f3.r rVar = (f3.r) bVar;
            Q q4 = this.f7597b;
            E2.l.e("descriptor", q4);
            rVar.t(q4, i5);
            rVar.f(s3);
        }
    }
}
