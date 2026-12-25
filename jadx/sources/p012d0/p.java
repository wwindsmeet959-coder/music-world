package p012d0;

import D2.c;
import E1.b;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class p extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f7464f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i4) {
        super(1);
        this.f7463e = i4;
        this.f7464f = qVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f7463e) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                q qVar = this.f7464f;
                return Double.valueOf(qVar.f7476n.b(b.A(dDoubleValue, qVar.f7467e, qVar.f7468f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                q qVar2 = this.f7464f;
                return Double.valueOf(b.A(qVar2.f7473k.b(dDoubleValue2), qVar2.f7467e, qVar2.f7468f));
        }
    }
}
