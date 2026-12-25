package d3;

/* JADX INFO: loaded from: classes.dex */
public final class G extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G f7572c = new G(H.f7573a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        E2.l.e("<this>", jArr);
        return jArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        F f4 = (F) obj;
        E2.l.e("builder", f4);
        long jO = aVar.o(this.f7597b, i4);
        f4.b(f4.d() + 1);
        long[] jArr = f4.f7570a;
        int i5 = f4.f7571b;
        f4.f7571b = i5 + 1;
        jArr[i5] = jO;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        E2.l.e("<this>", jArr);
        F f4 = new F();
        f4.f7570a = jArr;
        f4.f7571b = jArr.length;
        f4.b(10);
        return f4;
    }

    @Override // d3.S
    public final Object j() {
        return new long[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        long[] jArr = (long[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", jArr);
        for (int i5 = 0; i5 < i4; i5++) {
            long j4 = jArr[i5];
            f3.r rVar = (f3.r) bVar;
            Q q4 = this.f7597b;
            E2.l.e("descriptor", q4);
            rVar.t(q4, i5);
            rVar.m(j4);
        }
    }
}
