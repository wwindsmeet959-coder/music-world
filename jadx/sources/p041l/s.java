package p041l;

import E2.l;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8783f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(int i4) {
        this.f8778a = G.f8722a;
        this.f8779b = l.f8755a;
        this.f8780c = a.f8928c;
        if (i4 >= 0) {
            g(G.f(i4));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f8782e = 0;
        long[] jArr = this.f8778a;
        if (jArr != G.f8722a) {
            k.G(jArr);
            long[] jArr2 = this.f8778a;
            int i4 = this.f8781d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        k.F(this.f8780c, 0, this.f8781d);
        this.f8783f = G.c(this.f8781d) - this.f8782e;
    }

    public final boolean b(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8781d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8778a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8779b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final boolean c(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8781d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8778a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8779b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0092  */
    public final int d(int i4) {
        long j4;
        int i5;
        int[] iArr;
        int i6;
        byte b4 = -862048943;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = this.f8781d;
        int i11 = i8 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8778a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            long j5 = ((jArr[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr[i13] >>> i14);
            long j6 = i9;
            int i15 = i12;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i11 + (Long.numberOfTrailingZeros(j8) >> 3)) & i10;
                if (this.f8779b[iNumberOfTrailingZeros] == i4) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iE = e(i8);
                long j9 = 128;
                long j10 = 255;
                if (this.f8783f == 0) {
                    long j11 = 254;
                    if (((this.f8778a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                        j4 = j6;
                    } else {
                        int i16 = this.f8781d;
                        if (i16 > 8) {
                            i5 = i8;
                            if (Long.compareUnsigned(((long) this.f8782e) * 32, ((long) i16) * 25) <= 0) {
                                long[] jArr2 = this.f8778a;
                                int i17 = this.f8781d;
                                int[] iArr2 = this.f8779b;
                                Object[] objArr = this.f8780c;
                                G.a(jArr2, i17);
                                int i18 = 0;
                                int iB = -1;
                                while (i18 != i17) {
                                    int i19 = i18 >> 3;
                                    int i20 = (i18 & 7) << 3;
                                    long j12 = (jArr2[i19] >> i20) & 255;
                                    if (j12 == j9) {
                                        iB = i18;
                                        i18++;
                                    } else if (j12 != j11) {
                                        i18++;
                                    } else {
                                        int iHashCode2 = Integer.hashCode(iArr2[i18]) * (-862048943);
                                        int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i22 = i21 >>> 7;
                                        int iE2 = e(i22);
                                        int i23 = i22 & i17;
                                        if (((iE2 - i23) & i17) / 8 == ((i18 - i23) & i17) / 8) {
                                            jArr2[i19] = (jArr2[i19] & (~(255 << i20))) | (((long) (i21 & 127)) << i20);
                                            jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i18++;
                                        } else {
                                            int i24 = i18;
                                            int i25 = iE2 >> 3;
                                            long j13 = jArr2[i25];
                                            int i26 = (iE2 & 7) << 3;
                                            if (((j13 >> i26) & 255) == 128) {
                                                iArr = iArr2;
                                                jArr2[i25] = ((~(255 << i26)) & j13) | (((long) (i21 & 127)) << i26);
                                                jArr2[i19] = (jArr2[i19] & (~(255 << i20))) | (128 << i20);
                                                iArr[iE2] = iArr[i24];
                                                iArr[i24] = 0;
                                                objArr[iE2] = objArr[i24];
                                                objArr[i24] = null;
                                                iB = i24;
                                                i6 = i17;
                                            } else {
                                                int i27 = i17;
                                                iArr = iArr2;
                                                jArr2[i25] = (((long) (i21 & 127)) << i26) | ((~(255 << i26)) & j13);
                                                int i28 = iB;
                                                if (i28 == -1) {
                                                    i6 = i27;
                                                    iB = G.b(jArr2, i24 + 1, i6);
                                                } else {
                                                    i6 = i27;
                                                    iB = i28;
                                                }
                                                iArr[iB] = iArr[iE2];
                                                iArr[iE2] = iArr[i24];
                                                iArr[i24] = iArr[iB];
                                                objArr[iB] = objArr[iE2];
                                                objArr[iE2] = objArr[i24];
                                                objArr[i24] = objArr[iB];
                                                i24--;
                                            }
                                            jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i18 = i24 + 1;
                                            i17 = i6;
                                            j6 = j6;
                                            iArr2 = iArr;
                                        }
                                        j9 = 128;
                                        j11 = 254;
                                    }
                                }
                                j4 = j6;
                                this.f8783f = G.c(this.f8781d) - this.f8782e;
                            }
                            iE = e(i5);
                        } else {
                            i5 = i8;
                        }
                        j4 = j6;
                        int iD = G.d(this.f8781d);
                        long[] jArr3 = this.f8778a;
                        int[] iArr3 = this.f8779b;
                        Object[] objArr2 = this.f8780c;
                        int i29 = this.f8781d;
                        g(iD);
                        long[] jArr4 = this.f8778a;
                        int[] iArr4 = this.f8779b;
                        Object[] objArr3 = this.f8780c;
                        int i30 = this.f8781d;
                        int i31 = 0;
                        while (i31 < i29) {
                            if (((jArr3[i31 >> 3] >> ((i31 & 7) << 3)) & j10) < 128) {
                                int i32 = iArr3[i31];
                                int iHashCode3 = Integer.hashCode(i32) * (-862048943);
                                int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                int iE3 = e(i33 >>> 7);
                                long j14 = i33 & 127;
                                int i34 = iE3 >> 3;
                                int i35 = (iE3 & 7) << 3;
                                long j15 = (jArr4[i34] & (~(255 << i35))) | (j14 << i35);
                                jArr4[i34] = j15;
                                jArr4[(((iE3 - 7) & i30) + (i30 & 7)) >> 3] = j15;
                                iArr4[iE3] = i32;
                                objArr3[iE3] = objArr2[i31];
                            }
                            i31++;
                            jArr3 = jArr3;
                            iArr3 = iArr3;
                            j10 = 255;
                        }
                        iE = e(i5);
                    }
                } else {
                    j4 = j6;
                }
                this.f8782e++;
                int i36 = this.f8783f;
                long[] jArr5 = this.f8778a;
                int i37 = iE >> 3;
                long j16 = jArr5[i37];
                int i38 = (iE & 7) << 3;
                this.f8783f = i36 - (((j16 >> i38) & 255) != 128 ? 0 : 1);
                int i39 = this.f8781d;
                long j17 = (j16 & (~(255 << i38))) | (j4 << i38);
                jArr5[i37] = j17;
                jArr5[(((iE - 7) & i39) + (i39 & 7)) >> 3] = j17;
                return iE;
            }
            i12 = i15 + 8;
            i11 = (i11 + i12) & i10;
            b4 = b4;
        }
    }

    public final int e(int i4) {
        int i5 = this.f8781d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8778a;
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

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (sVar.f8782e != this.f8782e) {
            return false;
        }
        int[] iArr = this.f8779b;
        Object[] objArr = this.f8780c;
        long[] jArr = this.f8778a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            int i8 = iArr[i7];
                            Object obj2 = objArr[i7];
                            if (obj2 == null) {
                                if (sVar.f(i8) != null || !sVar.c(i8)) {
                                    return false;
                                }
                            } else if (!obj2.equals(sVar.f(i8))) {
                                return false;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    public final Object f(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8781d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8778a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8779b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f8780c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void g(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8781d = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8778a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8783f = G.c(this.f8781d) - this.f8782e;
        this.f8779b = new int[iMax];
        this.f8780c = new Object[iMax];
    }

    public final Object h(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8781d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8778a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8779b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.f8782e--;
        long[] jArr2 = this.f8778a;
        int i12 = this.f8781d;
        int i13 = iNumberOfTrailingZeros >> 3;
        int i14 = (iNumberOfTrailingZeros & 7) << 3;
        long j7 = (jArr2[i13] & (~(255 << i14))) | (254 << i14);
        jArr2[i13] = j7;
        jArr2[(((iNumberOfTrailingZeros - 7) & i12) + (i12 & 7)) >> 3] = j7;
        Object[] objArr = this.f8780c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.f8779b;
        Object[] objArr = this.f8780c;
        long[] jArr = this.f8778a;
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
                            int i9 = iArr[i8];
                            Object obj = objArr[i8];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i9);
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

    public final void i(int i4, Object obj) {
        int iD = d(i4);
        this.f8779b[iD] = i4;
        this.f8780c[iD] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f8782e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f8779b;
        Object[] objArr = this.f8780c;
        long[] jArr = this.f8778a;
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
                            int i9 = iArr[i8];
                            Object obj = objArr[i8];
                            sb.append(i9);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i5++;
                            if (i5 < this.f8782e) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:9) call: l.s.<init>(int):void type: THIS */
    public /* synthetic */ s() {
        this(6);
    }
}
