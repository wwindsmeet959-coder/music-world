package p072t;

import J.C0119l;
import J.C0127p;
import V.b;
import V.g;
import androidx.media3.common.util.Log;
import p3.l;

/* JADX INFO: renamed from: t.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0796u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0798w f10930a = new C0798w(AbstractC0785i.f10861c, b.f3673p);

    public static final C0798w a(InterfaceC0783g interfaceC0783g, g gVar, C0127p c0127p, int i4) {
        if (interfaceC0783g.equals(AbstractC0785i.f10861c) && gVar.equals(b.f3673p)) {
            c0127p.V(345962472);
            c0127p.q(false);
            return f10930a;
        }
        c0127p.V(346016319);
        boolean z3 = true;
        boolean z4 = (((i4 & 14) ^ 6) > 4 && c0127p.g(interfaceC0783g)) || (i4 & 6) == 4;
        if ((((i4 & 112) ^ 48) <= 32 || !c0127p.g(gVar)) && (i4 & 48) != 32) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object objL = c0127p.L();
        if (z5 || objL == C0119l.f2024a) {
            objL = new C0798w(interfaceC0783g, gVar);
            c0127p.f0(objL);
        }
        C0798w c0798w = (C0798w) objL;
        c0127p.q(false);
        return c0798w;
    }

    public static final long b(boolean z3, int i4, int i5, int i6) {
        if (!z3) {
            return l.d(0, i6, i4, i5);
        }
        int iMin = Math.min(i4, 262142);
        int iMin2 = Log.LOG_LEVEL_OFF;
        int iMin3 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int iO = l.o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i6 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iO, i6);
        }
        return l.d(Math.min(iO, 0), iMin2, iMin, iMin3);
    }
}
