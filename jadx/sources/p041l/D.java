package p041l;

import E2.l;
import J.U0;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8719e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(int i4) {
        this.f8715a = G.f8722a;
        this.f8716b = a.f8928c;
        if (i4 >= 0) {
            f(G.f(i4));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i4 = this.f8718d;
        this.f8716b[d(obj)] = obj;
        return this.f8718d != i4;
    }

    public final void b() {
        this.f8718d = 0;
        long[] jArr = this.f8715a;
        if (jArr != G.f8722a) {
            k.G(jArr);
            long[] jArr2 = this.f8715a;
            int i4 = this.f8717c;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        k.F(this.f8716b, 0, this.f8717c);
        this.f8719e = G.c(this.f8717c) - this.f8718d;
    }

    public final boolean c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8717c;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8715a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = (((long) i5) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (l.a(this.f8716b[iNumberOfTrailingZeros], obj)) {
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

    public final int d(Object obj) {
        long j4;
        int i4;
        int i5;
        int i6;
        int i7 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f8717c;
        int i12 = i9 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f8715a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j5 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j6 = i10;
            int i16 = i10;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j8) >> 3)) & i11;
                if (l.a(this.f8716b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i17 = 8;
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iE = e(i9);
                long j9 = 128;
                long j10 = 255;
                if (this.f8719e != 0 || ((this.f8715a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                    j4 = j6;
                    i4 = 0;
                } else {
                    int i18 = this.f8717c;
                    if (i18 <= 8 || Long.compareUnsigned(((long) this.f8718d) * 32, ((long) i18) * 25) > 0) {
                        j4 = j6;
                        i4 = 0;
                        int iD = G.d(this.f8717c);
                        long[] jArr2 = this.f8715a;
                        Object[] objArr = this.f8716b;
                        int i19 = this.f8717c;
                        f(iD);
                        long[] jArr3 = this.f8715a;
                        Object[] objArr2 = this.f8716b;
                        int i20 = this.f8717c;
                        int i21 = 0;
                        while (i21 < i19) {
                            if (((jArr2[i21 >> 3] >> ((i21 & 7) << 3)) & j10) < 128) {
                                Object obj2 = objArr[i21];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i22 = iHashCode2 ^ (iHashCode2 << 16);
                                int iE2 = e(i22 >>> 7);
                                long j11 = i22 & 127;
                                int i23 = iE2 >> 3;
                                int i24 = (iE2 & 7) << 3;
                                long j12 = (j11 << i24) | (jArr3[i23] & (~(255 << i24)));
                                jArr3[i23] = j12;
                                jArr3[(((iE2 - 7) & i20) + (i20 & 7)) >> 3] = j12;
                                objArr2[iE2] = obj2;
                            }
                            i21++;
                            j10 = 255;
                        }
                    } else {
                        long[] jArr4 = this.f8715a;
                        int i25 = this.f8717c;
                        Object[] objArr3 = this.f8716b;
                        G.a(jArr4, i25);
                        int i26 = 0;
                        int i27 = -1;
                        while (i26 != i25) {
                            int i28 = i26 >> 3;
                            int i29 = (i26 & 7) << 3;
                            long j13 = (jArr4[i28] >> i29) & 255;
                            if (j13 == j9) {
                                i27 = i26;
                                i26++;
                            } else if (j13 != 254) {
                                i26++;
                            } else {
                                Object obj3 = objArr3[i26];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i7;
                                int i30 = iHashCode3 ^ (iHashCode3 << 16);
                                int i31 = i30 >>> 7;
                                int iE3 = e(i31);
                                int i32 = i31 & i25;
                                if (((iE3 - i32) & i25) / 8 == ((i26 - i32) & i25) / i17) {
                                    jArr4[i28] = (((long) (i30 & 127)) << i29) | (jArr4[i28] & (~(255 << i29)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i26++;
                                } else {
                                    int iB = i27;
                                    int i33 = iE3 >> 3;
                                    long j14 = jArr4[i33];
                                    int i34 = (iE3 & 7) << 3;
                                    if (((j14 >> i34) & 255) == 128) {
                                        i6 = i26;
                                        jArr4[i33] = (j14 & (~(255 << i34))) | (((long) (i30 & 127)) << i34);
                                        jArr4[i28] = (jArr4[i28] & (~(255 << i29))) | (128 << i29);
                                        objArr3[iE3] = objArr3[i6];
                                        objArr3[i6] = null;
                                        i5 = i6;
                                    } else {
                                        int i35 = i26;
                                        jArr4[i33] = (j14 & (~(255 << i34))) | (((long) (i30 & 127)) << i34);
                                        if (iB == -1) {
                                            iB = G.b(jArr4, i35 + 1, i25);
                                        }
                                        objArr3[iB] = objArr3[iE3];
                                        objArr3[iE3] = objArr3[i35];
                                        objArr3[i35] = objArr3[iB];
                                        i5 = i35 - 1;
                                        i6 = iB;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i26 = i5 + 1;
                                    i27 = i6;
                                    j6 = j6;
                                }
                                i17 = 8;
                                i7 = -862048943;
                                j9 = 128;
                            }
                        }
                        j4 = j6;
                        i4 = 0;
                        this.f8719e = G.c(this.f8717c) - this.f8718d;
                    }
                    iE = e(i9);
                }
                this.f8718d++;
                int i36 = this.f8719e;
                long[] jArr5 = this.f8715a;
                int i37 = iE >> 3;
                long j15 = jArr5[i37];
                int i38 = (iE & 7) << 3;
                this.f8719e = i36 - (((j15 >> i38) & 255) != 128 ? i4 : 1);
                int i39 = this.f8717c;
                long j16 = (j15 & (~(255 << i38))) | (j4 << i38);
                jArr5[i37] = j16;
                jArr5[(((iE - 7) & i39) + (i39 & 7)) >> 3] = j16;
                return iE;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
            i10 = i16;
            i7 = -862048943;
        }
    }

    public final int e(int i4) {
        int i5 = this.f8717c;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8715a;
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

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d4 = (D) obj;
        if (d4.f8718d != this.f8718d) {
            return false;
        }
        Object[] objArr = this.f8716b;
        long[] jArr = this.f8715a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128 && !d4.c(objArr[(i4 << 3) + i6])) {
                            return false;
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

    public final void f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8717c = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8715a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8719e = G.c(this.f8717c) - this.f8718d;
        this.f8716b = new Object[iMax];
    }

    public final boolean g() {
        return this.f8718d == 0;
    }

    public final boolean h() {
        return this.f8718d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f8716b;
        long[] jArr = this.f8715a;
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
                            Object obj = objArr[(i5 << 3) + i7];
                            iHashCode += obj != null ? obj.hashCode() : 0;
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

    public final void i(D d4) {
        l.e("elements", d4);
        Object[] objArr = d4.f8716b;
        long[] jArr = d4.f8715a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8 - ((~(i4 - length)) >>> 31);
                for (int i6 = 0; i6 < i5; i6++) {
                    if ((255 & j4) < 128) {
                        Object obj = objArr[(i4 << 3) + i6];
                        this.f8716b[d(obj)] = obj;
                    }
                    j4 >>= 8;
                }
                if (i5 != 8) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final boolean j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8717c;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8715a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j5 = (((long) i5) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (l.a(this.f8716b[iNumberOfTrailingZeros], obj)) {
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
        boolean z3 = iNumberOfTrailingZeros >= 0;
        if (z3) {
            k(iNumberOfTrailingZeros);
        }
        return z3;
    }

    public final void k(int i4) {
        this.f8718d--;
        long[] jArr = this.f8715a;
        int i5 = this.f8717c;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
        this.f8716b[i4] = null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[DONT_INVERT, PHI: r8
      0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:6:0x0029, B:18:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[LOOP:0: B:5:0x001b->B:20:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x006b A[SYNTHETIC] */
    public final String toString() {
        U0 u4 = new U0(this, 1);
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.f8716b;
        long[] jArr = this.f8715a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            long j4 = jArr[i4];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j4) < 128) {
                        Object obj = objArr[(i4 << 3) + i7];
                        if (i5 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i5 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) u4.invoke(obj));
                        i5++;
                    }
                    j4 >>= 8;
                }
                if (i6 == 8) {
                    if (i4 == length) {
                        i4++;
                    }
                }
                sb.append((CharSequence) "]");
                break;
            }
            if (i4 == length) {
                sb.append((CharSequence) "]");
                break;
            }
            i4++;
        }
        String string = sb.toString();
        l.d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:7) call: l.D.<init>(int):void type: THIS */
    public /* synthetic */ D() {
        this(6);
    }
}
