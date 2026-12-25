package d3;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0 f7614c = new c0(d0.f7617a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        byte[] bArr = ((p064q2.q) obj).f10142d;
        E2.l.e("$this$collectionSize", bArr);
        return bArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        b0 b0Var = (b0) obj;
        E2.l.e("builder", b0Var);
        byte bW = aVar.l(this.f7597b, i4).w();
        b0Var.b(b0Var.d() + 1);
        byte[] bArr = b0Var.f7611a;
        int i5 = b0Var.f7612b;
        b0Var.f7612b = i5 + 1;
        bArr[i5] = bW;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        byte[] bArr = ((p064q2.q) obj).f10142d;
        E2.l.e("$this$toBuilder", bArr);
        b0 b0Var = new b0();
        b0Var.f7611a = bArr;
        b0Var.f7612b = bArr.length;
        b0Var.b(10);
        return b0Var;
    }

    @Override // d3.S
    public final Object j() {
        return new p064q2.q(new byte[0]);
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        byte[] bArr = ((p064q2.q) obj).f10142d;
        E2.l.e("encoder", bVar);
        for (int i5 = 0; i5 < i4; i5++) {
            ((f3.r) bVar).v(this.f7597b, i5).g(bArr[i5]);
        }
    }
}
