package d3;

/* JADX INFO: renamed from: d3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0577l extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0577l f7641c = new C0577l(C0578m.f7643a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        E2.l.e("<this>", cArr);
        return cArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        C0576k c0576k = (C0576k) obj;
        E2.l.e("builder", c0576k);
        char cB = aVar.B(this.f7597b, i4);
        c0576k.b(c0576k.d() + 1);
        char[] cArr = c0576k.f7637a;
        int i5 = c0576k.f7638b;
        c0576k.f7638b = i5 + 1;
        cArr[i5] = cB;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        E2.l.e("<this>", cArr);
        C0576k c0576k = new C0576k();
        c0576k.f7637a = cArr;
        c0576k.f7638b = cArr.length;
        c0576k.b(10);
        return c0576k;
    }

    @Override // d3.S
    public final Object j() {
        return new char[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        char[] cArr = (char[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", cArr);
        for (int i5 = 0; i5 < i4; i5++) {
            char c4 = cArr[i5];
            f3.r rVar = (f3.r) bVar;
            Q q4 = this.f7597b;
            E2.l.e("descriptor", q4);
            rVar.t(q4, i5);
            rVar.n(c4);
        }
    }
}
