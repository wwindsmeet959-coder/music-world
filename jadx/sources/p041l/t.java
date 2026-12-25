package p041l;

import E2.l;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8788e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(int i4) {
        this.f8784a = G.f8722a;
        this.f8785b = l.f8755a;
        if (i4 >= 0) {
            e(G.f(i4));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(int i4) {
        long j4;
        int iD;
        boolean z3;
        int i5;
        int i6 = this.f8787d;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i7 = iHashCode ^ (iHashCode << 16);
        int i8 = i7 >>> 7;
        int i9 = i7 & 127;
        int i10 = this.f8786c;
        int i11 = i8 & i10;
        int i12 = 0;
        loop0: while (true) {
            long[] jArr = this.f8784a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            int i15 = 1;
            int i16 = i12;
            long j5 = (((-i14) >> 63) & (jArr[i13 + 1] << (64 - i14))) | (jArr[i13] >>> i14);
            long j6 = i9;
            int i17 = i8;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                iD = (i11 + (Long.numberOfTrailingZeros(j8) >> 3)) & i10;
                if (this.f8785b[iD] == i4) {
                    i6 = i6;
                    z3 = true;
                    break loop0;
                }
            }
            if ((((~j5) << 6) & j5 & (-9187201950435737472L)) != 0) {
                int iD2 = d(i17);
                long j9 = 128;
                if (this.f8788e != 0 || ((this.f8784a[iD2 >> 3] >> ((iD2 & 7) << 3)) & 255) == 254) {
                    i6 = i6;
                    j4 = j6;
                    iD = iD2;
                } else {
                    int i18 = this.f8786c;
                    if (i18 > 8) {
                        j4 = j6;
                        if (Long.compareUnsigned(((long) this.f8787d) * 32, ((long) i18) * 25) <= 0) {
                            long[] jArr2 = this.f8784a;
                            int i19 = this.f8786c;
                            int[] iArr = this.f8785b;
                            G.a(jArr2, i19);
                            int i20 = 0;
                            int iB = -1;
                            while (i20 != i19) {
                                int i21 = i20 >> 3;
                                int i22 = (i20 & 7) << 3;
                                long j10 = (jArr2[i21] >> i22) & 255;
                                if (j10 == j9) {
                                    iB = i20;
                                    i20++;
                                } else if (j10 != 254) {
                                    i20++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr[i20]) * (-862048943);
                                    int i23 = iB;
                                    int i24 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i25 = i24 >>> 7;
                                    int iD3 = d(i25);
                                    int i26 = i25 & i19;
                                    int i27 = i20;
                                    if (((iD3 - i26) & i19) / 8 == ((i20 - i26) & i19) / 8) {
                                        jArr2[i21] = (jArr2[i21] & (~(255 << i22))) | (((long) (i24 & 127)) << i22);
                                        jArr2[jArr2.length - i15] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i20 = i27 + 1;
                                        iB = i23;
                                    } else {
                                        int i28 = iD3 >> 3;
                                        long j11 = jArr2[i28];
                                        int i29 = (iD3 & 7) << 3;
                                        if (((j11 >> i29) & 255) == 128) {
                                            jArr2[i28] = ((~(255 << i29)) & j11) | (((long) (i24 & 127)) << i29);
                                            jArr2[i21] = (jArr2[i21] & (~(255 << i22))) | (128 << i22);
                                            iArr[iD3] = iArr[i27];
                                            iArr[i27] = 0;
                                            i5 = i27;
                                            iB = i5;
                                        } else {
                                            jArr2[i28] = (((long) (i24 & 127)) << i29) | (j11 & (~(255 << i29)));
                                            iB = i23 == -1 ? G.b(jArr2, i27 + 1, i19) : i23;
                                            iArr[iB] = iArr[iD3];
                                            iArr[iD3] = iArr[i27];
                                            iArr[i27] = iArr[iB];
                                            i5 = i27 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i20 = i5 + 1;
                                        i15 = 1;
                                        i6 = i6;
                                    }
                                    j9 = 128;
                                }
                            }
                            i6 = i6;
                            this.f8788e = G.c(this.f8786c) - this.f8787d;
                        }
                        iD = d(i17);
                    } else {
                        j4 = j6;
                    }
                    int iD4 = G.d(this.f8786c);
                    long[] jArr3 = this.f8784a;
                    int[] iArr2 = this.f8785b;
                    int i30 = this.f8786c;
                    e(iD4);
                    long[] jArr4 = this.f8784a;
                    int[] iArr3 = this.f8785b;
                    int i31 = this.f8786c;
                    for (int i32 = 0; i32 < i30; i32++) {
                        if (((jArr3[i32 >> 3] >> ((i32 & 7) << 3)) & 255) < 128) {
                            int i33 = iArr2[i32];
                            int iHashCode3 = Integer.hashCode(i33) * (-862048943);
                            int i34 = iHashCode3 ^ (iHashCode3 << 16);
                            int iD5 = d(i34 >>> 7);
                            long j12 = i34 & 127;
                            int i35 = iD5 >> 3;
                            int i36 = (iD5 & 7) << 3;
                            long j13 = (j12 << i36) | (jArr4[i35] & (~(255 << i36)));
                            jArr4[i35] = j13;
                            jArr4[(((iD5 - 7) & i31) + (i31 & 7)) >> 3] = j13;
                            iArr3[iD5] = i33;
                        }
                    }
                    iD = d(i17);
                }
                z3 = true;
                this.f8787d++;
                int i37 = this.f8788e;
                long[] jArr5 = this.f8784a;
                int i38 = iD >> 3;
                long j14 = jArr5[i38];
                int i39 = (iD & 7) << 3;
                this.f8788e = i37 - (((j14 >> i39) & 255) == 128 ? 1 : 0);
                int i40 = this.f8786c;
                long j15 = (j14 & (~(255 << i39))) | (j4 << i39);
                jArr5[i38] = j15;
                jArr5[(((iD - 7) & i40) + (i40 & 7)) >> 3] = j15;
                break;
            }
            i12 = i16 + 8;
            i11 = (i11 + i12) & i10;
            i8 = i17;
        }
        this.f8785b[iD] = i4;
        if (this.f8787d != i6) {
            return z3;
        }
        return false;
    }

    public final void b() {
        this.f8787d = 0;
        long[] jArr = this.f8784a;
        if (jArr != G.f8722a) {
            k.G(jArr);
            long[] jArr2 = this.f8784a;
            int i4 = this.f8786c;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        this.f8788e = G.c(this.f8786c) - this.f8787d;
    }

    public final boolean c(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8786c;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr = this.f8784a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8785b[iNumberOfTrailingZeros] == i4) {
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

    public final int d(int i4) {
        int i5 = this.f8786c;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8784a;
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

    public final void e(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8786c = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8784a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8788e = G.c(this.f8786c) - this.f8787d;
        this.f8785b = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.f8787d != this.f8787d) {
            return false;
        }
        int[] iArr = this.f8785b;
        long[] jArr = this.f8784a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128 && !tVar.c(iArr[(i4 << 3) + i6])) {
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
        this.f8787d--;
        long[] jArr = this.f8784a;
        int i5 = this.f8786c;
        int i6 = i4 >> 3;
        int i7 = (i4 & 7) << 3;
        long j4 = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        jArr[i6] = j4;
        jArr[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j4;
    }

    public final int hashCode() {
        int[] iArr = this.f8785b;
        long[] jArr = this.f8784a;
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
                            iHashCode = Integer.hashCode(iArr[(i5 << 3) + i7]) + iHashCode;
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

    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT, PHI: r7
      0x005d: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:18:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[LOOP:0: B:5:0x0018->B:20:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f8785b;
        long[] jArr = this.f8784a;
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
                        int i8 = iArr[(i4 << 3) + i7];
                        if (i5 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i5 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(i8);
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

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:8) call: l.t.<init>(int):void type: THIS */
    public /* synthetic */ t() {
        this(6);
    }
}
