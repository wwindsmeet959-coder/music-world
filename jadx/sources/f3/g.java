package f3;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3.c f7912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(N1.h hVar, e3.c cVar) {
        super(hVar);
        E2.l.e("json", cVar);
        this.f7912c = cVar;
    }

    @Override // f3.d
    public final void a() {
        this.f7908a = true;
        this.f7913d++;
    }

    @Override // f3.d
    public final void b() {
        this.f7908a = false;
        i("\n");
        int i4 = this.f7913d;
        for (int i5 = 0; i5 < i4; i5++) {
            i(this.f7912c.f7710a.f7741g);
        }
    }

    @Override // f3.d
    public final void c() {
        if (this.f7908a) {
            this.f7908a = false;
        } else {
            b();
        }
    }

    @Override // f3.d
    public final void l() {
        f(' ');
    }

    @Override // f3.d
    public final void m() {
        this.f7913d--;
    }
}
