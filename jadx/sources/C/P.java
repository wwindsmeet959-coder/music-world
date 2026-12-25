package C;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class P implements p069s0.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f397a = new P();

    @Override // p069s0.H
    public final p069s0.I e(p069s0.J j4, List list, long j5) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer numValueOf = 0;
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((p069s0.G) list.get(i4)).c(j5));
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i5 = 0; i5 < size2; i5++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((p069s0.Q) arrayList.get(i5)).f10624d));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i6 = 0; i6 < size3; i6++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((p069s0.Q) arrayList.get(i6)).f10625e));
        }
        return j4.R(iIntValue, numValueOf.intValue(), p067r2.u.f10571d, new O(0, arrayList));
    }
}
