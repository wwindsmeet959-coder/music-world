package p090y;

import B0.j;
import C.InterfaceC0030n;
import D2.c;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import R.f;
import V.a;
import V.b;
import V.n;
import V.q;
import androidx.media3.exoplayer.RendererCapabilities;
import p069s0.A;
import p072t.AbstractC0778b;
import p3.d;

/* JADX INFO: renamed from: y.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0921f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f12432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f12433b;

    static {
        float f4 = 25;
        f12432a = f4;
        f12433b = (f4 * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC0030n interfaceC0030n, q qVar, long j4, C0127p c0127p, int i4) {
        int i5;
        int i6;
        c0127p.X(1776202187);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0127p.g(interfaceC0030n) : c0127p.i(interfaceC0030n) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                i6 = i5 & (-897);
                j4 = 9205357640488583168L;
            } else {
                c0127p.Q();
                i6 = i5 & (-897);
            }
            c0127p.r();
            int i7 = i6 & 14;
            boolean z3 = i7 == 4 || ((i6 & 8) != 0 && c0127p.i(interfaceC0030n));
            Object objL = c0127p.L();
            if (z3 || objL == C0119l.f2024a) {
                objL = new A(10, interfaceC0030n);
                c0127p.f0(objL);
            }
            d.e(interfaceC0030n, b.f3662e, f.b(-1653527038, new C0911a(j4, j.a(qVar, (c) objL)), c0127p), c0127p, i7 | 432);
        }
        long j5 = j4;
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0913b(interfaceC0030n, qVar, j5, i4);
        }
    }

    public static final void b(int i4, int i5, C0127p c0127p, q qVar) {
        int i6;
        c0127p.X(694251107);
        int i7 = i5 & 1;
        if (i7 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i6 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            if (i7 != 0) {
                qVar = n.f3688a;
            }
            AbstractC0778b.b(c0127p, a.b(androidx.compose.foundation.layout.a.u(qVar, f12433b, f12432a), C0919e.f12426f));
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0915c(qVar, i4, i5);
        }
    }
}
