package p072t;

import J.C0119l;
import J.C0127p;
import V.b;
import V.h;
import androidx.media3.common.util.Log;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f10845a = new e0(AbstractC0785i.f10859a, b.f3670m);

    public static final long a(boolean z3, int i4, int i5, int i6) {
        if (!z3) {
            return l.d(i4, i5, 0, i6);
        }
        int iMin = Math.min(i4, 262142);
        int iMin2 = Log.LOG_LEVEL_OFF;
        int iMin3 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int iO = l.o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i6 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iO, i6);
        }
        return l.d(iMin, iMin3, Math.min(iO, 0), iMin2);
    }

    public static final e0 b(InterfaceC0781e interfaceC0781e, h hVar, C0127p c0127p, int i4) {
        if (E2.l.a(interfaceC0781e, AbstractC0785i.f10859a) && E2.l.a(hVar, b.f3670m)) {
            c0127p.V(-849081669);
            c0127p.q(false);
            return f10845a;
        }
        c0127p.V(-849030798);
        boolean z3 = true;
        boolean z4 = (((i4 & 14) ^ 6) > 4 && c0127p.g(interfaceC0781e)) || (i4 & 6) == 4;
        if ((((i4 & 112) ^ 48) <= 32 || !c0127p.g(hVar)) && (i4 & 48) != 32) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object objL = c0127p.L();
        if (z5 || objL == C0119l.f2024a) {
            objL = new e0(interfaceC0781e, hVar);
            c0127p.f0(objL);
        }
        e0 e0Var = (e0) objL;
        c0127p.q(false);
        return e0Var;
    }
}
