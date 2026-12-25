package B;

import p064q2.y;
import p069s0.P;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class h extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f211f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Q q4, int i4) {
        super(1);
        this.f210e = i4;
        this.f211f = q4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f210e) {
            case 0:
                P.d((P) obj, this.f211f, 0, 0);
                break;
            case 1:
                P.d((P) obj, this.f211f, 0, 0);
                break;
            case 2:
                P.f((P) obj, this.f211f, 0, 0);
                break;
            case 3:
                P.f((P) obj, this.f211f, 0, 0);
                break;
            case 4:
                P.d((P) obj, this.f211f, 0, 0);
                break;
            case 5:
                P.d((P) obj, this.f211f, 0, 0);
                break;
            case 6:
                P.d((P) obj, this.f211f, 0, 0);
                break;
            case 7:
                P.g((P) obj, this.f211f, 0, 0);
                break;
            case 8:
                P.f((P) obj, this.f211f, 0, 0);
                break;
            case 9:
                P.f((P) obj, this.f211f, 0, 0);
                break;
            case 10:
                P p4 = (P) obj;
                P0.k kVarB = p4.b();
                P0.k kVar = P0.k.f2771d;
                Q q4 = this.f211f;
                if (kVarB == kVar || p4.c() == 0) {
                    P.a(p4, q4);
                    q4.q0(P0.h.c(0L, q4.f10628h), 0.0f, null);
                } else {
                    int i4 = (int) 0;
                    long jD = android.support.v4.media.session.b.d((p4.c() - q4.f10624d) - i4, i4);
                    P.a(p4, q4);
                    q4.q0(P0.h.c(jD, q4.f10628h), 0.0f, null);
                }
                break;
            case 11:
                P.f((P) obj, this.f211f, 0, 0);
                break;
            case 12:
                P.f((P) obj, this.f211f, 0, 0);
                break;
            default:
                P.f((P) obj, this.f211f, 0, 0);
                break;
        }
        return y.f10150a;
    }
}
