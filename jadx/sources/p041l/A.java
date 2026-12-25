package p041l;

import E2.l;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8700f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A(int i4) {
        this.f8695a = G.f8722a;
        Object[] objArr = a.f8928c;
        this.f8696b = objArr;
        this.f8697c = objArr;
        if (i4 >= 0) {
            f(G.f(i4));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f8699e = 0;
        long[] jArr = this.f8695a;
        if (jArr != G.f8722a) {
            k.G(jArr);
            long[] jArr2 = this.f8695a;
            int i4 = this.f8698d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        k.F(this.f8697c, 0, this.f8698d);
        k.F(this.f8696b, 0, this.f8698d);
        this.f8700f = G.c(this.f8698d) - this.f8699e;
    }

    public final boolean b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8698d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8695a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = (((long) i5) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (l.a(this.f8696b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int c(int i4) {
        int i5 = this.f8698d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8695a;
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

    public final int d(Object obj) {
        long j4;
        int i4;
        int i5;
        int i6 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = this.f8698d;
        int i11 = i8 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8695a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            long j5 = ((jArr[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr[i13] >>> i14);
            long j6 = i9;
            int i15 = i9;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i11 + (Long.numberOfTrailingZeros(j8) >> 3)) & i10;
                if (l.a(this.f8696b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i16 = 8;
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iC = c(i8);
                long j9 = 128;
                long j10 = 255;
                if (this.f8700f != 0 || ((this.f8695a[iC >> 3] >> ((iC & 7) << 3)) & 255) == 254) {
                    j4 = j6;
                    i4 = 0;
                } else {
                    int i17 = this.f8698d;
                    if (i17 <= 8 || Long.compareUnsigned(((long) this.f8699e) * 32, ((long) i17) * 25) > 0) {
                        j4 = j6;
                        i4 = 0;
                        int iD = G.d(this.f8698d);
                        long[] jArr2 = this.f8695a;
                        Object[] objArr = this.f8696b;
                        Object[] objArr2 = this.f8697c;
                        int i18 = this.f8698d;
                        f(iD);
                        long[] jArr3 = this.f8695a;
                        Object[] objArr3 = this.f8696b;
                        Object[] objArr4 = this.f8697c;
                        int i19 = this.f8698d;
                        int i20 = 0;
                        while (i20 < i18) {
                            if (((jArr2[i20 >> 3] >> ((i20 & 7) << 3)) & j10) < 128) {
                                Object obj2 = objArr[i20];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                int iC2 = c(i21 >>> 7);
                                long j11 = i21 & 127;
                                int i22 = iC2 >> 3;
                                int i23 = (iC2 & 7) << 3;
                                long j12 = (jArr3[i22] & (~(255 << i23))) | (j11 << i23);
                                jArr3[i22] = j12;
                                jArr3[(((iC2 - 7) & i19) + (i19 & 7)) >> 3] = j12;
                                objArr3[iC2] = obj2;
                                objArr4[iC2] = objArr2[i20];
                            }
                            i20++;
                            jArr2 = jArr2;
                            objArr = objArr;
                            j10 = 255;
                        }
                    } else {
                        long[] jArr4 = this.f8695a;
                        int i24 = this.f8698d;
                        Object[] objArr5 = this.f8696b;
                        Object[] objArr6 = this.f8697c;
                        G.a(jArr4, i24);
                        int i25 = 0;
                        int iB = -1;
                        while (i25 != i24) {
                            int i26 = i25 >> 3;
                            int i27 = (i25 & 7) << 3;
                            long j13 = (jArr4[i26] >> i27) & 255;
                            if (j13 == j9) {
                                iB = i25;
                                i25++;
                            } else if (j13 != 254) {
                                i25++;
                            } else {
                                Object obj3 = objArr5[i25];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i6;
                                int i28 = iHashCode3 ^ (iHashCode3 << 16);
                                int i29 = i28 >>> 7;
                                int iC3 = c(i29);
                                int i30 = i29 & i24;
                                if (((iC3 - i30) & i24) / 8 == ((i25 - i30) & i24) / i16) {
                                    jArr4[i26] = (((long) (i28 & 127)) << i27) | (jArr4[i26] & (~(255 << i27)));
                                    jArr4[jArr4.length - 1] = jArr4[0];
                                    i25++;
                                    i16 = 8;
                                    i6 = -862048943;
                                } else {
                                    int i31 = i25;
                                    int i32 = iC3 >> 3;
                                    long j14 = jArr4[i32];
                                    int i33 = (iC3 & 7) << 3;
                                    if (((j14 >> i33) & 255) == j9) {
                                        jArr4[i32] = (((long) (i28 & 127)) << i33) | (j14 & (~(255 << i33)));
                                        jArr4[i26] = (jArr4[i26] & (~(255 << i27))) | (128 << i27);
                                        objArr5[iC3] = objArr5[i31];
                                        objArr5[i31] = null;
                                        objArr6[iC3] = objArr6[i31];
                                        objArr6[i31] = null;
                                        i5 = i31;
                                        iB = i5;
                                    } else {
                                        jArr4[i32] = (((long) (i28 & 127)) << i33) | (j14 & (~(255 << i33)));
                                        int i34 = iB;
                                        iB = i34 == -1 ? G.b(jArr4, i31 + 1, i24) : i34;
                                        objArr5[iB] = objArr5[iC3];
                                        objArr5[iC3] = objArr5[i31];
                                        objArr5[i31] = objArr5[iB];
                                        objArr6[iB] = objArr6[iC3];
                                        objArr6[iC3] = objArr6[i31];
                                        objArr6[i31] = objArr6[iB];
                                        i5 = i31 - 1;
                                    }
                                    jArr4[jArr4.length - 1] = jArr4[0];
                                    i25 = i5 + 1;
                                    j6 = j6;
                                    i16 = 8;
                                    i6 = -862048943;
                                    j9 = 128;
                                }
                            }
                        }
                        j4 = j6;
                        i4 = 0;
                        this.f8700f = G.c(this.f8698d) - this.f8699e;
                    }
                    iC = c(i8);
                }
                this.f8699e++;
                int i35 = this.f8700f;
                long[] jArr5 = this.f8695a;
                int i36 = iC >> 3;
                long j15 = jArr5[i36];
                int i37 = (iC & 7) << 3;
                this.f8700f = i35 - (((j15 >> i37) & 255) != 128 ? i4 : 1);
                int i38 = this.f8698d;
                long j16 = (j15 & (~(255 << i37))) | (j4 << i37);
                jArr5[i36] = j16;
                jArr5[(((iC - 7) & i38) + (i38 & 7)) >> 3] = j16;
                return ~iC;
            }
            i12 += 8;
            i11 = (i11 + i12) & i10;
            i9 = i15;
            i6 = -862048943;
        }
    }

    public final Object e(Object obj) {
        int iNumberOfTrailingZeros;
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8698d;
        int i8 = i5 >>> 7;
        loop0: while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8695a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (l.a(this.f8696b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f8697c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        if (a3.f8699e != this.f8699e) {
            return false;
        }
        Object[] objArr = this.f8696b;
        Object[] objArr2 = this.f8697c;
        long[] jArr = this.f8695a;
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
                            Object obj2 = objArr[i7];
                            Object obj3 = objArr2[i7];
                            if (obj3 == null) {
                                if (a3.e(obj2) != null || !a3.b(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(a3.e(obj2))) {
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

    public final void f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8698d = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8695a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8700f = G.c(this.f8698d) - this.f8699e;
        this.f8696b = new Object[iMax];
        this.f8697c = new Object[iMax];
    }

    public final Object g(Object obj) {
        int iNumberOfTrailingZeros;
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8698d;
        int i8 = i5 >>> 7;
        loop0: while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8695a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (l.a(this.f8696b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return h(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object h(int i4) {
        this.f8699e--;
        long[] jArr = this.f8695a;
        int i5 = this.f8698d;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f8696b[i4] = null;
        Object[] objArr = this.f8697c;
        Object obj = objArr[i4];
        objArr[i4] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f8696b;
        Object[] objArr2 = this.f8697c;
        long[] jArr = this.f8695a;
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
                            Object obj2 = objArr2[i8];
                            iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    public final void i(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0) {
            iD = ~iD;
        }
        this.f8696b[iD] = obj;
        this.f8697c[iD] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT, PHI: r8
      0x0070: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[LOOP:0: B:9:0x001e->B:27:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[EDGE_INSN: B:31:0x0075->B:28:0x0075 BREAK  A[LOOP:0: B:9:0x001e->B:27:0x0072], SYNTHETIC] */
    public final String toString() {
        if (this.f8699e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f8696b;
        Object[] objArr2 = this.f8697c;
        long[] jArr = this.f8695a;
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
                            Object obj2 = objArr2[i8];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i5++;
                            if (i5 < this.f8699e) {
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:8) call: l.A.<init>(int):void type: THIS */
    public /* synthetic */ A() {
        this(6);
    }
}
