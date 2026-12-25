package G;

import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.W;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.media3.exoplayer.RendererCapabilities;
import p009c0.AbstractC0514p;
import p009c0.C0510l;
import p009c0.C0511m;
import p009c0.C0518u;
import p031i0.AbstractC0617b;
import p031i0.C0621f;
import p069s0.C0760i;
import p072t.AbstractC0790n;

/* JADX INFO: renamed from: G.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0078n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V.q f1231a = androidx.compose.foundation.layout.a.t(V.n.f3688a, I.d.f1551a);

    public static final void a(C0621f c0621f, String str, V.q qVar, long j4, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-126890956);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.f(j4) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.S();
            if ((i4 & 1) != 0 && !c0127p.A()) {
                c0127p.Q();
            }
            c0127p.r();
            b(AbstractC0617b.c(c0621f, c0127p), str, qVar, j4, c0127p, (i5 & 112) | 8 | (i5 & 896) | (i5 & 7168));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0077m(c0621f, str, qVar, j4, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0122  */
    public static final void b(p031i0.I i4, String str, V.q qVar, long j4, C0127p c0127p, int i5) {
        int i6;
        C0510l c0510l;
        V.q qVarA;
        c0127p.X(-2142239481);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.i(i4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.f(j4) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.S();
            if ((i5 & 1) != 0 && !c0127p.A()) {
                c0127p.Q();
            }
            c0127p.r();
            boolean z3 = (((i6 & 7168) ^ 3072) > 2048 && c0127p.f(j4)) || (i6 & 3072) == 2048;
            Object objL = c0127p.L();
            W w3 = C0119l.f2024a;
            if (z3 || objL == w3) {
                if (C0518u.d(j4, C0518u.f7299h)) {
                    c0510l = null;
                } else {
                    c0510l = new C0510l(j4, 5, Build.VERSION.SDK_INT >= 29 ? C0511m.f7281a.a(j4, 5) : new PorterDuffColorFilter(AbstractC0514p.F(j4), AbstractC0514p.I(5)));
                }
                objL = c0510l;
                c0127p.f0(objL);
            }
            C0510l c0510l2 = (C0510l) objL;
            c0127p.V(-2144891392);
            V.q qVar2 = V.n.f3688a;
            if (str != null) {
                boolean z4 = (i6 & 112) == 32;
                Object objL2 = c0127p.L();
                if (z4 || objL2 == w3) {
                    objL2 = new B0.k(str, 1);
                    c0127p.f0(objL2);
                }
                qVarA = B0.j.a(qVar2, (D2.c) objL2);
            } else {
                qVarA = qVar2;
            }
            c0127p.q(false);
            if (p005b0.f.a(i4.h(), 9205357640488583168L)) {
                qVar2 = f1231a;
            } else {
                long jH = i4.h();
                if (Float.isInfinite(p005b0.f.e(jH)) && Float.isInfinite(p005b0.f.b(jH))) {
                    qVar2 = f1231a;
                }
            }
            AbstractC0790n.a(androidx.compose.ui.draw.a.d(qVar.c(qVar2), i4, null, C0760i.f10657b, 0.0f, c0510l2, 22).c(qVarA), c0127p, 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0077m(i4, str, qVar, j4, i5, 1);
        }
    }
}
