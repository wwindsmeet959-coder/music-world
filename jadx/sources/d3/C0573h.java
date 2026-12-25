package d3;

/* JADX INFO: renamed from: d3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0573h extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0573h f7629c = new C0573h(C0574i.f7632a);

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        E2.l.e("<this>", bArr);
        return bArr.length;
    }

    @Override // d3.AbstractC0579n, d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        C0572g c0572g = (C0572g) obj;
        E2.l.e("builder", c0572g);
        byte bX = aVar.x(this.f7597b, i4);
        c0572g.b(c0572g.d() + 1);
        byte[] bArr = c0572g.f7625a;
        int i5 = c0572g.f7626b;
        c0572g.f7626b = i5 + 1;
        bArr[i5] = bX;
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        E2.l.e("<this>", bArr);
        C0572g c0572g = new C0572g();
        c0572g.f7625a = bArr;
        c0572g.f7626b = bArr.length;
        c0572g.b(10);
        return c0572g;
    }

    @Override // d3.S
    public final Object j() {
        return new byte[0];
    }

    @Override // d3.S
    public final void k(c3.b bVar, Object obj, int i4) {
        byte[] bArr = (byte[]) obj;
        E2.l.e("encoder", bVar);
        E2.l.e("content", bArr);
        for (int i5 = 0; i5 < i4; i5++) {
            byte b4 = bArr[i5];
            f3.r rVar = (f3.r) bVar;
            Q q4 = this.f7597b;
            E2.l.e("descriptor", q4);
            rVar.t(q4, i5);
            rVar.g(b4);
        }
    }
}
