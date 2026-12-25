package p009c0;

import I0.E;
import P0.i;
import T2.I;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p005b0.d;
import p012d0.b;
import p012d0.c;
import p012d0.m;
import p012d0.q;

/* JADX INFO: renamed from: c0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0514p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f7286a = new E(15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f7287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f7288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f7289d;

    public static final BlendMode A(int i4) {
        if (o(i4, 0)) {
            return BlendMode.CLEAR;
        }
        if (o(i4, 1)) {
            return BlendMode.SRC;
        }
        if (o(i4, 2)) {
            return BlendMode.DST;
        }
        if (o(i4, 3)) {
            return BlendMode.SRC_OVER;
        }
        if (o(i4, 4)) {
            return BlendMode.DST_OVER;
        }
        if (o(i4, 5)) {
            return BlendMode.SRC_IN;
        }
        if (o(i4, 6)) {
            return BlendMode.DST_IN;
        }
        if (o(i4, 7)) {
            return BlendMode.SRC_OUT;
        }
        if (o(i4, 8)) {
            return BlendMode.DST_OUT;
        }
        if (o(i4, 9)) {
            return BlendMode.SRC_ATOP;
        }
        if (o(i4, 10)) {
            return BlendMode.DST_ATOP;
        }
        if (o(i4, 11)) {
            return BlendMode.XOR;
        }
        if (o(i4, 12)) {
            return BlendMode.PLUS;
        }
        if (o(i4, 13)) {
            return BlendMode.MODULATE;
        }
        if (o(i4, 14)) {
            return BlendMode.SCREEN;
        }
        if (o(i4, 15)) {
            return BlendMode.OVERLAY;
        }
        if (o(i4, 16)) {
            return BlendMode.DARKEN;
        }
        if (o(i4, 17)) {
            return BlendMode.LIGHTEN;
        }
        if (o(i4, 18)) {
            return BlendMode.COLOR_DODGE;
        }
        if (o(i4, 19)) {
            return BlendMode.COLOR_BURN;
        }
        if (o(i4, 20)) {
            return BlendMode.HARD_LIGHT;
        }
        if (o(i4, 21)) {
            return BlendMode.SOFT_LIGHT;
        }
        if (o(i4, 22)) {
            return BlendMode.DIFFERENCE;
        }
        if (o(i4, 23)) {
            return BlendMode.EXCLUSION;
        }
        if (o(i4, 24)) {
            return BlendMode.MULTIPLY;
        }
        if (o(i4, 25)) {
            return BlendMode.HUE;
        }
        if (o(i4, 26)) {
            return BlendMode.SATURATION;
        }
        if (o(i4, 27)) {
            return BlendMode.COLOR;
        }
        return o(i4, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final Rect B(i iVar) {
        return new Rect(iVar.f2766a, iVar.f2767b, iVar.f2768c, iVar.f2769d);
    }

    public static final Rect C(d dVar) {
        return new Rect((int) dVar.f7062a, (int) dVar.f7063b, (int) dVar.f7064c, (int) dVar.f7065d);
    }

    public static final RectF D(d dVar) {
        return new RectF(dVar.f7062a, dVar.f7063b, dVar.f7064c, dVar.f7065d);
    }

    public static final Shader.TileMode E(int i4) {
        if (t(i4, 0)) {
            return Shader.TileMode.CLAMP;
        }
        if (t(i4, 1)) {
            return Shader.TileMode.REPEAT;
        }
        if (t(i4, 2)) {
            return Shader.TileMode.MIRROR;
        }
        if (t(i4, 3) && Build.VERSION.SDK_INT >= 31) {
            return T.f7256a.b();
        }
        return Shader.TileMode.CLAMP;
    }

    public static final int F(long j4) {
        float[] fArr = p012d0.d.f7418a;
        return (int) (C0518u.b(j4, p012d0.d.f7420c) >>> 32);
    }

    public static final Bitmap.Config G(int i4) {
        if (B.a(i4, 0)) {
            return Bitmap.Config.ARGB_8888;
        }
        if (B.a(i4, 1)) {
            return Bitmap.Config.ALPHA_8;
        }
        if (B.a(i4, 2)) {
            return Bitmap.Config.RGB_565;
        }
        if (B.a(i4, 3)) {
            return Bitmap.Config.RGBA_F16;
        }
        return B.a(i4, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final d H(RectF rectF) {
        return new d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final PorterDuff.Mode I(int i4) {
        if (o(i4, 0)) {
            return PorterDuff.Mode.CLEAR;
        }
        if (o(i4, 1)) {
            return PorterDuff.Mode.SRC;
        }
        if (o(i4, 2)) {
            return PorterDuff.Mode.DST;
        }
        if (o(i4, 3)) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (o(i4, 4)) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (o(i4, 5)) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (o(i4, 6)) {
            return PorterDuff.Mode.DST_IN;
        }
        if (o(i4, 7)) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (o(i4, 8)) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (o(i4, 9)) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (o(i4, 10)) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (o(i4, 11)) {
            return PorterDuff.Mode.XOR;
        }
        if (o(i4, 12)) {
            return PorterDuff.Mode.ADD;
        }
        if (o(i4, 14)) {
            return PorterDuff.Mode.SCREEN;
        }
        if (o(i4, 15)) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (o(i4, 16)) {
            return PorterDuff.Mode.DARKEN;
        }
        if (o(i4, 17)) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return o(i4, 13) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static String J(int i4) {
        if (t(i4, 0)) {
            return "Clamp";
        }
        if (t(i4, 1)) {
            return "Repeated";
        }
        if (t(i4, 2)) {
            return "Mirror";
        }
        return t(i4, 3) ? "Decal" : "Unknown";
    }

    public static final void K(List list, ArrayList arrayList) {
        if (arrayList == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != arrayList.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
      0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static final int L(float f4, float[] fArr, int i4) {
        float f5 = 0.0f;
        if (f4 >= 0.0f) {
            f5 = 1.0f;
            if (f4 > 1.0f) {
                if (f4 <= 1.0000008f) {
                    f4 = f5;
                } else {
                    f4 = Float.NaN;
                }
            }
        } else if (f4 >= -8.34465E-7f) {
            f4 = f5;
        } else {
            f4 = Float.NaN;
        }
        fArr[i4] = f4;
        return !Float.isNaN(f4) ? 1 : 0;
    }

    public static final C0501c a(C0505g c0505g) {
        Canvas canvas = AbstractC0502d.f7265a;
        C0501c c0501c = new C0501c();
        c0501c.f7262a = new Canvas(m(c0505g));
        return c0501c;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a A[PHI: r2
      0x016a: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:123:0x017f, B:115:0x0168, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final long b(float f4, float f5, float f6, float f7, c cVar) {
        int i4;
        int i5;
        int i6;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        float f8;
        int i22 = 31;
        if (cVar.c()) {
            float f9 = f7 < 0.0f ? 0.0f : f7;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = ((int) ((f9 * 255.0f) + 0.5f)) << 24;
            float f10 = f4 < 0.0f ? 0.0f : f4;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            int i24 = i23 | (((int) ((f10 * 255.0f) + 0.5f)) << 16);
            float f11 = f5 < 0.0f ? 0.0f : f5;
            if (f11 > 1.0f) {
                f11 = 1.0f;
            }
            int i25 = i24 | (((int) ((f11 * 255.0f) + 0.5f)) << 8);
            f8 = f6 >= 0.0f ? f6 : 0.0f;
            long j4 = ((long) (i25 | ((int) (((f8 <= 1.0f ? f8 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i26 = C0518u.f7300i;
            return j4;
        }
        int i27 = b.f7414e;
        if (((int) (cVar.f7416b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i28 = cVar.f7417c;
        if (i28 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = cVar.b(0);
        float fA3 = cVar.a(0);
        if (f4 >= fB3) {
            fB3 = f4;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i29 = iFloatToRawIntBits3 >>> 31;
        int i30 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i31 = iFloatToRawIntBits3 & 8388607;
        if (i30 == 255) {
            i5 = i31 != 0 ? 512 : 0;
            i4 = 31;
        } else {
            i4 = i30 - 112;
            if (i4 >= 31) {
                i4 = 49;
                i5 = 0;
            } else {
                if (i4 > 0) {
                    int i32 = i31 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i6 = (((i4 << 10) | i32) + 1) | (i29 << 15);
                    } else {
                        i5 = i32;
                    }
                    short s3 = (short) i6;
                    fB = cVar.b(1);
                    fA = cVar.a(1);
                    if (f5 >= fB) {
                        fB = f5;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i7 = iFloatToRawIntBits >>> 31;
                    i8 = (iFloatToRawIntBits >>> 23) & 255;
                    i9 = iFloatToRawIntBits & 8388607;
                    if (i8 == 255) {
                        if (i9 != 0) {
                            i12 = 512;
                        } else {
                            i12 = 0;
                        }
                        i10 = 31;
                    } else {
                        i10 = i8 - 112;
                        if (i10 >= 31) {
                            i10 = 49;
                            i12 = 0;
                        } else {
                            if (i10 <= 0) {
                                i11 = i9 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                                } else {
                                    i12 = i11;
                                }
                                short s4 = (short) i13;
                                fB2 = cVar.b(2);
                                fA2 = cVar.a(2);
                                if (f6 >= fB2) {
                                    fB2 = f6;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i15 = iFloatToRawIntBits2 >>> 31;
                                i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i17 = 8388607 & iFloatToRawIntBits2;
                                if (i16 == 255) {
                                    if (i17 != 0) {
                                        i19 = 512;
                                    } else {
                                        i19 = 0;
                                    }
                                    i20 = (i15 << 15) | (i22 << 10) | i19;
                                } else {
                                    i18 = i16 - 112;
                                    if (i18 >= 31) {
                                        i22 = 49;
                                    } else {
                                        if (i18 <= 0) {
                                            i19 = i17 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i20 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                                            } else {
                                                i22 = i18;
                                            }
                                        } else if (i18 >= -10) {
                                            i21 = (i17 | 8388608) >> (1 - i18);
                                            if ((i21 & 4096) != 0) {
                                                i21 += 8192;
                                            }
                                            i19 = i21 >> 13;
                                            i22 = 0;
                                        } else {
                                            i22 = 0;
                                        }
                                        i20 = (i15 << 15) | (i22 << 10) | i19;
                                    }
                                    i19 = 0;
                                    i20 = (i15 << 15) | (i22 << 10) | i19;
                                }
                                short s5 = (short) i20;
                                f8 = f7 >= 0.0f ? f7 : 0.0f;
                                long j5 = ((((long) ((int) (((f8 <= 1.0f ? f8 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s3) & 65535) << 48) | ((((long) s4) & 65535) << 32) | ((((long) s5) & 65535) << 16) | (((long) i28) & 63);
                                int i33 = C0518u.f7300i;
                                return j5;
                            }
                            if (i10 >= -10) {
                                i14 = (i9 | 8388608) >> (1 - i10);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i12 = i14 >> 13;
                            } else {
                                i12 = 0;
                            }
                            i10 = 0;
                        }
                    }
                    i13 = i12 | (i7 << 15) | (i10 << 10);
                    short s6 = (short) i13;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f6 >= fB2) {
                        fB2 = f6;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = 8388607 & iFloatToRawIntBits2;
                    if (i16 == 255) {
                        if (i17 != 0) {
                            i19 = 512;
                        } else {
                            i19 = 0;
                        }
                        i20 = (i15 << 15) | (i22 << 10) | i19;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i22 = 49;
                        } else {
                            if (i18 <= 0) {
                                i19 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i20 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                                } else {
                                    i22 = i18;
                                }
                            } else if (i18 >= -10) {
                                i21 = (i17 | 8388608) >> (1 - i18);
                                if ((i21 & 4096) != 0) {
                                    i21 += 8192;
                                }
                                i19 = i21 >> 13;
                                i22 = 0;
                            } else {
                                i22 = 0;
                            }
                            i20 = (i15 << 15) | (i22 << 10) | i19;
                        }
                        i19 = 0;
                        i20 = (i15 << 15) | (i22 << 10) | i19;
                    }
                    short s7 = (short) i20;
                    if (f7 >= 0.0f) {
                    }
                    long j6 = ((((long) ((int) (((f8 <= 1.0f ? f8 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s3) & 65535) << 48) | ((((long) s6) & 65535) << 32) | ((((long) s7) & 65535) << 16) | (((long) i28) & 63);
                    int i34 = C0518u.f7300i;
                    return j6;
                }
                if (i4 >= -10) {
                    int i35 = (i31 | 8388608) >> (1 - i4);
                    if ((i35 & 4096) != 0) {
                        i35 += 8192;
                    }
                    i5 = i35 >> 13;
                } else {
                    i5 = 0;
                }
                i4 = 0;
            }
        }
        i6 = i5 | (i29 << 15) | (i4 << 10);
        short s8 = (short) i6;
        fB = cVar.b(1);
        fA = cVar.a(1);
        if (f5 >= fB) {
            fB = f5;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i7 = iFloatToRawIntBits >>> 31;
        i8 = (iFloatToRawIntBits >>> 23) & 255;
        i9 = iFloatToRawIntBits & 8388607;
        if (i8 == 255) {
            if (i9 != 0) {
                i12 = 512;
            } else {
                i12 = 0;
            }
            i10 = 31;
        } else {
            i10 = i8 - 112;
            if (i10 >= 31) {
                i10 = 49;
                i12 = 0;
            } else {
                if (i10 <= 0) {
                    i11 = i9 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                    } else {
                        i12 = i11;
                    }
                    short s9 = (short) i13;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f6 >= fB2) {
                        fB2 = f6;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = 8388607 & iFloatToRawIntBits2;
                    if (i16 == 255) {
                        if (i17 != 0) {
                            i19 = 512;
                        } else {
                            i19 = 0;
                        }
                        i20 = (i15 << 15) | (i22 << 10) | i19;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i22 = 49;
                        } else {
                            if (i18 <= 0) {
                                i19 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i20 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                                } else {
                                    i22 = i18;
                                }
                            } else if (i18 >= -10) {
                                i21 = (i17 | 8388608) >> (1 - i18);
                                if ((i21 & 4096) != 0) {
                                    i21 += 8192;
                                }
                                i19 = i21 >> 13;
                                i22 = 0;
                            } else {
                                i22 = 0;
                            }
                            i20 = (i15 << 15) | (i22 << 10) | i19;
                        }
                        i19 = 0;
                        i20 = (i15 << 15) | (i22 << 10) | i19;
                    }
                    short s10 = (short) i20;
                    if (f7 >= 0.0f) {
                    }
                    long j7 = ((((long) ((int) (((f8 <= 1.0f ? f8 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s8) & 65535) << 48) | ((((long) s9) & 65535) << 32) | ((((long) s10) & 65535) << 16) | (((long) i28) & 63);
                    int i36 = C0518u.f7300i;
                    return j7;
                }
                if (i10 >= -10) {
                    i14 = (i9 | 8388608) >> (1 - i10);
                    if ((i14 & 4096) != 0) {
                        i14 += 8192;
                    }
                    i12 = i14 >> 13;
                } else {
                    i12 = 0;
                }
                i10 = 0;
            }
        }
        i13 = i12 | (i7 << 15) | (i10 << 10);
        short s11 = (short) i13;
        fB2 = cVar.b(2);
        fA2 = cVar.a(2);
        if (f6 >= fB2) {
            fB2 = f6;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i15 = iFloatToRawIntBits2 >>> 31;
        i16 = (iFloatToRawIntBits2 >>> 23) & 255;
        i17 = 8388607 & iFloatToRawIntBits2;
        if (i16 == 255) {
            if (i17 != 0) {
                i19 = 512;
            } else {
                i19 = 0;
            }
            i20 = (i15 << 15) | (i22 << 10) | i19;
        } else {
            i18 = i16 - 112;
            if (i18 >= 31) {
                i22 = 49;
            } else {
                if (i18 <= 0) {
                    i19 = i17 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i20 = (((i18 << 10) | i19) + 1) | (i15 << 15);
                    } else {
                        i22 = i18;
                    }
                } else if (i18 >= -10) {
                    i21 = (i17 | 8388608) >> (1 - i18);
                    if ((i21 & 4096) != 0) {
                        i21 += 8192;
                    }
                    i19 = i21 >> 13;
                    i22 = 0;
                } else {
                    i22 = 0;
                }
                i20 = (i15 << 15) | (i22 << 10) | i19;
            }
            i19 = 0;
            i20 = (i15 << 15) | (i22 << 10) | i19;
        }
        short s12 = (short) i20;
        if (f7 >= 0.0f) {
        }
        long j8 = ((((long) ((int) (((f8 <= 1.0f ? f8 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s8) & 65535) << 48) | ((((long) s11) & 65535) << 32) | ((((long) s12) & 65535) << 16) | (((long) i28) & 63);
        int i37 = C0518u.f7300i;
        return j8;
    }

    public static final long c(int i4) {
        long j4 = ((long) i4) << 32;
        int i5 = C0518u.f7300i;
        return j4;
    }

    public static final long d(long j4) {
        long j5 = j4 << 32;
        int i4 = C0518u.f7300i;
        return j5;
    }

    public static long e(int i4, int i5, int i6) {
        return c(((i4 & 255) << 16) | (-16777216) | ((i5 & 255) << 8) | (i6 & 255));
    }

    public static C0505g f(int i4, int i5, int i6) {
        q qVar = p012d0.d.f7420c;
        G(i6);
        return new C0505g(AbstractC0509k.b(i4, i5, i6, true, qVar));
    }

    public static final I g() {
        return new I(new Paint(7));
    }

    public static final C0507i h() {
        return new C0507i(new Path());
    }

    public static final long i(float f4, float f5) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
        int i4 = U.f7258c;
        return jFloatToRawIntBits;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x0112  */
    public static final long j(float f4, float f5, float f6, float f7, c cVar) {
        int i4;
        int i5;
        int i6;
        int iFloatToRawIntBits;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iFloatToRawIntBits2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21 = 31;
        if (cVar.c()) {
            long j4 = ((long) ((((((int) ((f7 * 255.0f) + 0.5f)) << 24) | (((int) ((f4 * 255.0f) + 0.5f)) << 16)) | (((int) ((f5 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f6) + 0.5f)))) << 32;
            int i22 = C0518u.f7300i;
            return j4;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f4);
        int i23 = iFloatToRawIntBits3 >>> 31;
        int i24 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i25 = iFloatToRawIntBits3 & 8388607;
        int i26 = 0;
        if (i24 == 255) {
            i5 = i25 != 0 ? 512 : 0;
            i4 = 31;
        } else {
            i4 = i24 - 112;
            if (i4 >= 31) {
                i5 = 0;
                i4 = 49;
            } else {
                if (i4 > 0) {
                    int i27 = i25 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i6 = (((i4 << 10) | i27) + 1) | (i23 << 15);
                    } else {
                        i5 = i27;
                    }
                    short s3 = (short) i6;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f5);
                    i7 = iFloatToRawIntBits >>> 31;
                    i8 = (iFloatToRawIntBits >>> 23) & 255;
                    i9 = iFloatToRawIntBits & 8388607;
                    if (i8 == 255) {
                        if (i9 != 0) {
                            i12 = 512;
                        } else {
                            i12 = 0;
                        }
                        i10 = 31;
                    } else {
                        i10 = i8 - 112;
                        if (i10 >= 31) {
                            i12 = 0;
                            i10 = 49;
                        } else {
                            if (i10 <= 0) {
                                i11 = i9 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                                } else {
                                    i12 = i11;
                                }
                                short s4 = (short) i13;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f6);
                                i15 = iFloatToRawIntBits2 >>> 31;
                                i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i17 = 8388607 & iFloatToRawIntBits2;
                                if (i16 == 255) {
                                    i26 = i17 == 0 ? 0 : 512;
                                } else {
                                    i18 = i16 - 112;
                                    if (i18 >= 31) {
                                        i21 = 49;
                                    } else {
                                        if (i18 <= 0) {
                                            i26 = i17 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i19 = (((i18 << 10) | i26) + 1) | (i15 << 15);
                                            } else {
                                                i21 = i18;
                                            }
                                            long jMax = ((((long) s4) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                                            int i28 = C0518u.f7300i;
                                            return jMax;
                                        }
                                        if (i18 >= -10) {
                                            i20 = (i17 | 8388608) >> (1 - i18);
                                            if ((i20 & 4096) != 0) {
                                                i20 += 8192;
                                            }
                                            i26 = i20 >> 13;
                                            i21 = 0;
                                        } else {
                                            i21 = 0;
                                        }
                                    }
                                }
                                i19 = (i21 << 10) | (i15 << 15) | i26;
                                long jMax2 = ((((long) s4) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                                int i29 = C0518u.f7300i;
                                return jMax2;
                            }
                            if (i10 >= -10) {
                                i14 = (i9 | 8388608) >> (1 - i10);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i12 = i14 >> 13;
                                i10 = 0;
                            } else {
                                i12 = 0;
                                i10 = 0;
                            }
                        }
                    }
                    i13 = i12 | (i7 << 15) | (i10 << 10);
                    short s5 = (short) i13;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f6);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = 8388607 & iFloatToRawIntBits2;
                    if (i16 == 255) {
                        i26 = i17 == 0 ? 0 : 512;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i21 = 49;
                        } else {
                            if (i18 <= 0) {
                                i26 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i18 << 10) | i26) + 1) | (i15 << 15);
                                } else {
                                    i21 = i18;
                                }
                                long jMax3 = ((((long) s5) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                                int i210 = C0518u.f7300i;
                                return jMax3;
                            }
                            if (i18 >= -10) {
                                i20 = (i17 | 8388608) >> (1 - i18);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i26 = i20 >> 13;
                                i21 = 0;
                            } else {
                                i21 = 0;
                            }
                        }
                    }
                    i19 = (i21 << 10) | (i15 << 15) | i26;
                    long jMax4 = ((((long) s5) & 65535) << 32) | ((((long) s3) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                    int i211 = C0518u.f7300i;
                    return jMax4;
                }
                if (i4 >= -10) {
                    int i30 = (i25 | 8388608) >> (1 - i4);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i5 = i30 >> 13;
                    i4 = 0;
                } else {
                    i5 = 0;
                    i4 = 0;
                }
            }
        }
        i6 = i5 | (i23 << 15) | (i4 << 10);
        short s6 = (short) i6;
        iFloatToRawIntBits = Float.floatToRawIntBits(f5);
        i7 = iFloatToRawIntBits >>> 31;
        i8 = (iFloatToRawIntBits >>> 23) & 255;
        i9 = iFloatToRawIntBits & 8388607;
        if (i8 == 255) {
            if (i9 != 0) {
                i12 = 512;
            } else {
                i12 = 0;
            }
            i10 = 31;
        } else {
            i10 = i8 - 112;
            if (i10 >= 31) {
                i12 = 0;
                i10 = 49;
            } else {
                if (i10 <= 0) {
                    i11 = i9 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i13 = (((i10 << 10) | i11) + 1) | (i7 << 15);
                    } else {
                        i12 = i11;
                    }
                    short s7 = (short) i13;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f6);
                    i15 = iFloatToRawIntBits2 >>> 31;
                    i16 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i17 = 8388607 & iFloatToRawIntBits2;
                    if (i16 == 255) {
                        i26 = i17 == 0 ? 0 : 512;
                    } else {
                        i18 = i16 - 112;
                        if (i18 >= 31) {
                            i21 = 49;
                        } else {
                            if (i18 <= 0) {
                                i26 = i17 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i19 = (((i18 << 10) | i26) + 1) | (i15 << 15);
                                } else {
                                    i21 = i18;
                                }
                                long jMax5 = ((((long) s7) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                                int i212 = C0518u.f7300i;
                                return jMax5;
                            }
                            if (i18 >= -10) {
                                i20 = (i17 | 8388608) >> (1 - i18);
                                if ((i20 & 4096) != 0) {
                                    i20 += 8192;
                                }
                                i26 = i20 >> 13;
                                i21 = 0;
                            } else {
                                i21 = 0;
                            }
                        }
                    }
                    i19 = (i21 << 10) | (i15 << 15) | i26;
                    long jMax6 = ((((long) s7) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                    int i213 = C0518u.f7300i;
                    return jMax6;
                }
                if (i10 >= -10) {
                    i14 = (i9 | 8388608) >> (1 - i10);
                    if ((i14 & 4096) != 0) {
                        i14 += 8192;
                    }
                    i12 = i14 >> 13;
                    i10 = 0;
                } else {
                    i12 = 0;
                    i10 = 0;
                }
            }
        }
        i13 = i12 | (i7 << 15) | (i10 << 10);
        short s8 = (short) i13;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f6);
        i15 = iFloatToRawIntBits2 >>> 31;
        i16 = (iFloatToRawIntBits2 >>> 23) & 255;
        i17 = 8388607 & iFloatToRawIntBits2;
        if (i16 == 255) {
            i26 = i17 == 0 ? 0 : 512;
        } else {
            i18 = i16 - 112;
            if (i18 >= 31) {
                i21 = 49;
            } else {
                if (i18 <= 0) {
                    i26 = i17 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i19 = (((i18 << 10) | i26) + 1) | (i15 << 15);
                    } else {
                        i21 = i18;
                    }
                    long jMax7 = ((((long) s8) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
                    int i214 = C0518u.f7300i;
                    return jMax7;
                }
                if (i18 >= -10) {
                    i20 = (i17 | 8388608) >> (1 - i18);
                    if ((i20 & 4096) != 0) {
                        i20 += 8192;
                    }
                    i26 = i20 >> 13;
                    i21 = 0;
                } else {
                    i21 = 0;
                }
            }
        }
        i19 = (i21 << 10) | (i15 << 15) | i26;
        long jMax8 = ((((long) s8) & 65535) << 32) | ((((long) s6) & 65535) << 48) | ((((long) ((short) i19)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f7, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVar.f7417c) & 63);
        int i215 = C0518u.f7300i;
        return jMax8;
    }

    public static final float k(int i4, float[] fArr, float[] fArr2, int i5) {
        int i6 = i4 * 4;
        return (fArr[i6 + 3] * fArr2[12 + i5]) + (fArr[i6 + 2] * fArr2[8 + i5]) + (fArr[i6 + 1] * fArr2[4 + i5]) + (fArr[i6] * fArr2[i5]);
    }

    public static final Bitmap m(C0505g c0505g) {
        if (c0505g instanceof C0505g) {
            return c0505g.f7270a;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static void n(Canvas canvas, boolean z3) {
        Method method;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            C0517t.f7292a.a(canvas, z3);
            return;
        }
        if (!f7289d) {
            try {
                if (i4 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f7287b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f7288c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f7287b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f7288c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f7287b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f7288c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f7289d = true;
        }
        if (z3) {
            try {
                Method method4 = f7287b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z3 || (method = f7288c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final boolean o(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean p(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean q(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean r(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean s(int i4, int i5) {
        return i4 == i5;
    }

    public static final boolean t(int i4, int i5) {
        return i4 == i5;
    }

    public static long u() {
        return C0518u.f7293b;
    }

    public static long v() {
        return C0518u.f7298g;
    }

    public static long w() {
        return C0518u.f7295d;
    }

    public static final float x(long j4) {
        c cVarG = C0518u.g(j4);
        if (!b.a(cVarG.f7416b, b.f7410a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) b.b(cVarG.f7416b)));
        }
        double dI = C0518u.i(j4);
        m mVar = ((q) cVarG).f7478p;
        double dB = mVar.b(dI);
        float fB = (float) ((mVar.b(C0518u.f(j4)) * 0.0722d) + (mVar.b(C0518u.h(j4)) * 0.7152d) + (dB * 0.2126d));
        if (fB < 0.0f) {
            fB = 0.0f;
        }
        if (fB > 1.0f) {
            return 1.0f;
        }
        return fB;
    }

    public static final void y(Matrix matrix, float[] fArr) {
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        float f11 = fArr[7];
        float f12 = fArr[8];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[15];
        fArr[0] = f4;
        fArr[1] = f8;
        fArr[2] = f13;
        fArr[3] = f5;
        fArr[4] = f9;
        fArr[5] = f14;
        fArr[6] = f7;
        fArr[7] = f11;
        fArr[8] = f15;
        matrix.setValues(fArr);
        fArr[0] = f4;
        fArr[1] = f5;
        fArr[2] = f6;
        fArr[3] = f7;
        fArr[4] = f8;
        fArr[5] = f9;
        fArr[6] = f10;
        fArr[7] = f11;
        fArr[8] = f12;
    }

    public static final void z(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        float f11 = fArr[7];
        float f12 = fArr[8];
        fArr[0] = f4;
        fArr[1] = f7;
        fArr[2] = 0.0f;
        fArr[3] = f10;
        fArr[4] = f5;
        fArr[5] = f8;
        fArr[6] = 0.0f;
        fArr[7] = f11;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f6;
        fArr[13] = f9;
        fArr[14] = 0.0f;
        fArr[15] = f12;
    }

    public abstract void l(float f4, long j4, I i4);
}
