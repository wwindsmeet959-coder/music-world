package d3;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0 f7634c = new i0(j0.f7635a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        long[] jArr = ((p064q2.u) obj).f10146d;
        E2.l.e("$this$collectionSize", jArr);
        return jArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        h0 h0Var = (h0) obj;
        E2.l.e("builder", h0Var);
        long jD = aVar.l(this.f7597b, i4).d();
        h0Var.b(h0Var.d() + 1);
        long[] jArr = h0Var.f7630a;
        int i5 = h0Var.f7631b;
        h0Var.f7631b = i5 + 1;
        jArr[i5] = jD;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        long[] jArr = ((p064q2.u) obj).f10146d;
        E2.l.e("$this$toBuilder", jArr);
        h0 h0Var = new h0();
        h0Var.f7630a = jArr;
        h0Var.f7631b = jArr.length;
        h0Var.b(10);
        return h0Var;
    }

    @Override // d3.S
    public final Object j() {
        return new p064q2.u(new long[0]);
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        long[] jArr = ((p064q2.u) obj).f10146d;
        E2.l.e("encoder", bVar);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).v(this.f7597b, i5).m(jArr[i5]);
        }
    }
}
