package p077u0;

import C.c0;
import D2.c;
import E2.l;
import java.util.Map;
import p041l.G;
import p041l.w;
import p069s0.C0765n;
import p069s0.E;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p069s0.r;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public abstract class N extends Q implements T, J {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final E f11236l = new E(0, this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w f11237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public w f11238n;

    public static void H0(Z z3) {
        E e4;
        Z z4 = z3.f11291p;
        D d4 = z4 != null ? z4.f11290o : null;
        D d5 = z3.f11290o;
        if (!l.a(d4, d5)) {
            d5.f11149z.f11223r.f11201v.f();
            return;
        }
        InterfaceC0802a interfaceC0802aB = d5.f11149z.f11223r.B();
        if (interfaceC0802aB == null || (e4 = ((J) interfaceC0802aB).f11201v) == null) {
            return;
        }
        e4.f();
    }

    public abstract N A0();

    public abstract r B0();

    public abstract boolean C0();

    public abstract D D0();

    public abstract I E0();

    public abstract N F0();

    public abstract long G0();

    public abstract void I0();

    @Override // p077u0.T
    public final void X(boolean z3) {
        this.f11233i = z3;
    }

    @Override // p069s0.J
    public final I o(int i4, int i5, Map map, c cVar) {
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i5) == 0) {
            return new L(i4, i5, map, cVar, this);
        }
        p013d1.r.r("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // p069s0.InterfaceC0766o
    public boolean w() {
        return false;
    }

    public abstract int x0(C0765n c0765n);

    public final void y0(j0 j0Var) {
        w wVar;
        w wVar2;
        N nF0;
        h0 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        w wVar3;
        long[] jArr2;
        int i4;
        int i5;
        long j4;
        int i6;
        int i7;
        int i8;
        long j5;
        int i9;
        int i10;
        float[] fArr2;
        int i11;
        float[] fArr3;
        if (!this.f11235k && j0Var.f11353d.n() != null) {
            w wVar4 = this.f11238n;
            if (wVar4 == null) {
                wVar4 = new w();
                this.f11238n = wVar4;
            }
            w wVar5 = this.f11237m;
            if (wVar5 == null) {
                wVar5 = new w();
                this.f11237m = wVar5;
            }
            Object[] objArr2 = wVar5.f8801b;
            float[] fArr4 = wVar5.f8802c;
            long[] jArr3 = wVar5.f8800a;
            int length = jArr3.length - 2;
            char c4 = 7;
            long j6 = -9187201950435737472L;
            int i12 = 8;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j7 = jArr3[i13];
                    if ((((~j7) << c4) & j7 & j6) != j6) {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j7 & 255) < 128) {
                                int i16 = (i13 << 3) + i15;
                                Object obj = objArr2[i16];
                                float f4 = fArr4[i16];
                                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                                int i17 = iHashCode ^ (iHashCode << 16);
                                int i18 = i17 >>> 7;
                                int i19 = i17 & 127;
                                int i20 = wVar4.f8803d;
                                int i21 = i18 & i20;
                                int i22 = 0;
                                while (true) {
                                    long[] jArr4 = wVar4.f8800a;
                                    int i23 = i21 >> 3;
                                    jArr2 = jArr3;
                                    int i24 = (i21 & 7) << 3;
                                    long j8 = (jArr4[i23] >>> i24) | ((jArr4[i23 + 1] << (64 - i24)) & ((-i24) >> 63));
                                    long j9 = i19;
                                    i6 = i14;
                                    i7 = i15;
                                    long j10 = j8 ^ (j9 * 72340172838076673L);
                                    long j11 = (j10 - 72340172838076673L) & (~j10) & (-9187201950435737472L);
                                    while (j11 != 0) {
                                        int iNumberOfTrailingZeros = (i21 + (Long.numberOfTrailingZeros(j11) >> 3)) & i20;
                                        int i25 = i19;
                                        if (l.a(wVar4.f8801b[iNumberOfTrailingZeros], obj)) {
                                            wVar3 = wVar4;
                                            wVar5 = wVar5;
                                            i4 = length;
                                            i8 = i13;
                                            j4 = j7;
                                            i9 = iNumberOfTrailingZeros;
                                            break;
                                        }
                                        j11 &= j11 - 1;
                                        i19 = i25;
                                    }
                                    int i26 = i19;
                                    if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != 0) {
                                        int iB = wVar4.b(i18);
                                        if (wVar4.f8805f != 0 || ((wVar4.f8800a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                                            j5 = j9;
                                            wVar3 = wVar4;
                                            wVar5 = wVar5;
                                            i4 = length;
                                            i8 = i13;
                                            j4 = j7;
                                        } else {
                                            int i27 = wVar4.f8803d;
                                            if (i27 <= 8 || Long.compareUnsigned(((long) wVar4.f8804e) * 32, ((long) i27) * 25) > 0) {
                                                j5 = j9;
                                                wVar3 = wVar4;
                                                i4 = length;
                                                i10 = i18;
                                                i8 = i13;
                                                j4 = j7;
                                                int i28 = 0;
                                                int iD = G.d(wVar3.f8803d);
                                                long[] jArr5 = wVar3.f8800a;
                                                Object[] objArr3 = wVar3.f8801b;
                                                float[] fArr5 = wVar3.f8802c;
                                                int i29 = wVar3.f8803d;
                                                wVar3.d(iD);
                                                long[] jArr6 = wVar3.f8800a;
                                                Object[] objArr4 = wVar3.f8801b;
                                                float[] fArr6 = wVar3.f8802c;
                                                int i30 = wVar3.f8803d;
                                                int i31 = 0;
                                                while (i31 < i29) {
                                                    if (((jArr5[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                                                        Object obj2 = objArr3[i31];
                                                        int iHashCode2 = (obj2 != null ? obj2.hashCode() : i28) * (-862048943);
                                                        int i32 = iHashCode2 ^ (iHashCode2 << 16);
                                                        int iB2 = wVar3.b(i32 >>> 7);
                                                        fArr2 = fArr6;
                                                        long j12 = i32 & 127;
                                                        int i33 = iB2 >> 3;
                                                        int i34 = (iB2 & 7) << 3;
                                                        long j13 = (jArr6[i33] & (~(255 << i34))) | (j12 << i34);
                                                        jArr6[i33] = j13;
                                                        jArr6[(((iB2 - 7) & i30) + (i30 & 7)) >> 3] = j13;
                                                        objArr4[iB2] = obj2;
                                                        fArr2[iB2] = fArr5[i31];
                                                    } else {
                                                        fArr2 = fArr6;
                                                    }
                                                    i31++;
                                                    fArr6 = fArr2;
                                                    jArr5 = jArr5;
                                                    objArr3 = objArr3;
                                                    i28 = 0;
                                                }
                                            } else {
                                                long[] jArr7 = wVar4.f8800a;
                                                int i35 = wVar4.f8803d;
                                                Object[] objArr5 = wVar4.f8801b;
                                                float[] fArr7 = wVar4.f8802c;
                                                G.a(jArr7, i35);
                                                int iB3 = -1;
                                                int i36 = 0;
                                                while (i36 != i35) {
                                                    int i37 = i36 >> 3;
                                                    int i38 = (i36 & 7) << 3;
                                                    long j14 = (jArr7[i37] >> i38) & 255;
                                                    if (j14 == 128) {
                                                        int i39 = i36;
                                                        i36++;
                                                        iB3 = i39;
                                                    } else if (j14 != 254) {
                                                        i36++;
                                                    } else {
                                                        Object obj3 = objArr5[i36];
                                                        int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                                        int i40 = iHashCode3 ^ (iHashCode3 << 16);
                                                        int i41 = i40 >>> 7;
                                                        int iB4 = wVar4.b(i41);
                                                        int i42 = i41 & i35;
                                                        int i43 = length;
                                                        if (((iB4 - i42) & i35) / 8 == ((i36 - i42) & i35) / 8) {
                                                            jArr7[i37] = (jArr7[i37] & (~(255 << i38))) | (((long) (i40 & 127)) << i38);
                                                            jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                            i36++;
                                                            i13 = i13;
                                                            length = i43;
                                                            j7 = j7;
                                                            j9 = j9;
                                                        } else {
                                                            long j15 = j9;
                                                            int i44 = i13;
                                                            long j16 = j7;
                                                            int i45 = iB4 >> 3;
                                                            long j17 = jArr7[i45];
                                                            int i46 = (iB4 & 7) << 3;
                                                            if (((j17 >> i46) & 255) == 128) {
                                                                jArr7[i45] = ((~(255 << i46)) & j17) | (((long) (i40 & 127)) << i46);
                                                                jArr7[i37] = (jArr7[i37] & (~(255 << i38))) | (128 << i38);
                                                                objArr5[iB4] = objArr5[i36];
                                                                objArr5[i36] = null;
                                                                fArr7[iB4] = fArr7[i36];
                                                                fArr7[i36] = 0.0f;
                                                                i11 = i18;
                                                                fArr3 = fArr7;
                                                                iB3 = i36;
                                                            } else {
                                                                i11 = i18;
                                                                fArr3 = fArr7;
                                                                jArr7[i45] = (((long) (i40 & 127)) << i46) | (j17 & (~(255 << i46)));
                                                                if (iB3 == -1) {
                                                                    iB3 = G.b(jArr7, i36 + 1, i35);
                                                                }
                                                                objArr5[iB3] = objArr5[iB4];
                                                                objArr5[iB4] = objArr5[i36];
                                                                objArr5[i36] = objArr5[iB3];
                                                                fArr3[iB3] = fArr3[iB4];
                                                                fArr3[iB4] = fArr3[i36];
                                                                fArr3[i36] = fArr3[iB3];
                                                                i36--;
                                                            }
                                                            jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                            i36++;
                                                            fArr7 = fArr3;
                                                            i13 = i44;
                                                            wVar4 = wVar4;
                                                            length = i43;
                                                            j7 = j16;
                                                            j9 = j15;
                                                            i18 = i11;
                                                        }
                                                    }
                                                }
                                                j5 = j9;
                                                wVar3 = wVar4;
                                                i4 = length;
                                                i10 = i18;
                                                i8 = i13;
                                                j4 = j7;
                                                wVar3.f8805f = G.c(wVar3.f8803d) - wVar3.f8804e;
                                            }
                                            iB = wVar3.b(i10);
                                        }
                                        wVar3.f8804e++;
                                        int i47 = wVar3.f8805f;
                                        long[] jArr8 = wVar3.f8800a;
                                        int i48 = iB >> 3;
                                        long j18 = jArr8[i48];
                                        int i49 = (iB & 7) << 3;
                                        wVar3.f8805f = i47 - (((j18 >> i49) & 255) != 128 ? 0 : 1);
                                        int i50 = wVar3.f8803d;
                                        long j19 = (j18 & (~(255 << i49))) | (j5 << i49);
                                        jArr8[i48] = j19;
                                        jArr8[(((iB - 7) & i50) + (i50 & 7)) >> 3] = j19;
                                        i9 = ~iB;
                                        break;
                                    }
                                    i22 += 8;
                                    i21 = (i21 + i22) & i20;
                                    wVar4 = wVar4;
                                    i14 = i6;
                                    jArr3 = jArr2;
                                    i19 = i26;
                                    i15 = i7;
                                }
                                if (i9 < 0) {
                                    i9 = ~i9;
                                }
                                wVar3.f8801b[i9] = obj;
                                wVar3.f8802c[i9] = f4;
                                i5 = 8;
                            } else {
                                wVar3 = wVar4;
                                wVar5 = wVar5;
                                jArr2 = jArr3;
                                i4 = length;
                                i5 = i12;
                                j4 = j7;
                                i6 = i14;
                                i7 = i15;
                                i8 = i13;
                            }
                            j7 = j4 >> i5;
                            i12 = i5;
                            i13 = i8;
                            objArr2 = objArr2;
                            fArr4 = fArr4;
                            i14 = i6;
                            jArr3 = jArr2;
                            wVar5 = wVar5;
                            length = i4;
                            i15 = i7 + 1;
                            wVar4 = wVar3;
                        }
                        wVar = wVar4;
                        wVar2 = wVar5;
                        objArr = objArr2;
                        fArr = fArr4;
                        jArr = jArr3;
                        int i51 = length;
                        int i52 = i13;
                        if (i14 != i12) {
                            break;
                        }
                        i13 = i52;
                        length = i51;
                    } else {
                        wVar = wVar4;
                        wVar2 = wVar5;
                        objArr = objArr2;
                        fArr = fArr4;
                        jArr = jArr3;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    wVar4 = wVar;
                    objArr2 = objArr;
                    fArr4 = fArr;
                    jArr3 = jArr;
                    wVar5 = wVar2;
                    i12 = 8;
                    c4 = 7;
                    j6 = -9187201950435737472L;
                }
            } else {
                wVar = wVar4;
                wVar2 = wVar5;
            }
            wVar2.a();
            C0897t c0897t = D0().f11135l;
            if (c0897t != null && (snapshotObserver = c0897t.getSnapshotObserver()) != null) {
                snapshotObserver.a(j0Var, C0806e.f11313g, new c0(j0Var, this, 9));
            }
            w wVar6 = wVar2;
            Object[] objArr6 = wVar6.f8801b;
            long[] jArr9 = wVar6.f8800a;
            int length2 = jArr9.length - 2;
            if (length2 >= 0) {
                int i53 = 0;
                while (true) {
                    long j20 = jArr9[i53];
                    if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i54 = 8 - ((~(i53 - length2)) >>> 31);
                        long j21 = j20;
                        for (int i55 = 0; i55 < i54; i55++) {
                            if ((j21 & 255) < 128) {
                                if (objArr6[(i53 << 3) + i55] != null) {
                                    throw new ClassCastException();
                                }
                                if (wVar.c(null) < 0 && (nF0 = F0()) != null) {
                                    do {
                                        w wVar7 = nF0.f11237m;
                                        if (wVar7 != null && wVar7.c(null) >= 0) {
                                            break;
                                        } else {
                                            nF0 = nF0.F0();
                                        }
                                    } while (nF0 != null);
                                }
                            }
                            j21 >>= 8;
                        }
                        if (i54 != 8) {
                            break;
                        }
                    }
                    if (i53 == length2) {
                        break;
                    } else {
                        i53++;
                    }
                }
            }
            wVar.a();
        }
    }

    public final int z0(C0765n c0765n) {
        int iX0;
        if (C0() && (iX0 = x0(c0765n)) != Integer.MIN_VALUE) {
            return iX0 + ((int) (this.f10628h & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }
}
