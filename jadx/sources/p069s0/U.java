package p069s0;

import B.h;
import C.O;
import P0.a;
import java.util.ArrayList;
import java.util.List;
import p067r2.u;
import p077u0.B;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class U extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U f10634b = new U("Undefined intrinsics block and it is required");

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        boolean zIsEmpty = list.isEmpty();
        u uVar = u.f10571d;
        if (zIsEmpty) {
            return j4.R(a.j(j5), a.i(j5), uVar, S.f10630g);
        }
        if (list.size() == 1) {
            Q qC = ((G) list.get(0)).c(j5);
            return j4.R(l.A(qC.f10624d, j5), l.z(qC.f10625e, j5), uVar, new h(qC, 7));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((G) list.get(i4)).c(j5));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            Q q4 = (Q) arrayList.get(i5);
            iMax = Math.max(q4.f10624d, iMax);
            iMax2 = Math.max(q4.f10625e, iMax2);
        }
        return j4.R(l.A(iMax, j5), l.z(iMax2, j5), uVar, new O(3, arrayList));
    }
}
