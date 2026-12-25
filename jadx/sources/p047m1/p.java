package p047m1;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f8992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f8993b;

    public p(int i4) {
        this.f8992a = new SparseArray(i4);
    }

    public final void a(q qVar, int i4, int i5) {
        int iA = qVar.a(i4);
        SparseArray sparseArray = this.f8992a;
        p pVar = sparseArray == null ? null : (p) sparseArray.get(iA);
        if (pVar == null) {
            pVar = new p(1);
            sparseArray.put(qVar.a(i4), pVar);
        }
        if (i5 > i4) {
            pVar.a(qVar, i4 + 1, i5);
        } else {
            pVar.f8993b = qVar;
        }
    }
}
