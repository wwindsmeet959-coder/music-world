package R;

import E2.l;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.C0136u;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3029a = new e(0, new long[0], new Object[0]);

    public static final int a(int i4, int i5) {
        return i4 << (((i5 % 10) * 3) + 1);
    }

    public static final a b(int i4, p064q2.e eVar, C0127p c0127p) {
        Object objL = c0127p.L();
        if (objL == C0119l.f2024a) {
            objL = new a(i4, true, eVar);
            c0127p.f0(objL);
        }
        a aVar = (a) objL;
        if (!aVar.f3015f.equals(eVar)) {
            aVar.f3015f = eVar;
            if (aVar.f3014e) {
                C0133s0 c0133s0 = aVar.f3016g;
                if (c0133s0 != null) {
                    C0136u c0136u = c0133s0.f2099b;
                    if (c0136u != null) {
                        c0136u.p(c0133s0, null);
                    }
                    aVar.f3016g = null;
                }
                ArrayList arrayList = aVar.f3017h;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        C0133s0 c0133s1 = (C0133s0) arrayList.get(i5);
                        C0136u c0136u2 = c0133s1.f2099b;
                        if (c0136u2 != null) {
                            c0136u2.p(c0133s1, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return aVar;
    }

    public static final boolean c(C0133s0 c0133s0, C0133s0 c0133s1) {
        return c0133s0 == null || ((c0133s0 instanceof C0133s0) && (!c0133s0.b() || c0133s0.equals(c0133s1) || l.a(c0133s0.f2100c, c0133s1.f2100c)));
    }
}
