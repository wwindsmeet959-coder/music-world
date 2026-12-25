package G1;

import p069s0.P;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f1385e;

    public /* synthetic */ v(Q q4, int i4) {
        this.f1384d = i4;
        this.f1385e = q4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        P p4 = (P) obj;
        switch (this.f1384d) {
            case 0:
                P.d(p4, this.f1385e, 0, 0);
                break;
            default:
                P.f(p4, this.f1385e, 0, 0);
                break;
        }
        return p064q2.y.f10150a;
    }
}
