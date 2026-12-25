package p015e0;

import I0.C0091h;
import P0.b;
import P0.k;
import p005b0.c;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0507i;
import p009c0.C0510l;
import p009c0.I;
import p009c0.N;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public interface d extends b {
    static /* synthetic */ void C(d dVar, N n4, float f4, long j4, float f5, int i4) {
        if ((i4 & 8) != 0) {
            f5 = 1.0f;
        }
        dVar.v0(n4, f4, j4, f5, f.f7684b, null, 3);
    }

    static /* synthetic */ void N(d dVar, long j4, long j5, long j6, int i4) {
        long j7 = (i4 & 2) != 0 ? 0L : j5;
        dVar.o0(j4, j7, (i4 & 4) != 0 ? u0(dVar.b(), j7) : j6, 1.0f, f.f7684b, null, (i4 & 64) != 0 ? 3 : 0);
    }

    static void Q(d dVar, long j4, long j5, long j6, long j7, g gVar, int i4) {
        dVar.O(j4, j5, j6, j7, (i4 & 16) != 0 ? f.f7684b : gVar, 1.0f, null, 3);
    }

    static void T(d dVar, AbstractC0514p abstractC0514p, long j4, long j5, long j6, float f4, c cVar, int i4) {
        long j7 = (i4 & 2) != 0 ? 0L : j4;
        dVar.t(abstractC0514p, j7, (i4 & 4) != 0 ? u0(dVar.b(), j7) : j5, j6, (i4 & 16) != 0 ? 1.0f : f4, (i4 & 32) != 0 ? f.f7684b : cVar, null, 3);
    }

    static /* synthetic */ void b0(d dVar, AbstractC0514p abstractC0514p, long j4, long j5, float f4, c cVar, int i4) {
        long j6 = (i4 & 2) != 0 ? 0L : j4;
        dVar.e0(abstractC0514p, j6, (i4 & 4) != 0 ? u0(dVar.b(), j6) : j5, (i4 & 8) != 0 ? 1.0f : f4, (i4 & 16) != 0 ? f.f7684b : cVar, null, 3);
    }

    static /* synthetic */ void d0(d dVar, I i4, AbstractC0514p abstractC0514p, float f4, g gVar, int i5) {
        if ((i5 & 4) != 0) {
            f4 = 1.0f;
        }
        float f5 = f4;
        c cVar = gVar;
        if ((i5 & 8) != 0) {
            cVar = f.f7684b;
        }
        dVar.y(i4, abstractC0514p, f5, cVar, null, (i5 & 32) != 0 ? 3 : 0);
    }

    static /* synthetic */ void n(d dVar, C0507i c0507i, long j4, g gVar, int i4) {
        c cVar = gVar;
        if ((i4 & 8) != 0) {
            cVar = f.f7684b;
        }
        dVar.G(c0507i, j4, 1.0f, cVar, null, 3);
    }

    static void q(d dVar, C0505g c0505g, long j4, long j5, long j6, float f4, C0510l c0510l, int i4, int i5) {
        dVar.f(c0505g, (i5 & 2) != 0 ? 0L : j4, j5, 0L, (i5 & 16) != 0 ? j5 : j6, (i5 & 32) != 0 ? 1.0f : f4, f.f7684b, c0510l, 3, (i5 & 512) != 0 ? 1 : i4);
    }

    static long u0(long j4, long j5) {
        return p3.d.m(f.e(j4) - c.d(j5), f.b(j4) - c.e(j5));
    }

    static void x(F f4, C0505g c0505g, C0510l c0510l) {
        f fVar = f.f7684b;
        b bVar = f4.f11158d;
        bVar.f7679d.f7677c.e(c0505g, 0L, bVar.d(null, fVar, 1.0f, c0510l, 3, 1));
    }

    void G(C0507i c0507i, long j4, float f4, c cVar, C0510l c0510l, int i4);

    C0091h I();

    void O(long j4, long j5, long j6, long j7, c cVar, float f4, C0510l c0510l, int i4);

    void P(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4);

    default long W() {
        return p3.d.z(I().o());
    }

    default long b() {
        return I().o();
    }

    void e0(AbstractC0514p abstractC0514p, long j4, long j5, float f4, c cVar, C0510l c0510l, int i4);

    void f(C0505g c0505g, long j4, long j5, long j6, long j7, float f4, c cVar, C0510l c0510l, int i4, int i5);

    void g(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4);

    k getLayoutDirection();

    void h0(long j4, float f4, long j5, float f5, c cVar, C0510l c0510l, int i4);

    void o0(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4);

    void r(long j4, long j5, long j6, float f4, int i4, float f5, C0510l c0510l, int i5);

    void t(AbstractC0514p abstractC0514p, long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4);

    void v0(N n4, float f4, long j4, float f5, c cVar, C0510l c0510l, int i4);

    void y(I i4, AbstractC0514p abstractC0514p, float f4, c cVar, C0510l c0510l, int i5);
}
