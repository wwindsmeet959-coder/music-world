package p041l;

import E2.l;
import java.util.NoSuchElementException;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8811f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(int i4) {
        this.f8806a = G.f8722a;
        this.f8807b = a.f8928c;
        this.f8808c = l.f8755a;
        if (i4 >= 0) {
            d(G.f(i4));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i4) {
        int i5 = this.f8809d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8806a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = j4 & ((~j4) << 7) & (-9187201950435737472L);
            if (j5 != 0) {
                return (i6 + (Long.numberOfTrailingZeros(j5) >> 3)) & i5;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
    }

    public final int b(Object obj) {
        long j4;
        int i4;
        int i5 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f8809d;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f8806a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j5 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j6 = i8;
            int i14 = i8;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j8) >> 3)) & i9;
                if (l.a(this.f8807b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i15 = 8;
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iA = a(i7);
                long j9 = 128;
                long j10 = 255;
                if (this.f8811f != 0 || ((this.f8806a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j4 = j6;
                    i4 = 0;
                } else {
                    int i16 = this.f8809d;
                    if (i16 <= 8 || Long.compareUnsigned(((long) this.f8810e) * 32, ((long) i16) * 25) > 0) {
                        j4 = j6;
                        i4 = 0;
                        int iD = G.d(this.f8809d);
                        long[] jArr2 = this.f8806a;
                        Object[] objArr = this.f8807b;
                        int[] iArr = this.f8808c;
                        int i17 = this.f8809d;
                        d(iD);
                        long[] jArr3 = this.f8806a;
                        Object[] objArr2 = this.f8807b;
                        int[] iArr2 = this.f8808c;
                        int i18 = this.f8809d;
                        int i19 = 0;
                        while (i19 < i17) {
                            if (((jArr2[i19 >> 3] >> ((i19 & 7) << 3)) & j10) < 128) {
                                Object obj2 = objArr[i19];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i20 = iHashCode2 ^ (iHashCode2 << 16);
                                int iA2 = a(i20 >>> 7);
                                long j11 = i20 & 127;
                                int i21 = iA2 >> 3;
                                int i22 = (iA2 & 7) << 3;
                                long j12 = (jArr3[i21] & (~(255 << i22))) | (j11 << i22);
                                jArr3[i21] = j12;
                                jArr3[(((iA2 - 7) & i18) + (i18 & 7)) >> 3] = j12;
                                objArr2[iA2] = obj2;
                                iArr2[iA2] = iArr[i19];
                            }
                            i19++;
                            jArr2 = jArr2;
                            objArr = objArr;
                            j10 = 255;
                        }
                    } else {
                        long[] jArr4 = this.f8806a;
                        int i23 = this.f8809d;
                        Object[] objArr3 = this.f8807b;
                        int[] iArr3 = this.f8808c;
                        G.a(jArr4, i23);
                        int i24 = 0;
                        int iB = -1;
                        while (i24 != i23) {
                            int i25 = i24 >> 3;
                            int i26 = (i24 & 7) << 3;
                            long j13 = (jArr4[i25] >> i26) & 255;
                            if (j13 == j9) {
                                iB = i24;
                                i24++;
                            } else if (j13 != 254) {
                                i24++;
                            } else {
                                Object obj3 = objArr3[i24];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i5;
                                int i27 = iHashCode3 ^ (iHashCode3 << 16);
                                int i28 = i27 >>> 7;
                                int iA3 = a(i28);
                                int i29 = i28 & i23;
                                if (((iA3 - i29) & i23) / 8 == ((i24 - i29) & i23) / i15) {
                                    jArr4[i25] = (((long) (i27 & 127)) << i26) | (jArr4[i25] & (~(255 << i26)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i24++;
                                    i15 = 8;
                                    i5 = -862048943;
                                } else {
                                    int i30 = i24;
                                    int i31 = iA3 >> 3;
                                    long j14 = jArr4[i31];
                                    int i32 = (iA3 & 7) << 3;
                                    if (((j14 >> i32) & 255) == j9) {
                                        jArr4[i31] = (((long) (i27 & 127)) << i32) | (j14 & (~(255 << i32)));
                                        jArr4[i25] = (jArr4[i25] & (~(255 << i26))) | (128 << i26);
                                        objArr3[iA3] = objArr3[i30];
                                        objArr3[i30] = null;
                                        iArr3[iA3] = iArr3[i30];
                                        iArr3[i30] = 0;
                                        iB = i30;
                                    } else {
                                        jArr4[i31] = (((long) (i27 & 127)) << i32) | (j14 & (~(255 << i32)));
                                        int i33 = iB;
                                        iB = i33 == -1 ? G.b(jArr4, i30 + 1, i23) : i33;
                                        objArr3[iB] = objArr3[iA3];
                                        objArr3[iA3] = objArr3[i30];
                                        objArr3[i30] = objArr3[iB];
                                        iArr3[iB] = iArr3[iA3];
                                        iArr3[iA3] = iArr3[i30];
                                        iArr3[i30] = iArr3[iB];
                                        i30--;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i24 = i30 + 1;
                                    j6 = j6;
                                    i15 = 8;
                                    i5 = -862048943;
                                    j9 = 128;
                                }
                            }
                        }
                        j4 = j6;
                        i4 = 0;
                        this.f8811f = G.c(this.f8809d) - this.f8810e;
                    }
                    iA = a(i7);
                }
                this.f8810e++;
                int i34 = this.f8811f;
                long[] jArr5 = this.f8806a;
                int i35 = iA >> 3;
                long j15 = jArr5[i35];
                int i36 = (iA & 7) << 3;
                this.f8811f = i34 - (((j15 >> i36) & 255) != 128 ? i4 : 1);
                int i37 = this.f8809d;
                long j16 = (j15 & (~(255 << i36))) | (j4 << i36);
                jArr5[i35] = j16;
                jArr5[(((iA - 7) & i37) + (i37 & 7)) >> 3] = j16;
                return ~iA;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i8 = i14;
            i5 = -862048943;
        }
    }

    public final int c(Object obj) {
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8809d;
        int i8 = i5 >>> 7;
        while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8806a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (l.a(this.f8807b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
    }

    public final void d(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8809d = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8806a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8811f = G.c(this.f8809d) - this.f8810e;
        this.f8807b = new Object[iMax];
        this.f8808c = new int[iMax];
    }

    public final void e(int i4) {
        this.f8810e--;
        long[] jArr = this.f8806a;
        int i5 = this.f8809d;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f8807b[i4] = null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[LOOP:0: B:14:0x0023->B:30:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (xVar.f8810e != this.f8810e) {
            return false;
        }
        Object[] objArr = this.f8807b;
        int[] iArr = this.f8808c;
        long[] jArr = this.f8806a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj2 = objArr[i7];
                            int i8 = iArr[i7];
                            int iC = xVar.c(obj2);
                            if (iC < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i8 != xVar.f8808c[iC]) {
                                return false;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 == 8) {
                        if (i4 != length) {
                            i4++;
                        }
                    }
                } else if (i4 != length) {
                    i4++;
                }
            }
        }
        return true;
    }

    public final void f(int i4, Object obj) {
        int iB = b(obj);
        if (iB < 0) {
            iB = ~iB;
        }
        this.f8807b[iB] = obj;
        this.f8808c[iB] = i4;
    }

    public final int hashCode() {
        Object[] objArr = this.f8807b;
        int[] iArr = this.f8808c;
        long[] jArr = this.f8806a;
        int length = jArr.length - 2;
        int i4 = 0;
        if (length >= 0) {
            int i5 = 0;
            int iHashCode = 0;
            while (true) {
                long j4 = jArr[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj = objArr[i8];
                            iHashCode += Integer.hashCode(iArr[i8]) ^ (obj != null ? obj.hashCode() : 0);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        return iHashCode;
                    }
                }
                if (i5 != length) {
                    i5++;
                } else {
                    i4 = iHashCode;
                }
            }
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f8810e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f8807b;
        int[] iArr = this.f8808c;
        long[] jArr = this.f8806a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = (i4 << 3) + i7;
                            Object obj = objArr[i8];
                            int i9 = iArr[i8];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i9);
                            i5++;
                            if (i5 < this.f8810e) {
                                sb.append(", ");
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("s.append('}').toString()", string);
        return string;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:9) call: l.x.<init>(int):void type: THIS */
    public /* synthetic */ x() {
        this(6);
    }
}
