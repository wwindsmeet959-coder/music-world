package p072t;

import D2.c;
import E2.m;
import p041l.C0634i;
import p064q2.y;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class J extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K f10762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ N f10763g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(K k4, N n4, int i4) {
        super(1);
        this.f10761e = i4;
        this.f10762f = k4;
        this.f10763g = n4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        int iN0;
        int iM0;
        int iN1;
        int iM1;
        switch (this.f10761e) {
            case 0:
                Q q4 = (Q) obj;
                if (q4 != null) {
                    this.f10763g.getClass();
                    iN0 = q4.n0();
                    iM0 = q4.m0();
                } else {
                    iN0 = 0;
                    iM0 = 0;
                }
                C0634i c0634i = new C0634i(C0634i.a(iN0, iM0));
                K k4 = this.f10762f;
                k4.f10770g = c0634i;
                k4.f10767d = q4;
                break;
            default:
                Q q5 = (Q) obj;
                if (q5 != null) {
                    this.f10763g.getClass();
                    iN1 = q5.n0();
                    iM1 = q5.m0();
                } else {
                    iN1 = 0;
                    iM1 = 0;
                }
                C0634i c0634i2 = new C0634i(C0634i.a(iN1, iM1));
                K k5 = this.f10762f;
                k5.f10771h = c0634i2;
                k5.f10769f = q5;
                break;
        }
        return y.f10150a;
    }
}
