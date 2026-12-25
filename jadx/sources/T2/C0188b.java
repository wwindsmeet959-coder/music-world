package T2;

import p028h1.C0608s;

/* JADX INFO: renamed from: T2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0188b extends U2.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0608s f3459g;

    public C0188b(C0608s c0608s, p079u2.i iVar, int i4, S2.a aVar) {
        super(iVar, i4, aVar);
        this.f3459g = c0608s;
    }

    @Override // U2.g
    public final Object a(S2.r rVar, U2.f fVar) {
        Object objInvoke = this.f3459g.invoke(rVar, fVar);
        return objInvoke == p083v2.a.f12117d ? objInvoke : p064q2.y.f10150a;
    }

    @Override // U2.g
    public final U2.g b(p079u2.i iVar, int i4, S2.a aVar) {
        return new C0188b(this.f3459g, iVar, i4, aVar);
    }

    @Override // U2.g
    public final String toString() {
        return "block[" + this.f3459g + "] -> " + super.toString();
    }
}
