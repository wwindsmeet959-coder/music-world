package S0;

import C.O;
import java.util.ArrayList;
import java.util.List;
import p069s0.G;
import p069s0.H;
import p069s0.I;
import p069s0.J;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class j implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f3113a = new j();

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        int iMax;
        int size = list.size();
        p067r2.u uVar = p067r2.u.f10571d;
        int i4 = 0;
        if (size == 0) {
            return j4.R(0, 0, uVar, e.f3096i);
        }
        if (size == 1) {
            Q qC = ((G) list.get(0)).c(j5);
            return j4.R(qC.f10624d, qC.f10625e, uVar, new B.h(qC, 2));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            arrayList.add(((G) list.get(i5)).c(j5));
        }
        int iT = p067r2.m.t(arrayList);
        if (iT >= 0) {
            int iMax2 = 0;
            iMax = 0;
            while (true) {
                Q q4 = (Q) arrayList.get(i4);
                iMax2 = Math.max(iMax2, q4.f10624d);
                iMax = Math.max(iMax, q4.f10625e);
                if (i4 == iT) {
                    break;
                }
                i4++;
            }
            i4 = iMax2;
        } else {
            iMax = 0;
        }
        return j4.R(i4, iMax, uVar, new O(1, arrayList));
    }
}
