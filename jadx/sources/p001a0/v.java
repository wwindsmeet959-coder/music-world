package p001a0;

import E2.l;
import java.util.Arrays;
import java.util.Comparator;
import p067r2.k;
import p077u0.AbstractC0807f;
import p077u0.D;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f5599d = new v();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        t tVar = (t) obj;
        t tVar2 = (t) obj2;
        int i4 = 0;
        if (!d.t(tVar) || !d.t(tVar2)) {
            if (d.t(tVar)) {
                return -1;
            }
            return d.t(tVar2) ? 1 : 0;
        }
        D dV = AbstractC0807f.v(tVar);
        D dV2 = AbstractC0807f.v(tVar2);
        if (l.a(dV, dV2)) {
            return 0;
        }
        Object[] objArrCopyOf = new D[16];
        int i5 = 0;
        while (dV != null) {
            int i6 = i5 + 1;
            if (objArrCopyOf.length < i6) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i6, objArrCopyOf.length * 2));
                l.d("copyOf(this, newSize)", objArrCopyOf);
            }
            if (i5 != 0) {
                k.y(0 + 1, 0, i5, objArrCopyOf, objArrCopyOf);
            }
            objArrCopyOf[0] = dV;
            i5++;
            dV = dV.s();
        }
        Object[] objArrCopyOf2 = new D[16];
        int i7 = 0;
        while (dV2 != null) {
            int i8 = i7 + 1;
            if (objArrCopyOf2.length < i8) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i8, objArrCopyOf2.length * 2));
                l.d("copyOf(this, newSize)", objArrCopyOf2);
            }
            if (i7 != 0) {
                k.y(0 + 1, 0, i7, objArrCopyOf2, objArrCopyOf2);
            }
            objArrCopyOf2[0] = dV2;
            i7++;
            dV2 = dV2.s();
        }
        int iMin = Math.min(i5 - 1, i7 - 1);
        if (iMin >= 0) {
            while (l.a(objArrCopyOf[i4], objArrCopyOf2[i4])) {
                if (i4 != iMin) {
                    i4++;
                }
            }
            return l.f(((D) objArrCopyOf[i4]).t(), ((D) objArrCopyOf2[i4]).t());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
