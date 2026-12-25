package d3;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f7642c = new l0(m0.f7645a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        short[] sArr = ((p064q2.x) obj).f10149d;
        E2.l.e("$this$collectionSize", sArr);
        return sArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        k0 k0Var = (k0) obj;
        E2.l.e("builder", k0Var);
        short sY = aVar.l(this.f7597b, i4).y();
        k0Var.b(k0Var.d() + 1);
        short[] sArr = k0Var.f7639a;
        int i5 = k0Var.f7640b;
        k0Var.f7640b = i5 + 1;
        sArr[i5] = sY;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        short[] sArr = ((p064q2.x) obj).f10149d;
        E2.l.e("$this$toBuilder", sArr);
        k0 k0Var = new k0();
        k0Var.f7639a = sArr;
        k0Var.f7640b = sArr.length;
        k0Var.b(10);
        return k0Var;
    }

    @Override // d3.S
    public final Object j() {
        return new p064q2.x(new short[0]);
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        short[] sArr = ((p064q2.x) obj).f10149d;
        E2.l.e("encoder", bVar);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).v(this.f7597b, i5).f(sArr[i5]);
        }
    }
}
