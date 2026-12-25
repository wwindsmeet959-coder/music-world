package C;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f396f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i4, ArrayList arrayList) {
        super(1);
        this.f395e = i4;
        this.f396f = arrayList;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f395e) {
            case 0:
                p069s0.P p4 = (p069s0.P) obj;
                ArrayList arrayList = this.f396f;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    p069s0.P.d(p4, (p069s0.Q) arrayList.get(i4), 0, 0);
                }
                break;
            case 1:
                p069s0.P p5 = (p069s0.P) obj;
                ArrayList arrayList2 = this.f396f;
                int iT = p067r2.m.t(arrayList2);
                if (iT >= 0) {
                    int i5 = 0;
                    while (true) {
                        p069s0.P.f(p5, (p069s0.Q) arrayList2.get(i5), 0, 0);
                        if (i5 != iT) {
                            i5++;
                        }
                    }
                }
                break;
            case 2:
                p069s0.P p6 = (p069s0.P) obj;
                ArrayList arrayList3 = this.f396f;
                int size2 = arrayList3.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    p069s0.P.d(p6, (p069s0.Q) arrayList3.get(i6), 0, 0);
                }
                break;
            case 3:
                p069s0.P p7 = (p069s0.P) obj;
                ArrayList arrayList4 = this.f396f;
                int size3 = arrayList4.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    p069s0.P.g(p7, (p069s0.Q) arrayList4.get(i7), 0, 0);
                }
                break;
            default:
                p069s0.P p8 = (p069s0.P) obj;
                ArrayList arrayList5 = this.f396f;
                int size4 = arrayList5.size();
                for (int i8 = 0; i8 < size4; i8++) {
                    p069s0.P.f(p8, (p069s0.Q) arrayList5.get(i8), 0, 0);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
