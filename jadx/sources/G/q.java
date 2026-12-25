package G;

import C.h0;
import C.i0;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0130q0;
import J.C0133s0;
import J.U;
import androidx.media3.exoplayer.RendererCapabilities;
import p009c0.C0518u;
import p057p.Z;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    static {
        new U(C0071g.f1206i);
    }

    public static final void a(C0070f c0070f, E e4, N n4, R.a aVar, C0127p c0127p, int i4) {
        int i5;
        E e5;
        c0127p.X(-2127166334);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(c0070f) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(n4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(aVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
            e5 = e4;
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                e5 = (E) c0127p.l(F.f1064a);
            } else {
                c0127p.Q();
                e5 = e4;
            }
            c0127p.r();
            Z zA = B.a(0, 7, c0127p, false);
            long j4 = c0070f.f1177a;
            boolean zF = c0127p.f(j4);
            Object objL = c0127p.L();
            if (zF || objL == C0119l.f2024a) {
                objL = new h0(j4, C0518u.c(0.4f, j4));
                c0127p.f0(objL);
            }
            C0103d.b(new C0130q0[]{AbstractC0072h.f1214a.a(c0070f), androidx.compose.foundation.d.f5725a.a(zA), F.B.f885a.a(C0073i.f1216a), F.f1064a.a(e5), i0.f502a.a((h0) objL), O.f1131a.a(n4)}, R.f.b(-1066563262, new C0079o(n4, aVar, 0), c0127p), c0127p, 56);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new p(c0070f, e5, n4, aVar, i4, 0);
        }
    }
}
