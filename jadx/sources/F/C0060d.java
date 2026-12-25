package F;

import G.C0075k;
import I0.C0091h;
import Q2.AbstractC0180y;
import p009c0.C0518u;
import p053o.C0643d;
import p077u0.AbstractC0807f;

/* JADX INFO: renamed from: F.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0060d extends y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p041l.A f925A;

    public C0060d(p068s.i iVar, boolean z3, float f4, A.G g4, C0075k c0075k) {
        super(iVar, z3, f4, g4, c0075k);
        this.f925A = new p041l.A();
    }

    @Override // V.p
    public final void B0() {
        this.f925A.a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[LOOP:0: B:5:0x0012->B:15:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[EDGE_INSN: B:23:0x005b->B:16:0x005b BREAK  A[LOOP:0: B:5:0x0012->B:15:0x0058], SYNTHETIC] */
    @Override // F.y
    public final void I0(p068s.k kVar, long j4, float f4) {
        p041l.A a3 = this.f925A;
        Object[] objArr = a3.f8696b;
        Object[] objArr2 = a3.f8697c;
        long[] jArr = a3.f8695a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j5 = jArr[i4];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j5) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            p pVar = (p) objArr2[i7];
                            pVar.f964k.setValue(Boolean.TRUE);
                            pVar.f962i.Q(p064q2.y.f10150a);
                        }
                        j5 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        boolean z3 = this.f987r;
        p pVar2 = new p(z3 ? new p005b0.c(kVar.f10591a) : null, f4, z3);
        a3.i(kVar, pVar2);
        AbstractC0180y.q(w0(), null, null, new C0059c(pVar2, this, kVar, null), 3);
        AbstractC0807f.n(this);
    }

    @Override // F.y
    public final void J0(p077u0.F f4) {
        float f5;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        float f6;
        long[] jArr2;
        Object[] objArr3;
        int i4;
        C0060d c0060d = this;
        float f7 = ((C0064h) c0060d.f990u.a()).f937d;
        if (f7 == 0.0f) {
            return;
        }
        p041l.A a3 = c0060d.f925A;
        Object[] objArr4 = a3.f8696b;
        Object[] objArr5 = a3.f8697c;
        long[] jArr3 = a3.f8695a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j4 = jArr3[i5];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((255 & j4) < 128) {
                        int i9 = (i5 << 3) + i8;
                        Object obj = objArr4[i9];
                        p pVar = (p) objArr5[i9];
                        long jC = C0518u.c(f7, c0060d.f989t.p());
                        Float f8 = pVar.f957d;
                        f6 = f7;
                        p015e0.b bVar = f4.f11158d;
                        if (f8 == null) {
                            long jB = bVar.b();
                            float f9 = q.f965a;
                            pVar.f957d = Float.valueOf(Math.max(p005b0.f.e(jB), p005b0.f.b(jB)) * 0.3f);
                        }
                        long[] jArr4 = jArr3;
                        if (pVar.f954a == null) {
                            pVar.f954a = new p005b0.c(bVar.W());
                        }
                        if (pVar.f958e == null) {
                            pVar.f958e = new p005b0.c(p000a.a.P(p005b0.f.e(bVar.b()) / 2.0f, p005b0.f.b(bVar.b()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) pVar.f964k.getValue()).booleanValue() || ((Boolean) pVar.f963j.getValue()).booleanValue()) ? ((Number) pVar.f959f.d()).floatValue() : 1.0f;
                        Float f10 = pVar.f957d;
                        E2.l.b(f10);
                        objArr3 = objArr5;
                        float fL = p3.d.L(f10.floatValue(), pVar.f955b, ((Number) pVar.f960g.d()).floatValue());
                        p005b0.c cVar = pVar.f954a;
                        E2.l.b(cVar);
                        float fD = p005b0.c.d(cVar.f7060a);
                        p005b0.c cVar2 = pVar.f958e;
                        E2.l.b(cVar2);
                        float fD2 = p005b0.c.d(cVar2.f7060a);
                        C0643d c0643d = pVar.f961h;
                        jArr2 = jArr4;
                        float fL2 = p3.d.L(fD, fD2, ((Number) c0643d.d()).floatValue());
                        p005b0.c cVar3 = pVar.f954a;
                        E2.l.b(cVar3);
                        i4 = length;
                        float fE = p005b0.c.e(cVar3.f7060a);
                        p005b0.c cVar4 = pVar.f958e;
                        E2.l.b(cVar4);
                        long jP = p000a.a.P(fL2, p3.d.L(fE, p005b0.c.e(cVar4.f7060a), ((Number) c0643d.d()).floatValue()));
                        long jC2 = C0518u.c(C0518u.e(jC) * fFloatValue, jC);
                        if (pVar.f956c) {
                            float fE2 = p005b0.f.e(bVar.b());
                            float fB = p005b0.f.b(bVar.b());
                            C0091h c0091h = bVar.f7680e;
                            long jO = c0091h.o();
                            c0091h.j().n();
                            try {
                                ((C0091h) ((A.G) c0091h.f1744e).f30e).j().i(0.0f, 0.0f, fE2, fB, 1);
                                f4.h0(jC2, fL, (120 & 4) != 0 ? f4.W() : jP, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                                p046m0.a.j(c0091h, jO);
                            } catch (Throwable th) {
                                p046m0.a.j(c0091h, jO);
                                throw th;
                            }
                        } else {
                            f4.h0(jC2, fL, (120 & 4) != 0 ? f4.W() : jP, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                        }
                    } else {
                        f6 = f7;
                        jArr2 = jArr3;
                        objArr4 = objArr4;
                        objArr3 = objArr5;
                        i4 = length;
                    }
                    j4 >>= 8;
                    i8++;
                    c0060d = this;
                    i6 = 8;
                    f7 = f6;
                    objArr4 = objArr4;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i4;
                }
                f5 = f7;
                jArr = jArr3;
                objArr = objArr4;
                objArr2 = objArr5;
                int i10 = length;
                if (i7 != i6) {
                    return;
                } else {
                    length = i10;
                }
            } else {
                f5 = f7;
                jArr = jArr3;
                objArr = objArr4;
                objArr2 = objArr5;
            }
            if (i5 == length) {
                return;
            }
            i5++;
            c0060d = this;
            f7 = f5;
            objArr4 = objArr;
            objArr5 = objArr2;
            jArr3 = jArr;
        }
    }

    @Override // F.y
    public final void L0(p068s.k kVar) {
        p pVar = (p) this.f925A.e(kVar);
        if (pVar != null) {
            pVar.f964k.setValue(Boolean.TRUE);
            pVar.f962i.Q(p064q2.y.f10150a);
        }
    }
}
