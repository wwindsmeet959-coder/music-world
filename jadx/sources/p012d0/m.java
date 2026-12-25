package p012d0;

import E1.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f7458e;

    public /* synthetic */ m(q qVar, int i4) {
        this.f7457d = i4;
        this.f7458e = qVar;
    }

    @Override // p012d0.i
    public final double b(double d4) {
        switch (this.f7457d) {
            case 0:
                q qVar = this.f7458e;
                return b.A(qVar.f7473k.b(d4), qVar.f7467e, qVar.f7468f);
            default:
                q qVar2 = this.f7458e;
                return qVar2.f7476n.b(b.A(d4, qVar2.f7467e, qVar2.f7468f));
        }
    }
}
