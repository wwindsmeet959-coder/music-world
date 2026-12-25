package d3;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f7624c = new f0(g0.f7627a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        int[] iArr = ((p064q2.s) obj).f10144d;
        E2.l.e("$this$collectionSize", iArr);
        return iArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        e0 e0Var = (e0) obj;
        E2.l.e("builder", e0Var);
        int iU = aVar.l(this.f7597b, i4).u();
        e0Var.b(e0Var.d() + 1);
        int[] iArr = e0Var.f7620a;
        int i5 = e0Var.f7621b;
        e0Var.f7621b = i5 + 1;
        iArr[i5] = iU;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        int[] iArr = ((p064q2.s) obj).f10144d;
        E2.l.e("$this$toBuilder", iArr);
        e0 e0Var = new e0();
        e0Var.f7620a = iArr;
        e0Var.f7621b = iArr.length;
        e0Var.b(10);
        return e0Var;
    }

    @Override // d3.S
    public final Object j() {
        return new p064q2.s(new int[0]);
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        int[] iArr = ((p064q2.s) obj).f10144d;
        E2.l.e("encoder", bVar);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).v(this.f7597b, i5).i(iArr[i5]);
        }
    }
}
