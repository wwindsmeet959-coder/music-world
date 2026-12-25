package androidx.datastore.preferences.protobuf;

import C.C0031o;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class O implements Y {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f6012o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Unsafe f6013p = r0.m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f6014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f6015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0381a f6018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f6021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6022i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6023j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Q f6024k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final E f6025l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f6026m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final K f6027n;

    public O(int[] iArr, Object[] objArr, int i4, int i5, AbstractC0381a abstractC0381a, boolean z3, int[] iArr2, int i6, int i7, Q q4, E e4, j0 j0Var, C0395n c0395n, K k4) {
        this.f6014a = iArr;
        this.f6015b = objArr;
        this.f6016c = i4;
        this.f6017d = i5;
        this.f6019f = abstractC0381a instanceof AbstractC0401u;
        this.f6020g = z3;
        this.f6021h = iArr2;
        this.f6022i = i6;
        this.f6023j = i7;
        this.f6024k = q4;
        this.f6025l = e4;
        this.f6026m = j0Var;
        this.f6018e = abstractC0381a;
        this.f6027n = k4;
    }

    public static O A(X x3, Q q4, E e4, j0 j0Var, C0395n c0395n, K k4) {
        int i4;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int i21;
        int i22;
        int iObjectFieldOffset2;
        int i23;
        Field fieldJ;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Field fieldJ2;
        Field fieldJ3;
        int i27;
        char cCharAt10;
        int i28;
        char cCharAt11;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        int i31 = 0;
        boolean z3 = x3.d() == 2;
        String strC = x3.c();
        int length = strC.length();
        if (strC.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i4 = i32 + 1;
                if (strC.charAt(i32) < 55296) {
                    break;
                }
                i32 = i4;
            }
        } else {
            i4 = 1;
        }
        int i33 = i4 + 1;
        int iCharAt4 = strC.charAt(i4);
        if (iCharAt4 >= 55296) {
            int i34 = iCharAt4 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                cCharAt13 = strC.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            iCharAt4 = i34 | (cCharAt13 << i35);
            i33 = i30;
        }
        if (iCharAt4 == 0) {
            i7 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            iCharAt3 = 0;
            iArr = f6012o;
            i6 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt5 = strC.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt8 = strC.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt5 = i37 | (cCharAt8 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strC.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = strC.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt6 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strC.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = strC.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt7 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            iCharAt = strC.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = strC.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            int iCharAt8 = strC.charAt(i45);
            if (iCharAt8 >= 55296) {
                int i49 = iCharAt8 & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = strC.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt8 = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            iCharAt2 = strC.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = strC.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt2 = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strC.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = strC.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt9 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            iCharAt3 = strC.charAt(i54);
            if (iCharAt3 >= 55296) {
                int i58 = iCharAt3 & 8191;
                int i59 = i57;
                int i60 = 13;
                while (true) {
                    i8 = i59 + 1;
                    cCharAt = strC.charAt(i59);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i59 = i8;
                }
                iCharAt3 = i58 | (cCharAt << i60);
                i57 = i8;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt9];
            i5 = (iCharAt5 * 2) + iCharAt6;
            i6 = iCharAt7;
            i7 = iCharAt8;
            iArr = iArr2;
            i31 = iCharAt5;
            i33 = i57;
        }
        Unsafe unsafe = f6013p;
        Object[] objArrB = x3.b();
        Class<?> cls = x3.a().getClass();
        int[] iArr3 = new int[i7 * 3];
        Object[] objArr = new Object[i7 * 2];
        int i61 = iCharAt2 + iCharAt3;
        int i62 = i61;
        int i63 = iCharAt3;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int iCharAt10 = strC.charAt(i33);
            if (iCharAt10 >= 55296) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    cCharAt12 = strC.charAt(i68);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i29;
                    length = i16;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i17 = i29;
            } else {
                i16 = length;
                i17 = i66;
            }
            int i70 = i17 + 1;
            int iCharAt11 = strC.charAt(i17);
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i28 = i72 + 1;
                    cCharAt11 = strC.charAt(i72);
                    i18 = i61;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i72 = i28;
                    i61 = i18;
                }
                iCharAt11 = i71 | (cCharAt11 << i73);
                i19 = i28;
            } else {
                i18 = i61;
                i19 = i70;
            }
            int i74 = iCharAt11 & 255;
            int i75 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            if (i74 >= 51) {
                int i76 = i19 + 1;
                int iCharAt12 = strC.charAt(i19);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i27 = i78 + 1;
                        cCharAt10 = strC.charAt(i78);
                        i20 = iCharAt;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i78 = i27;
                        iCharAt = i20;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i79);
                    i25 = i27;
                } else {
                    i20 = iCharAt;
                    i25 = i76;
                }
                int i80 = i74 - 51;
                int i81 = i25;
                if (i80 == 9 || i80 == 17) {
                    i26 = 2;
                    objArr[((i65 / 3) * 2) + 1] = objArrB[i5];
                    i5++;
                } else {
                    if (i80 == 12 && !z3) {
                        objArr[((i65 / 3) * 2) + 1] = objArrB[i5];
                        i5++;
                    }
                    i26 = 2;
                }
                int i82 = iCharAt12 * i26;
                Object obj = objArrB[i82];
                if (obj instanceof Field) {
                    fieldJ2 = (Field) obj;
                } else {
                    fieldJ2 = J(cls, (String) obj);
                    objArrB[i82] = fieldJ2;
                }
                int i83 = i5;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldJ2);
                int i84 = i82 + 1;
                Object obj2 = objArrB[i84];
                if (obj2 instanceof Field) {
                    fieldJ3 = (Field) obj2;
                } else {
                    fieldJ3 = J(cls, (String) obj2);
                    objArrB[i84] = fieldJ3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldJ3);
                i22 = 0;
                i23 = i83;
                i21 = i81;
            } else {
                i20 = iCharAt;
                int i85 = i5 + 1;
                Field fieldJ4 = J(cls, (String) objArrB[i5]);
                if (i74 == 9 || i74 == 17) {
                    objArr[((i65 / 3) * 2) + 1] = fieldJ4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i24 = i5 + 2;
                        objArr[((i65 / 3) * 2) + 1] = objArrB[i85];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        if (!z3) {
                            i24 = i5 + 2;
                            objArr[((i65 / 3) * 2) + 1] = objArrB[i85];
                        }
                    } else if (i74 == 50) {
                        int i86 = i63 + 1;
                        iArr[i63] = i65;
                        int i87 = (i65 / 3) * 2;
                        int i88 = i5 + 2;
                        objArr[i87] = objArrB[i85];
                        if ((iCharAt11 & 2048) != 0) {
                            i85 = i5 + 3;
                            objArr[i87 + 1] = objArrB[i88];
                            i63 = i86;
                        } else {
                            i63 = i86;
                            i85 = i88;
                        }
                    }
                    i85 = i24;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldJ4);
                if ((iCharAt11 & 4096) != 4096 || i74 > 17) {
                    iObjectFieldOffset = 1048575;
                    i21 = i19;
                    i22 = 0;
                } else {
                    int i89 = i19 + 1;
                    int iCharAt13 = strC.charAt(i19);
                    if (iCharAt13 >= 55296) {
                        int i90 = iCharAt13 & 8191;
                        int i91 = 13;
                        while (true) {
                            i21 = i89 + 1;
                            cCharAt9 = strC.charAt(i89);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i90 |= (cCharAt9 & 8191) << i91;
                            i91 += 13;
                            i89 = i21;
                        }
                        iCharAt13 = i90 | (cCharAt9 << i91);
                    } else {
                        i21 = i89;
                    }
                    int i92 = (iCharAt13 / 32) + (i31 * 2);
                    Object obj3 = objArrB[i92];
                    if (obj3 instanceof Field) {
                        fieldJ = (Field) obj3;
                    } else {
                        fieldJ = J(cls, (String) obj3);
                        objArrB[i92] = fieldJ;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldJ);
                    i22 = iCharAt13 % 32;
                }
                if (i74 >= 18 && i74 <= 49) {
                    iArr[i62] = iObjectFieldOffset3;
                    i62++;
                }
                int i93 = i85;
                iObjectFieldOffset2 = iObjectFieldOffset3;
                i23 = i93;
            }
            int i94 = i65 + 1;
            iArr3[i65] = iCharAt10;
            int i95 = i65 + 2;
            String str = strC;
            iArr3[i94] = ((iCharAt11 & 512) != 0 ? androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i74 << 20) | iObjectFieldOffset2;
            i65 += 3;
            iArr3[i95] = (i22 << 20) | iObjectFieldOffset;
            i5 = i23;
            iCharAt3 = i75;
            strC = str;
            i6 = i6;
            length = i16;
            i61 = i18;
            i33 = i21;
            iCharAt = i20;
        }
        return new O(iArr3, objArr, i6, iCharAt, x3.a(), z3, iArr, iCharAt3, i61, q4, e4, j0Var, c0395n, k4);
    }

    public static long B(int i4) {
        return i4 & 1048575;
    }

    public static int C(long j4, Object obj) {
        return ((Integer) r0.f6130c.i(j4, obj)).intValue();
    }

    public static long D(long j4, Object obj) {
        return ((Long) r0.f6130c.i(j4, obj)).longValue();
    }

    public static Field J(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int O(int i4) {
        return (i4 & 267386880) >>> 20;
    }

    public static void S(int i4, Object obj, G g4) throws IOException {
        if (!(obj instanceof String)) {
            g4.b(i4, (C0388g) obj);
        } else {
            ((C0392k) g4.f6002a).V(i4, (String) obj);
        }
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0401u) {
            return ((AbstractC0401u) obj).i();
        }
        return true;
    }

    public static List t(AbstractC0401u abstractC0401u, long j4) {
        return (List) r0.f6130c.i(j4, abstractC0401u);
    }

    public static O z(X x3, Q q4, E e4, j0 j0Var, C0395n c0395n, K k4) {
        if (x3 instanceof X) {
            return A(x3, q4, e4, j0Var, c0395n, k4);
        }
        x3.getClass();
        throw new ClassCastException();
    }

    public final int E(int i4) {
        if (i4 < this.f6016c || i4 > this.f6017d) {
            return -1;
        }
        int[] iArr = this.f6014a;
        int length = (iArr.length / 3) - 1;
        int i5 = 0;
        while (i5 <= length) {
            int i6 = (length + i5) >>> 1;
            int i7 = i6 * 3;
            int i8 = iArr[i7];
            if (i4 == i8) {
                return i7;
            }
            if (i4 < i8) {
                length = i6 - 1;
            } else {
                i5 = i6 + 1;
            }
        }
        return -1;
    }

    public final void F(Object obj, long j4, C0031o c0031o, Y y3, C0394m c0394m) throws C0404x {
        int iU;
        List listC = this.f6025l.c(j4, obj);
        int i4 = c0031o.f514b;
        if ((i4 & 7) != 3) {
            throw C0405y.b();
        }
        do {
            AbstractC0401u abstractC0401uI = y3.i();
            c0031o.f(abstractC0401uI, y3, c0394m);
            y3.d(abstractC0401uI);
            listC.add(abstractC0401uI);
            AbstractC0391j abstractC0391j = (AbstractC0391j) c0031o.f517e;
            if (abstractC0391j.c() || c0031o.f516d != 0) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == i4);
        c0031o.f516d = iU;
    }

    public final void G(Object obj, int i4, C0031o c0031o, Y y3, C0394m c0394m) throws C0405y {
        int iU;
        List listC = this.f6025l.c(i4 & 1048575, obj);
        int i5 = c0031o.f514b;
        if ((i5 & 7) != 2) {
            throw C0405y.b();
        }
        do {
            AbstractC0401u abstractC0401uI = y3.i();
            c0031o.g(abstractC0401uI, y3, c0394m);
            y3.d(abstractC0401uI);
            listC.add(abstractC0401uI);
            AbstractC0391j abstractC0391j = (AbstractC0391j) c0031o.f517e;
            if (abstractC0391j.c() || c0031o.f516d != 0) {
                return;
            } else {
                iU = abstractC0391j.u();
            }
        } while (iU == i5);
        c0031o.f516d = iU;
    }

    public final void H(Object obj, int i4, C0031o c0031o) throws C0404x {
        if ((536870912 & i4) != 0) {
            c0031o.A(2);
            r0.s(i4 & 1048575, obj, ((AbstractC0391j) c0031o.f517e).t());
        } else if (!this.f6019f) {
            r0.s(i4 & 1048575, obj, c0031o.i());
        } else {
            c0031o.A(2);
            r0.s(i4 & 1048575, obj, ((AbstractC0391j) c0031o.f517e).s());
        }
    }

    public final void I(Object obj, int i4, C0031o c0031o) throws C0404x {
        boolean z3 = (536870912 & i4) != 0;
        E e4 = this.f6025l;
        if (z3) {
            c0031o.w(e4.c(i4 & 1048575, obj), true);
        } else {
            c0031o.w(e4.c(i4 & 1048575, obj), false);
        }
    }

    public final void K(int i4, Object obj) {
        int i5 = this.f6014a[i4 + 2];
        long j4 = 1048575 & i5;
        if (j4 == 1048575) {
            return;
        }
        r0.q((1 << (i5 >>> 20)) | r0.f6130c.g(j4, obj), j4, obj);
    }

    public final void L(int i4, int i5, Object obj) {
        r0.q(i4, this.f6014a[i5 + 2] & 1048575, obj);
    }

    public final void M(Object obj, int i4, AbstractC0381a abstractC0381a) {
        f6013p.putObject(obj, P(i4) & 1048575, abstractC0381a);
        K(i4, obj);
    }

    public final void N(Object obj, int i4, int i5, AbstractC0381a abstractC0381a) {
        f6013p.putObject(obj, P(i5) & 1048575, abstractC0381a);
        L(i4, i5, obj);
    }

    public final int P(int i4) {
        return this.f6014a[i4 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void Q(Object obj, G g4) throws IOException {
        int i4;
        boolean z3;
        int[] iArr = this.f6014a;
        int length = iArr.length;
        Unsafe unsafe = f6013p;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int iP = P(i7);
            int i9 = iArr[i7];
            int iO = O(iP);
            if (iO <= 17) {
                int i10 = iArr[i7 + 2];
                int i11 = i10 & i5;
                if (i11 != i6) {
                    i8 = unsafe.getInt(obj, i11);
                    i6 = i11;
                }
                i4 = 1 << (i10 >>> 20);
            } else {
                i4 = 0;
            }
            int i12 = i4;
            long j4 = iP & i5;
            switch (iO) {
                case 0:
                    if ((i8 & i12) != 0) {
                        g4.c(i9, r0.f6130c.e(j4, obj));
                    }
                    break;
                case 1:
                    if ((i8 & i12) != 0) {
                        g4.g(r0.f6130c.f(j4, obj), i9);
                    }
                    break;
                case 2:
                    if ((i8 & i12) != 0) {
                        g4.j(i9, unsafe.getLong(obj, j4));
                    }
                    break;
                case 3:
                    if ((i8 & i12) != 0) {
                        g4.q(i9, unsafe.getLong(obj, j4));
                    }
                    break;
                case 4:
                    if ((i8 & i12) != 0) {
                        g4.i(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 5:
                    if ((i8 & i12) != 0) {
                        g4.f(i9, unsafe.getLong(obj, j4));
                    }
                    break;
                case 6:
                    if ((i8 & i12) != 0) {
                        g4.e(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 7:
                    if ((i8 & i12) != 0) {
                        g4.a(i9, r0.f6130c.c(j4, obj));
                    }
                    break;
                case 8:
                    if ((i8 & i12) != 0) {
                        S(i9, unsafe.getObject(obj, j4), g4);
                    }
                    break;
                case 9:
                    if ((i8 & i12) != 0) {
                        g4.k(i9, unsafe.getObject(obj, j4), n(i7));
                    }
                    break;
                case 10:
                    if ((i8 & i12) != 0) {
                        g4.b(i9, (C0388g) unsafe.getObject(obj, j4));
                    }
                    break;
                case 11:
                    if ((i8 & i12) != 0) {
                        g4.p(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 12:
                    if ((i8 & i12) != 0) {
                        g4.d(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 13:
                    if ((i8 & i12) != 0) {
                        g4.l(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 14:
                    if ((i8 & i12) != 0) {
                        g4.m(i9, unsafe.getLong(obj, j4));
                    }
                    break;
                case 15:
                    if ((i8 & i12) != 0) {
                        g4.n(i9, unsafe.getInt(obj, j4));
                    }
                    break;
                case 16:
                    if ((i8 & i12) != 0) {
                        g4.o(i9, unsafe.getLong(obj, j4));
                    }
                    break;
                case 17:
                    if ((i8 & i12) != 0) {
                        g4.h(i9, unsafe.getObject(obj, j4), n(i7));
                    }
                    break;
                case 18:
                    Z.F(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 19:
                    Z.J(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 20:
                    Z.M(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 21:
                    Z.U(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 22:
                    Z.L(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 23:
                    Z.I(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 24:
                    Z.H(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 25:
                    Z.D(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 26:
                    Z.S(iArr[i7], (List) unsafe.getObject(obj, j4), g4);
                    break;
                case 27:
                    Z.N(iArr[i7], (List) unsafe.getObject(obj, j4), g4, n(i7));
                    break;
                case 28:
                    Z.E(iArr[i7], (List) unsafe.getObject(obj, j4), g4);
                    break;
                case 29:
                    z3 = false;
                    Z.T(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 30:
                    z3 = false;
                    Z.G(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 31:
                    z3 = false;
                    Z.O(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 32:
                    z3 = false;
                    Z.P(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 33:
                    z3 = false;
                    Z.Q(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 34:
                    z3 = false;
                    Z.R(iArr[i7], (List) unsafe.getObject(obj, j4), g4, false);
                    break;
                case 35:
                    Z.F(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    Z.J(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 37:
                    Z.M(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    Z.U(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                    Z.L(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 40:
                    Z.I(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 41:
                    Z.H(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    Z.D(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 43:
                    Z.T(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 44:
                    Z.G(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                    Z.O(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 46:
                    Z.P(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 47:
                    Z.Q(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 48:
                    Z.R(iArr[i7], (List) unsafe.getObject(obj, j4), g4, true);
                    break;
                case 49:
                    Z.K(iArr[i7], (List) unsafe.getObject(obj, j4), g4, n(i7));
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    R(g4, i9, unsafe.getObject(obj, j4), i7);
                    break;
                case 51:
                    if (s(i9, i7, obj)) {
                        g4.c(i9, ((Double) r0.f6130c.i(j4, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (s(i9, i7, obj)) {
                        g4.g(((Float) r0.f6130c.i(j4, obj)).floatValue(), i9);
                    }
                    break;
                case 53:
                    if (s(i9, i7, obj)) {
                        g4.j(i9, D(j4, obj));
                    }
                    break;
                case 54:
                    if (s(i9, i7, obj)) {
                        g4.q(i9, D(j4, obj));
                    }
                    break;
                case 55:
                    if (s(i9, i7, obj)) {
                        g4.i(i9, C(j4, obj));
                    }
                    break;
                case 56:
                    if (s(i9, i7, obj)) {
                        g4.f(i9, D(j4, obj));
                    }
                    break;
                case 57:
                    if (s(i9, i7, obj)) {
                        g4.e(i9, C(j4, obj));
                    }
                    break;
                case 58:
                    if (s(i9, i7, obj)) {
                        g4.a(i9, ((Boolean) r0.f6130c.i(j4, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (s(i9, i7, obj)) {
                        S(i9, unsafe.getObject(obj, j4), g4);
                    }
                    break;
                case 60:
                    if (s(i9, i7, obj)) {
                        g4.k(i9, unsafe.getObject(obj, j4), n(i7));
                    }
                    break;
                case 61:
                    if (s(i9, i7, obj)) {
                        g4.b(i9, (C0388g) unsafe.getObject(obj, j4));
                    }
                    break;
                case 62:
                    if (s(i9, i7, obj)) {
                        g4.p(i9, C(j4, obj));
                    }
                    break;
                case 63:
                    if (s(i9, i7, obj)) {
                        g4.d(i9, C(j4, obj));
                    }
                    break;
                case 64:
                    if (s(i9, i7, obj)) {
                        g4.l(i9, C(j4, obj));
                    }
                    break;
                case 65:
                    if (s(i9, i7, obj)) {
                        g4.m(i9, D(j4, obj));
                    }
                    break;
                case 66:
                    if (s(i9, i7, obj)) {
                        g4.n(i9, C(j4, obj));
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (s(i9, i7, obj)) {
                        g4.o(i9, D(j4, obj));
                    }
                    break;
                case 68:
                    if (s(i9, i7, obj)) {
                        g4.h(i9, unsafe.getObject(obj, j4), n(i7));
                    }
                    break;
                default:
                    break;
            }
            i7 += 3;
            i5 = 1048575;
        }
        this.f6026m.getClass();
        ((AbstractC0401u) obj).unknownFields.d(g4);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x013d  */
    /* JADX WARN: Code duplicated, block: B:48:0x014b  */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:50:0x016c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0173  */
    /* JADX WARN: Code duplicated, block: B:53:0x017c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0188  */
    /* JADX WARN: Code duplicated, block: B:55:0x0194  */
    /* JADX WARN: Code duplicated, block: B:57:0x0198  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x020a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0211  */
    /* JADX WARN: Code duplicated, block: B:78:0x0145 A[SYNTHETIC] */
    public final void R(G g4, int i4, Object obj, int i5) throws IOException {
        int iH;
        int iA;
        int iF;
        int i6;
        int iD;
        x0 x0Var;
        int iA2;
        int iF2;
        int i7 = 2;
        if (obj != null) {
            Object objM = m(i5);
            this.f6027n.getClass();
            H h4 = ((I) objM).f6006a;
            C0392k c0392k = (C0392k) g4.f6002a;
            c0392k.getClass();
            for (Map.Entry entry : ((J) obj).entrySet()) {
                c0392k.X(i4, i7);
                Object key = entry.getKey();
                Object value = entry.getValue();
                int i8 = C0397p.f6117c;
                int iD2 = C0392k.D(1);
                w0 w0Var = z0.f6154g;
                v0 v0Var = h4.f6003a;
                if (v0Var == w0Var) {
                    iD2 *= i7;
                }
                int iH2 = 8;
                switch (v0Var.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        iH = 8;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key2);
                                C0397p.b(c0392k, x0Var, 2, value2);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key3 = entry.getKey();
                                Object value3 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key3);
                                C0397p.b(c0392k, x0Var, 2, value3);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key4 = entry.getKey();
                                Object value4 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key4);
                                C0397p.b(c0392k, x0Var, 2, value4);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key5 = entry.getKey();
                                Object value5 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key5);
                                C0397p.b(c0392k, x0Var, 2, value5);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key6 = entry.getKey();
                                Object value6 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key6);
                                C0397p.b(c0392k, x0Var, 2, value6);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key7 = entry.getKey();
                                Object value7 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key7);
                                C0397p.b(c0392k, x0Var, 2, value7);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key8 = entry.getKey();
                                Object value8 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key8);
                                C0397p.b(c0392k, x0Var, 2, value8);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key9 = entry.getKey();
                                Object value9 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key9);
                                C0397p.b(c0392k, x0Var, 2, value9);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key10 = entry.getKey();
                                Object value10 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key10);
                                C0397p.b(c0392k, x0Var, 2, value10);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11 = entry.getKey();
                                Object value11 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11);
                                C0397p.b(c0392k, x0Var, 2, value11);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key12 = entry.getKey();
                                Object value12 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key12);
                                C0397p.b(c0392k, x0Var, 2, value12);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key13 = entry.getKey();
                                Object value13 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key13);
                                C0397p.b(c0392k, x0Var, 2, value13);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key14 = entry.getKey();
                                Object value14 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key14);
                                C0397p.b(c0392k, x0Var, 2, value14);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key15 = entry.getKey();
                                Object value15 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key15);
                                C0397p.b(c0392k, x0Var, 2, value15);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key16 = entry.getKey();
                                Object value16 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key16);
                                C0397p.b(c0392k, x0Var, 2, value16);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key17 = entry.getKey();
                                Object value17 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key17);
                                C0397p.b(c0392k, x0Var, 2, value17);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue >> 31) ^ (iIntValue << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key18 = entry.getKey();
                                Object value18 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key18);
                                C0397p.b(c0392k, x0Var, 2, value18);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue >> 63) ^ (jLongValue << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key19 = entry.getKey();
                                Object value19 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key19);
                                C0397p.b(c0392k, x0Var, 2, value19);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        ((Float) key).getClass();
                        iH = 4;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key110 = entry.getKey();
                                Object value110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key110);
                                C0397p.b(c0392k, x0Var, 2, value110);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111 = entry.getKey();
                                Object value111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111);
                                C0397p.b(c0392k, x0Var, 2, value111);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key112 = entry.getKey();
                                Object value112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key112);
                                C0397p.b(c0392k, x0Var, 2, value112);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key113 = entry.getKey();
                                Object value113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key113);
                                C0397p.b(c0392k, x0Var, 2, value113);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key114 = entry.getKey();
                                Object value114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key114);
                                C0397p.b(c0392k, x0Var, 2, value114);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key115 = entry.getKey();
                                Object value115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key115);
                                C0397p.b(c0392k, x0Var, 2, value115);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key116 = entry.getKey();
                                Object value116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key116);
                                C0397p.b(c0392k, x0Var, 2, value116);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key117 = entry.getKey();
                                Object value117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key117);
                                C0397p.b(c0392k, x0Var, 2, value117);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key118 = entry.getKey();
                                Object value118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key118);
                                C0397p.b(c0392k, x0Var, 2, value118);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key119 = entry.getKey();
                                Object value119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key119);
                                C0397p.b(c0392k, x0Var, 2, value119);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1110 = entry.getKey();
                                Object value1110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1110);
                                C0397p.b(c0392k, x0Var, 2, value1110);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111 = entry.getKey();
                                Object value1111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111);
                                C0397p.b(c0392k, x0Var, 2, value1111);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1112 = entry.getKey();
                                Object value1112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1112);
                                C0397p.b(c0392k, x0Var, 2, value1112);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1113 = entry.getKey();
                                Object value1113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1113);
                                C0397p.b(c0392k, x0Var, 2, value1113);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1114 = entry.getKey();
                                Object value1114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1114);
                                C0397p.b(c0392k, x0Var, 2, value1114);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1115 = entry.getKey();
                                Object value1115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1115);
                                C0397p.b(c0392k, x0Var, 2, value1115);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1116 = entry.getKey();
                                Object value1116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1116);
                                C0397p.b(c0392k, x0Var, 2, value1116);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue2 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1117 = entry.getKey();
                                Object value1117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1117);
                                C0397p.b(c0392k, x0Var, 2, value1117);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iH = C0392k.H(((Long) key).longValue());
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1118 = entry.getKey();
                                Object value1118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1118);
                                C0397p.b(c0392k, x0Var, 2, value1118);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1119 = entry.getKey();
                                Object value1119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1119);
                                C0397p.b(c0392k, x0Var, 2, value1119);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11110 = entry.getKey();
                                Object value11110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11110);
                                C0397p.b(c0392k, x0Var, 2, value11110);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111 = entry.getKey();
                                Object value11111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111);
                                C0397p.b(c0392k, x0Var, 2, value11111);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11112 = entry.getKey();
                                Object value11112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11112);
                                C0397p.b(c0392k, x0Var, 2, value11112);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11113 = entry.getKey();
                                Object value11113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11113);
                                C0397p.b(c0392k, x0Var, 2, value11113);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11114 = entry.getKey();
                                Object value11114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11114);
                                C0397p.b(c0392k, x0Var, 2, value11114);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11115 = entry.getKey();
                                Object value11115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11115);
                                C0397p.b(c0392k, x0Var, 2, value11115);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11116 = entry.getKey();
                                Object value11116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11116);
                                C0397p.b(c0392k, x0Var, 2, value11116);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11117 = entry.getKey();
                                Object value11117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11117);
                                C0397p.b(c0392k, x0Var, 2, value11117);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11118 = entry.getKey();
                                Object value11118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11118);
                                C0397p.b(c0392k, x0Var, 2, value11118);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11119 = entry.getKey();
                                Object value11119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11119);
                                C0397p.b(c0392k, x0Var, 2, value11119);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111110 = entry.getKey();
                                Object value111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111110);
                                C0397p.b(c0392k, x0Var, 2, value111110);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111 = entry.getKey();
                                Object value111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111);
                                C0397p.b(c0392k, x0Var, 2, value111111);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111112 = entry.getKey();
                                Object value111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111112);
                                C0397p.b(c0392k, x0Var, 2, value111112);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111113 = entry.getKey();
                                Object value111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111113);
                                C0397p.b(c0392k, x0Var, 2, value111113);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111114 = entry.getKey();
                                Object value111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111114);
                                C0397p.b(c0392k, x0Var, 2, value111114);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue3 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111115 = entry.getKey();
                                Object value111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111115);
                                C0397p.b(c0392k, x0Var, 2, value111115);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iH = C0392k.H(((Long) key).longValue());
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111116 = entry.getKey();
                                Object value111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111116);
                                C0397p.b(c0392k, x0Var, 2, value111116);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111117 = entry.getKey();
                                Object value111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111117);
                                C0397p.b(c0392k, x0Var, 2, value111117);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111118 = entry.getKey();
                                Object value111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111118);
                                C0397p.b(c0392k, x0Var, 2, value111118);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111119 = entry.getKey();
                                Object value111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111119);
                                C0397p.b(c0392k, x0Var, 2, value111119);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111110 = entry.getKey();
                                Object value1111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111110);
                                C0397p.b(c0392k, x0Var, 2, value1111110);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111 = entry.getKey();
                                Object value1111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111112 = entry.getKey();
                                Object value1111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111112);
                                C0397p.b(c0392k, x0Var, 2, value1111112);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111113 = entry.getKey();
                                Object value1111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111113);
                                C0397p.b(c0392k, x0Var, 2, value1111113);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111114 = entry.getKey();
                                Object value1111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111114);
                                C0397p.b(c0392k, x0Var, 2, value1111114);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111115 = entry.getKey();
                                Object value1111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111115);
                                C0397p.b(c0392k, x0Var, 2, value1111115);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111116 = entry.getKey();
                                Object value1111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111116);
                                C0397p.b(c0392k, x0Var, 2, value1111116);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111117 = entry.getKey();
                                Object value1111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111117);
                                C0397p.b(c0392k, x0Var, 2, value1111117);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111118 = entry.getKey();
                                Object value1111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111118);
                                C0397p.b(c0392k, x0Var, 2, value1111118);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111119 = entry.getKey();
                                Object value1111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111119);
                                C0397p.b(c0392k, x0Var, 2, value1111119);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111110 = entry.getKey();
                                Object value11111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111110);
                                C0397p.b(c0392k, x0Var, 2, value11111110);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111 = entry.getKey();
                                Object value11111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111112 = entry.getKey();
                                Object value11111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111112);
                                C0397p.b(c0392k, x0Var, 2, value11111112);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue4 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111113 = entry.getKey();
                                Object value11111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111113);
                                C0397p.b(c0392k, x0Var, 2, value11111113);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iH = C0392k.v(((Integer) key).intValue());
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111114 = entry.getKey();
                                Object value11111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111114);
                                C0397p.b(c0392k, x0Var, 2, value11111114);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111115 = entry.getKey();
                                Object value11111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111115);
                                C0397p.b(c0392k, x0Var, 2, value11111115);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111116 = entry.getKey();
                                Object value11111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111116);
                                C0397p.b(c0392k, x0Var, 2, value11111116);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111117 = entry.getKey();
                                Object value11111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111117);
                                C0397p.b(c0392k, x0Var, 2, value11111117);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111118 = entry.getKey();
                                Object value11111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111118);
                                C0397p.b(c0392k, x0Var, 2, value11111118);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111119 = entry.getKey();
                                Object value11111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111119);
                                C0397p.b(c0392k, x0Var, 2, value11111119);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111110 = entry.getKey();
                                Object value111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111110);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111 = entry.getKey();
                                Object value111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111112 = entry.getKey();
                                Object value111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111112);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111113 = entry.getKey();
                                Object value111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111113);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111114 = entry.getKey();
                                Object value111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111114);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111115 = entry.getKey();
                                Object value111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111115);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111116 = entry.getKey();
                                Object value111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111116);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111117 = entry.getKey();
                                Object value111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111117);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111118 = entry.getKey();
                                Object value111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111118);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111119 = entry.getKey();
                                Object value111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111119);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111110 = entry.getKey();
                                Object value1111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111110);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue5 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111 = entry.getKey();
                                Object value1111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                        ((Long) key).getClass();
                        iH = 8;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111112 = entry.getKey();
                                Object value1111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111112);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111113 = entry.getKey();
                                Object value1111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111113);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111114 = entry.getKey();
                                Object value1111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111114);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111115 = entry.getKey();
                                Object value1111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111115);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111116 = entry.getKey();
                                Object value1111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111116);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111117 = entry.getKey();
                                Object value1111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111117);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111118 = entry.getKey();
                                Object value1111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111118);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111119 = entry.getKey();
                                Object value1111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111119);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111110 = entry.getKey();
                                Object value11111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111110);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111 = entry.getKey();
                                Object value11111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111112 = entry.getKey();
                                Object value11111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111112);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111113 = entry.getKey();
                                Object value11111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111113);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111114 = entry.getKey();
                                Object value11111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111114);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111115 = entry.getKey();
                                Object value11111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111115);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111116 = entry.getKey();
                                Object value11111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111116);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111117 = entry.getKey();
                                Object value11111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111117);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111118 = entry.getKey();
                                Object value11111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111118);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue6 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111119 = entry.getKey();
                                Object value11111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111119);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 6:
                        ((Integer) key).getClass();
                        iH = 4;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111110 = entry.getKey();
                                Object value111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111110);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111 = entry.getKey();
                                Object value111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111112 = entry.getKey();
                                Object value111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111112);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111113 = entry.getKey();
                                Object value111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111113);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111114 = entry.getKey();
                                Object value111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111114);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111115 = entry.getKey();
                                Object value111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111115);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111116 = entry.getKey();
                                Object value111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111116);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111117 = entry.getKey();
                                Object value111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111117);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111118 = entry.getKey();
                                Object value111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111118);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111119 = entry.getKey();
                                Object value111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111119);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111110 = entry.getKey();
                                Object value1111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111110);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111 = entry.getKey();
                                Object value1111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111112 = entry.getKey();
                                Object value1111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111112);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111113 = entry.getKey();
                                Object value1111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111113);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111114 = entry.getKey();
                                Object value1111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111114);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111115 = entry.getKey();
                                Object value1111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111115);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111116 = entry.getKey();
                                Object value1111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111116);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue7 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111117 = entry.getKey();
                                Object value1111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111117);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 7:
                        ((Boolean) key).getClass();
                        iH = 1;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111118 = entry.getKey();
                                Object value1111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111118);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111119 = entry.getKey();
                                Object value1111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111119);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111110 = entry.getKey();
                                Object value11111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111110);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111 = entry.getKey();
                                Object value11111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111112 = entry.getKey();
                                Object value11111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111112);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111113 = entry.getKey();
                                Object value11111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111113);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111114 = entry.getKey();
                                Object value11111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111114);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111115 = entry.getKey();
                                Object value11111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111115);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111116 = entry.getKey();
                                Object value11111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111116);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111117 = entry.getKey();
                                Object value11111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111117);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111118 = entry.getKey();
                                Object value11111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111118);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111119 = entry.getKey();
                                Object value11111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111119);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111110 = entry.getKey();
                                Object value111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111110);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111 = entry.getKey();
                                Object value111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111112 = entry.getKey();
                                Object value111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111112);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111113 = entry.getKey();
                                Object value111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111113);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111114 = entry.getKey();
                                Object value111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111114);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue8 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111115 = entry.getKey();
                                Object value111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111115);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 8:
                        iH = key instanceof C0388g ? C0392k.n((C0388g) key) : C0392k.C((String) key);
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111116 = entry.getKey();
                                Object value111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111111116);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111117 = entry.getKey();
                                Object value111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111111117);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111118 = entry.getKey();
                                Object value111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111111118);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111119 = entry.getKey();
                                Object value111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111111119);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111110 = entry.getKey();
                                Object value1111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111110);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111 = entry.getKey();
                                Object value1111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111112 = entry.getKey();
                                Object value1111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111112);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111113 = entry.getKey();
                                Object value1111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111113);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111114 = entry.getKey();
                                Object value1111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111114);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111115 = entry.getKey();
                                Object value1111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111115);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111116 = entry.getKey();
                                Object value1111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111116);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111117 = entry.getKey();
                                Object value1111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111117);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111118 = entry.getKey();
                                Object value1111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111118);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111119 = entry.getKey();
                                Object value1111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111119);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111110 = entry.getKey();
                                Object value11111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111110);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111 = entry.getKey();
                                Object value11111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111112 = entry.getKey();
                                Object value11111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111112);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue9 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111113 = entry.getKey();
                                Object value11111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111113);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iH = ((AbstractC0401u) ((AbstractC0381a) key)).a(null);
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111114 = entry.getKey();
                                Object value11111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111114);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111115 = entry.getKey();
                                Object value11111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111115);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111116 = entry.getKey();
                                Object value11111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111116);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111117 = entry.getKey();
                                Object value11111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111117);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111118 = entry.getKey();
                                Object value11111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111118);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111119 = entry.getKey();
                                Object value11111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111119);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111110 = entry.getKey();
                                Object value111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111110);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111 = entry.getKey();
                                Object value111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111112 = entry.getKey();
                                Object value111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111112);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111113 = entry.getKey();
                                Object value111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111113);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111114 = entry.getKey();
                                Object value111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111114);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111115 = entry.getKey();
                                Object value111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111115);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111116 = entry.getKey();
                                Object value111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111116);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111117 = entry.getKey();
                                Object value111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111117);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111118 = entry.getKey();
                                Object value111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111118);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111119 = entry.getKey();
                                Object value111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111119);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111110 = entry.getKey();
                                Object value1111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111110);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue10 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111 = entry.getKey();
                                Object value1111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC0401u) ((AbstractC0381a) key)).a(null);
                        iF = C0392k.F(iA);
                        iH = iA + iF;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111112 = entry.getKey();
                                Object value1111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111112);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111113 = entry.getKey();
                                Object value1111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111113);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111114 = entry.getKey();
                                Object value1111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111114);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111115 = entry.getKey();
                                Object value1111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111115);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111116 = entry.getKey();
                                Object value1111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111116);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111117 = entry.getKey();
                                Object value1111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111117);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111118 = entry.getKey();
                                Object value1111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111118);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111119 = entry.getKey();
                                Object value1111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111119);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111110 = entry.getKey();
                                Object value11111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111110);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111 = entry.getKey();
                                Object value11111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111112 = entry.getKey();
                                Object value11111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111112);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111113 = entry.getKey();
                                Object value11111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111113);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111114 = entry.getKey();
                                Object value11111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111114);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111115 = entry.getKey();
                                Object value11111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111115);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111116 = entry.getKey();
                                Object value11111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111116);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111117 = entry.getKey();
                                Object value11111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111117);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111118 = entry.getKey();
                                Object value11111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111118);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue11 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111119 = entry.getKey();
                                Object value11111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111119);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        if (key instanceof C0388g) {
                            iH = C0392k.n((C0388g) key);
                        } else {
                            iA = ((byte[]) key).length;
                            iF = C0392k.F(iA);
                            iH = iA + iF;
                        }
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111110 = entry.getKey();
                                Object value111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111110);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111 = entry.getKey();
                                Object value111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111112 = entry.getKey();
                                Object value111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111112);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111113 = entry.getKey();
                                Object value111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111113);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111114 = entry.getKey();
                                Object value111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111114);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111115 = entry.getKey();
                                Object value111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111115);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111116 = entry.getKey();
                                Object value111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111116);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111117 = entry.getKey();
                                Object value111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111117);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111118 = entry.getKey();
                                Object value111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111118);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111119 = entry.getKey();
                                Object value111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111119);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111110 = entry.getKey();
                                Object value1111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111110);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111112 = entry.getKey();
                                Object value1111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111112);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111113 = entry.getKey();
                                Object value1111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111113);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111114 = entry.getKey();
                                Object value1111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111114);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111115 = entry.getKey();
                                Object value1111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111115);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111116 = entry.getKey();
                                Object value1111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111116);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue12 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111117 = entry.getKey();
                                Object value1111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111117);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iH = C0392k.F(((Integer) key).intValue());
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111118 = entry.getKey();
                                Object value1111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111118);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111119 = entry.getKey();
                                Object value1111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111119);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111110 = entry.getKey();
                                Object value11111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111110);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111112 = entry.getKey();
                                Object value11111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111112);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111113 = entry.getKey();
                                Object value11111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111113);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111114 = entry.getKey();
                                Object value11111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111114);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111115 = entry.getKey();
                                Object value11111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111115);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111116 = entry.getKey();
                                Object value11111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111116);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111117 = entry.getKey();
                                Object value11111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111117);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111118 = entry.getKey();
                                Object value11111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111118);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111119 = entry.getKey();
                                Object value11111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111119);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111110);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111112);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111113);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111114);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue13 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111115);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 13:
                        iH = C0392k.v(((Integer) key).intValue());
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111116);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111117);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111118);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111119);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111110);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111112);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111113);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111114);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111115);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111116);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111117);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111118);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111119);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111110);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111112);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue14 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111113);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 14:
                        ((Integer) key).getClass();
                        iH = 4;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111114);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111115);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111116);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111117);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111118);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111119);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111115);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111116);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111117);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111118);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111119);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue15 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue15 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 15:
                        ((Long) key).getClass();
                        iH = 8;
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111115);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111116);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111117);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111118);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111119);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111115);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111116);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111117);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111118);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue16 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111119);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue17 = ((Integer) key).intValue();
                        iH = C0392k.F((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111115);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111116 = entry.getKey();
                                Object value111111111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111116);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111117 = entry.getKey();
                                Object value111111111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111117);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111118 = entry.getKey();
                                Object value111111111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111118);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111119 = entry.getKey();
                                Object value111111111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111119);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111110 = entry.getKey();
                                Object value1111111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111111 = entry.getKey();
                                Object value1111111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111111);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111112 = entry.getKey();
                                Object value1111111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111113 = entry.getKey();
                                Object value1111111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111114 = entry.getKey();
                                Object value1111111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111115 = entry.getKey();
                                Object value1111111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111115);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue18 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111116 = entry.getKey();
                                Object value1111111111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111116);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue17 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111117 = entry.getKey();
                                Object value1111111111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111117);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 17:
                        long jLongValue18 = ((Long) key).longValue();
                        iH = C0392k.H((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                        i6 = iH + iD2;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111118 = entry.getKey();
                                Object value1111111111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111118);
                                i7 = 2;
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key1111111111111111111111111111119 = entry.getKey();
                                Object value1111111111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key1111111111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value1111111111111111111111111111119);
                                i7 = 2;
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111110 = entry.getKey();
                                Object value11111111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111111 = entry.getKey();
                                Object value11111111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111111);
                                i7 = 2;
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111112 = entry.getKey();
                                Object value11111111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 5:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111113 = entry.getKey();
                                Object value11111111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111114 = entry.getKey();
                                Object value11111111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111115 = entry.getKey();
                                Object value11111111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111115);
                                i7 = 2;
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111116 = entry.getKey();
                                Object value11111111111111111111111111111116 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111116);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111116);
                                i7 = 2;
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111117 = entry.getKey();
                                Object value11111111111111111111111111111117 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111117);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111117);
                                i7 = 2;
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111118 = entry.getKey();
                                Object value11111111111111111111111111111118 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111118);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111118);
                                i7 = 2;
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                c0392k.Z(iH2 + iD + i6);
                                Object key11111111111111111111111111111119 = entry.getKey();
                                Object value11111111111111111111111111111119 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key11111111111111111111111111111119);
                                C0397p.b(c0392k, x0Var, 2, value11111111111111111111111111111119);
                                i7 = 2;
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111110 = entry.getKey();
                                Object value111111111111111111111111111111110 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111110);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111110);
                                i7 = 2;
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111111 = entry.getKey();
                                Object value111111111111111111111111111111111 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111111);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111111);
                                i7 = 2;
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111112 = entry.getKey();
                                Object value111111111111111111111111111111112 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111112);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111112);
                                i7 = 2;
                                break;
                            case 15:
                                ((Long) value).getClass();
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111113 = entry.getKey();
                                Object value111111111111111111111111111111113 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111113);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111113);
                                i7 = 2;
                                break;
                            case 16:
                                int iIntValue19 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111114 = entry.getKey();
                                Object value111111111111111111111111111111114 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111114);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111114);
                                i7 = 2;
                                break;
                            case 17:
                                long jLongValue19 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                                c0392k.Z(iH2 + iD + i6);
                                Object key111111111111111111111111111111115 = entry.getKey();
                                Object value111111111111111111111111111111115 = entry.getValue();
                                C0397p.b(c0392k, v0Var, 1, key111111111111111111111111111111115);
                                C0397p.b(c0392k, x0Var, 2, value111111111111111111111111111111115);
                                i7 = 2;
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void a(Object obj, Object obj2) {
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f6014a;
            if (i4 >= iArr.length) {
                Z.B(this.f6026m, obj, obj2);
                return;
            }
            int iP = P(i4);
            long j4 = 1048575 & iP;
            int i5 = iArr[i4];
            switch (O(iP)) {
                case 0:
                    if (q(i4, obj2)) {
                        q0 q0Var = r0.f6130c;
                        q0Var.m(obj, j4, q0Var.e(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 1:
                    if (q(i4, obj2)) {
                        q0 q0Var2 = r0.f6130c;
                        q0Var2.n(obj, j4, q0Var2.f(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 2:
                    if (q(i4, obj2)) {
                        r0.r(obj, j4, r0.f6130c.h(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 3:
                    if (q(i4, obj2)) {
                        r0.r(obj, j4, r0.f6130c.h(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 4:
                    if (q(i4, obj2)) {
                        r0.q(r0.f6130c.g(j4, obj2), j4, obj);
                        K(i4, obj);
                    }
                    break;
                case 5:
                    if (q(i4, obj2)) {
                        r0.r(obj, j4, r0.f6130c.h(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 6:
                    if (q(i4, obj2)) {
                        r0.q(r0.f6130c.g(j4, obj2), j4, obj);
                        K(i4, obj);
                    }
                    break;
                case 7:
                    if (q(i4, obj2)) {
                        q0 q0Var3 = r0.f6130c;
                        q0Var3.k(obj, j4, q0Var3.c(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 8:
                    if (q(i4, obj2)) {
                        r0.s(j4, obj, r0.f6130c.i(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 9:
                    v(obj, i4, obj2);
                    break;
                case 10:
                    if (q(i4, obj2)) {
                        r0.s(j4, obj, r0.f6130c.i(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 11:
                    if (q(i4, obj2)) {
                        r0.q(r0.f6130c.g(j4, obj2), j4, obj);
                        K(i4, obj);
                    }
                    break;
                case 12:
                    if (q(i4, obj2)) {
                        r0.q(r0.f6130c.g(j4, obj2), j4, obj);
                        K(i4, obj);
                    }
                    break;
                case 13:
                    if (q(i4, obj2)) {
                        r0.q(r0.f6130c.g(j4, obj2), j4, obj);
                        K(i4, obj);
                    }
                    break;
                case 14:
                    if (q(i4, obj2)) {
                        r0.r(obj, j4, r0.f6130c.h(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 15:
                    if (q(i4, obj2)) {
                        r0.q(r0.f6130c.g(j4, obj2), j4, obj);
                        K(i4, obj);
                    }
                    break;
                case 16:
                    if (q(i4, obj2)) {
                        r0.r(obj, j4, r0.f6130c.h(j4, obj2));
                        K(i4, obj);
                    }
                    break;
                case 17:
                    v(obj, i4, obj2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                case 37:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                case 40:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f6025l.b(j4, obj, obj2);
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    Class cls = Z.f6043a;
                    q0 q0Var4 = r0.f6130c;
                    Object objI = q0Var4.i(j4, obj);
                    Object objI2 = q0Var4.i(j4, obj2);
                    this.f6027n.getClass();
                    r0.s(j4, obj, K.b(objI, objI2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (s(i5, i4, obj2)) {
                        r0.s(j4, obj, r0.f6130c.i(j4, obj2));
                        L(i5, i4, obj);
                    }
                    break;
                case 60:
                    w(obj, i4, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (s(i5, i4, obj2)) {
                        r0.s(j4, obj, r0.f6130c.i(j4, obj2));
                        L(i5, i4, obj);
                    }
                    break;
                case 68:
                    w(obj, i4, obj2);
                    break;
            }
            i4 += 3;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void b(Object obj, G g4) throws IOException {
        g4.getClass();
        if (!this.f6020g) {
            Q(obj, g4);
            return;
        }
        int[] iArr = this.f6014a;
        int length = iArr.length;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iP = P(i4);
            int i5 = iArr[i4];
            switch (O(iP)) {
                case 0:
                    if (q(i4, obj)) {
                        g4.c(i5, r0.f6130c.e(iP & 1048575, obj));
                    }
                    break;
                case 1:
                    if (q(i4, obj)) {
                        g4.g(r0.f6130c.f(iP & 1048575, obj), i5);
                    }
                    break;
                case 2:
                    if (q(i4, obj)) {
                        g4.j(i5, r0.f6130c.h(iP & 1048575, obj));
                    }
                    break;
                case 3:
                    if (q(i4, obj)) {
                        g4.q(i5, r0.f6130c.h(iP & 1048575, obj));
                    }
                    break;
                case 4:
                    if (q(i4, obj)) {
                        g4.i(i5, r0.f6130c.g(iP & 1048575, obj));
                    }
                    break;
                case 5:
                    if (q(i4, obj)) {
                        g4.f(i5, r0.f6130c.h(iP & 1048575, obj));
                    }
                    break;
                case 6:
                    if (q(i4, obj)) {
                        g4.e(i5, r0.f6130c.g(iP & 1048575, obj));
                    }
                    break;
                case 7:
                    if (q(i4, obj)) {
                        g4.a(i5, r0.f6130c.c(iP & 1048575, obj));
                    }
                    break;
                case 8:
                    if (q(i4, obj)) {
                        S(i5, r0.f6130c.i(iP & 1048575, obj), g4);
                    }
                    break;
                case 9:
                    if (q(i4, obj)) {
                        g4.k(i5, r0.f6130c.i(iP & 1048575, obj), n(i4));
                    }
                    break;
                case 10:
                    if (q(i4, obj)) {
                        g4.b(i5, (C0388g) r0.f6130c.i(iP & 1048575, obj));
                    }
                    break;
                case 11:
                    if (q(i4, obj)) {
                        g4.p(i5, r0.f6130c.g(iP & 1048575, obj));
                    }
                    break;
                case 12:
                    if (q(i4, obj)) {
                        g4.d(i5, r0.f6130c.g(iP & 1048575, obj));
                    }
                    break;
                case 13:
                    if (q(i4, obj)) {
                        g4.l(i5, r0.f6130c.g(iP & 1048575, obj));
                    }
                    break;
                case 14:
                    if (q(i4, obj)) {
                        g4.m(i5, r0.f6130c.h(iP & 1048575, obj));
                    }
                    break;
                case 15:
                    if (q(i4, obj)) {
                        g4.n(i5, r0.f6130c.g(iP & 1048575, obj));
                    }
                    break;
                case 16:
                    if (q(i4, obj)) {
                        g4.o(i5, r0.f6130c.h(iP & 1048575, obj));
                    }
                    break;
                case 17:
                    if (q(i4, obj)) {
                        g4.h(i5, r0.f6130c.i(iP & 1048575, obj), n(i4));
                    }
                    break;
                case 18:
                    Z.F(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 19:
                    Z.J(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 20:
                    Z.M(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 21:
                    Z.U(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 22:
                    Z.L(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 23:
                    Z.I(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 24:
                    Z.H(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 25:
                    Z.D(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 26:
                    Z.S(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4);
                    break;
                case 27:
                    Z.N(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, n(i4));
                    break;
                case 28:
                    Z.E(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4);
                    break;
                case 29:
                    Z.T(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 30:
                    Z.G(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 31:
                    Z.O(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 32:
                    Z.P(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 33:
                    Z.Q(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 34:
                    Z.R(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, false);
                    break;
                case 35:
                    Z.F(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    Z.J(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 37:
                    Z.M(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    Z.U(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                    Z.L(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 40:
                    Z.I(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 41:
                    Z.H(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    Z.D(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 43:
                    Z.T(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 44:
                    Z.G(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                    Z.O(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 46:
                    Z.P(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 47:
                    Z.Q(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 48:
                    Z.R(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, true);
                    break;
                case 49:
                    Z.K(iArr[i4], (List) r0.f6130c.i(iP & 1048575, obj), g4, n(i4));
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    R(g4, i5, r0.f6130c.i(iP & 1048575, obj), i4);
                    break;
                case 51:
                    if (s(i5, i4, obj)) {
                        g4.c(i5, ((Double) r0.f6130c.i(iP & 1048575, obj)).doubleValue());
                    }
                    break;
                case 52:
                    if (s(i5, i4, obj)) {
                        g4.g(((Float) r0.f6130c.i(iP & 1048575, obj)).floatValue(), i5);
                    }
                    break;
                case 53:
                    if (s(i5, i4, obj)) {
                        g4.j(i5, D(iP & 1048575, obj));
                    }
                    break;
                case 54:
                    if (s(i5, i4, obj)) {
                        g4.q(i5, D(iP & 1048575, obj));
                    }
                    break;
                case 55:
                    if (s(i5, i4, obj)) {
                        g4.i(i5, C(iP & 1048575, obj));
                    }
                    break;
                case 56:
                    if (s(i5, i4, obj)) {
                        g4.f(i5, D(iP & 1048575, obj));
                    }
                    break;
                case 57:
                    if (s(i5, i4, obj)) {
                        g4.e(i5, C(iP & 1048575, obj));
                    }
                    break;
                case 58:
                    if (s(i5, i4, obj)) {
                        g4.a(i5, ((Boolean) r0.f6130c.i(iP & 1048575, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (s(i5, i4, obj)) {
                        S(i5, r0.f6130c.i(iP & 1048575, obj), g4);
                    }
                    break;
                case 60:
                    if (s(i5, i4, obj)) {
                        g4.k(i5, r0.f6130c.i(iP & 1048575, obj), n(i4));
                    }
                    break;
                case 61:
                    if (s(i5, i4, obj)) {
                        g4.b(i5, (C0388g) r0.f6130c.i(iP & 1048575, obj));
                    }
                    break;
                case 62:
                    if (s(i5, i4, obj)) {
                        g4.p(i5, C(iP & 1048575, obj));
                    }
                    break;
                case 63:
                    if (s(i5, i4, obj)) {
                        g4.d(i5, C(iP & 1048575, obj));
                    }
                    break;
                case 64:
                    if (s(i5, i4, obj)) {
                        g4.l(i5, C(iP & 1048575, obj));
                    }
                    break;
                case 65:
                    if (s(i5, i4, obj)) {
                        g4.m(i5, D(iP & 1048575, obj));
                    }
                    break;
                case 66:
                    if (s(i5, i4, obj)) {
                        g4.n(i5, C(iP & 1048575, obj));
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (s(i5, i4, obj)) {
                        g4.o(i5, D(iP & 1048575, obj));
                    }
                    break;
                case 68:
                    if (s(i5, i4, obj)) {
                        g4.h(i5, r0.f6130c.i(iP & 1048575, obj), n(i4));
                    }
                    break;
            }
        }
        this.f6026m.getClass();
        ((AbstractC0401u) obj).unknownFields.d(g4);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final int c(AbstractC0401u abstractC0401u) {
        int i4;
        int iB;
        int i5;
        int[] iArr = this.f6014a;
        int length = iArr.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int iP = P(i7);
            int i8 = iArr[i7];
            long j4 = 1048575 & iP;
            int i9 = 1237;
            int iHashCode = 37;
            switch (O(iP)) {
                case 0:
                    i4 = i6 * 53;
                    iB = AbstractC0403w.b(Double.doubleToLongBits(r0.f6130c.e(j4, abstractC0401u)));
                    i6 = iB + i4;
                    break;
                case 1:
                    i4 = i6 * 53;
                    iB = Float.floatToIntBits(r0.f6130c.f(j4, abstractC0401u));
                    i6 = iB + i4;
                    break;
                case 2:
                    i4 = i6 * 53;
                    iB = AbstractC0403w.b(r0.f6130c.h(j4, abstractC0401u));
                    i6 = iB + i4;
                    break;
                case 3:
                    i4 = i6 * 53;
                    iB = AbstractC0403w.b(r0.f6130c.h(j4, abstractC0401u));
                    i6 = iB + i4;
                    break;
                case 4:
                    i4 = i6 * 53;
                    iB = r0.f6130c.g(j4, abstractC0401u);
                    i6 = iB + i4;
                    break;
                case 5:
                    i4 = i6 * 53;
                    iB = AbstractC0403w.b(r0.f6130c.h(j4, abstractC0401u));
                    i6 = iB + i4;
                    break;
                case 6:
                    i4 = i6 * 53;
                    iB = r0.f6130c.g(j4, abstractC0401u);
                    i6 = iB + i4;
                    break;
                case 7:
                    i5 = i6 * 53;
                    boolean zC = r0.f6130c.c(j4, abstractC0401u);
                    Charset charset = AbstractC0403w.f6139a;
                    if (zC) {
                        i9 = 1231;
                    }
                    i6 = i9 + i5;
                    break;
                case 8:
                    i4 = i6 * 53;
                    iB = ((String) r0.f6130c.i(j4, abstractC0401u)).hashCode();
                    i6 = iB + i4;
                    break;
                case 9:
                    Object objI = r0.f6130c.i(j4, abstractC0401u);
                    if (objI != null) {
                        iHashCode = objI.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
                    break;
                case 10:
                    i4 = i6 * 53;
                    iB = r0.f6130c.i(j4, abstractC0401u).hashCode();
                    i6 = iB + i4;
                    break;
                case 11:
                    i4 = i6 * 53;
                    iB = r0.f6130c.g(j4, abstractC0401u);
                    i6 = iB + i4;
                    break;
                case 12:
                    i4 = i6 * 53;
                    iB = r0.f6130c.g(j4, abstractC0401u);
                    i6 = iB + i4;
                    break;
                case 13:
                    i4 = i6 * 53;
                    iB = r0.f6130c.g(j4, abstractC0401u);
                    i6 = iB + i4;
                    break;
                case 14:
                    i4 = i6 * 53;
                    iB = AbstractC0403w.b(r0.f6130c.h(j4, abstractC0401u));
                    i6 = iB + i4;
                    break;
                case 15:
                    i4 = i6 * 53;
                    iB = r0.f6130c.g(j4, abstractC0401u);
                    i6 = iB + i4;
                    break;
                case 16:
                    i4 = i6 * 53;
                    iB = AbstractC0403w.b(r0.f6130c.h(j4, abstractC0401u));
                    i6 = iB + i4;
                    break;
                case 17:
                    Object objI2 = r0.f6130c.i(j4, abstractC0401u);
                    if (objI2 != null) {
                        iHashCode = objI2.hashCode();
                    }
                    i6 = (i6 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                case 37:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                case 40:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    i4 = i6 * 53;
                    iB = r0.f6130c.i(j4, abstractC0401u).hashCode();
                    i6 = iB + i4;
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    i4 = i6 * 53;
                    iB = r0.f6130c.i(j4, abstractC0401u).hashCode();
                    i6 = iB + i4;
                    break;
                case 51:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = AbstractC0403w.b(Double.doubleToLongBits(((Double) r0.f6130c.i(j4, abstractC0401u)).doubleValue()));
                        i6 = iB + i4;
                    }
                    break;
                case 52:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = Float.floatToIntBits(((Float) r0.f6130c.i(j4, abstractC0401u)).floatValue());
                        i6 = iB + i4;
                    }
                    break;
                case 53:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = AbstractC0403w.b(D(j4, abstractC0401u));
                        i6 = iB + i4;
                    }
                    break;
                case 54:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = AbstractC0403w.b(D(j4, abstractC0401u));
                        i6 = iB + i4;
                    }
                    break;
                case 55:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = C(j4, abstractC0401u);
                        i6 = iB + i4;
                    }
                    break;
                case 56:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = AbstractC0403w.b(D(j4, abstractC0401u));
                        i6 = iB + i4;
                    }
                    break;
                case 57:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = C(j4, abstractC0401u);
                        i6 = iB + i4;
                    }
                    break;
                case 58:
                    if (s(i8, i7, abstractC0401u)) {
                        i5 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) r0.f6130c.i(j4, abstractC0401u)).booleanValue();
                        Charset charset2 = AbstractC0403w.f6139a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i5;
                    }
                    break;
                case 59:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = ((String) r0.f6130c.i(j4, abstractC0401u)).hashCode();
                        i6 = iB + i4;
                    }
                    break;
                case 60:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = r0.f6130c.i(j4, abstractC0401u).hashCode();
                        i6 = iB + i4;
                    }
                    break;
                case 61:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = r0.f6130c.i(j4, abstractC0401u).hashCode();
                        i6 = iB + i4;
                    }
                    break;
                case 62:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = C(j4, abstractC0401u);
                        i6 = iB + i4;
                    }
                    break;
                case 63:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = C(j4, abstractC0401u);
                        i6 = iB + i4;
                    }
                    break;
                case 64:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = C(j4, abstractC0401u);
                        i6 = iB + i4;
                    }
                    break;
                case 65:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = AbstractC0403w.b(D(j4, abstractC0401u));
                        i6 = iB + i4;
                    }
                    break;
                case 66:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = C(j4, abstractC0401u);
                        i6 = iB + i4;
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = AbstractC0403w.b(D(j4, abstractC0401u));
                        i6 = iB + i4;
                    }
                    break;
                case 68:
                    if (s(i8, i7, abstractC0401u)) {
                        i4 = i6 * 53;
                        iB = r0.f6130c.i(j4, abstractC0401u).hashCode();
                        i6 = iB + i4;
                    }
                    break;
            }
        }
        this.f6026m.getClass();
        return abstractC0401u.unknownFields.hashCode() + (i6 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final void d(Object obj) {
        if (r(obj)) {
            if (obj instanceof AbstractC0401u) {
                AbstractC0401u abstractC0401u = (AbstractC0401u) obj;
                abstractC0401u.d();
                abstractC0401u.c();
                abstractC0401u.j();
            }
            int[] iArr = this.f6014a;
            int length = iArr.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int iP = P(i4);
                long j4 = 1048575 & iP;
                int iO = O(iP);
                if (iO != 9) {
                    if (iO != 60 && iO != 68) {
                        switch (iO) {
                            case 17:
                                if (q(i4, obj)) {
                                    n(i4).d(f6013p.getObject(obj, j4));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                            case 37:
                            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                            case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                            case 40:
                            case 41:
                            case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                            case 43:
                            case 44:
                            case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f6025l.a(j4, obj);
                                break;
                            case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                                Unsafe unsafe = f6013p;
                                Object object = unsafe.getObject(obj, j4);
                                if (object != null) {
                                    this.f6027n.getClass();
                                    K.c(object);
                                    unsafe.putObject(obj, j4, object);
                                }
                                break;
                        }
                    } else if (s(iArr[i4], i4, obj)) {
                        n(i4).d(f6013p.getObject(obj, j4));
                    }
                } else if (q(i4, obj)) {
                    n(i4).d(f6013p.getObject(obj, j4));
                }
            }
            this.f6026m.getClass();
            j0.b(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean e(AbstractC0401u abstractC0401u, Object obj) {
        int[] iArr = this.f6014a;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            boolean zC = true;
            if (i4 >= length) {
                this.f6026m.getClass();
                return abstractC0401u.unknownFields.equals(((AbstractC0401u) obj).unknownFields);
            }
            int iP = P(i4);
            long j4 = iP & 1048575;
            switch (O(iP)) {
                case 0:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var = r0.f6130c;
                        if (Double.doubleToLongBits(q0Var.e(j4, abstractC0401u)) != Double.doubleToLongBits(q0Var.e(j4, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 1:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var2 = r0.f6130c;
                        if (Float.floatToIntBits(q0Var2.f(j4, abstractC0401u)) != Float.floatToIntBits(q0Var2.f(j4, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 2:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var3 = r0.f6130c;
                        if (q0Var3.h(j4, abstractC0401u) != q0Var3.h(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 3:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var4 = r0.f6130c;
                        if (q0Var4.h(j4, abstractC0401u) != q0Var4.h(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 4:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var5 = r0.f6130c;
                        if (q0Var5.g(j4, abstractC0401u) != q0Var5.g(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 5:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var6 = r0.f6130c;
                        if (q0Var6.h(j4, abstractC0401u) != q0Var6.h(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 6:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var7 = r0.f6130c;
                        if (q0Var7.g(j4, abstractC0401u) != q0Var7.g(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 7:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var8 = r0.f6130c;
                        if (q0Var8.c(j4, abstractC0401u) != q0Var8.c(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 8:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var9 = r0.f6130c;
                        if (!Z.C(q0Var9.i(j4, abstractC0401u), q0Var9.i(j4, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 9:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var10 = r0.f6130c;
                        if (!Z.C(q0Var10.i(j4, abstractC0401u), q0Var10.i(j4, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 10:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var11 = r0.f6130c;
                        if (!Z.C(q0Var11.i(j4, abstractC0401u), q0Var11.i(j4, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 11:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var12 = r0.f6130c;
                        if (q0Var12.g(j4, abstractC0401u) != q0Var12.g(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 12:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var13 = r0.f6130c;
                        if (q0Var13.g(j4, abstractC0401u) != q0Var13.g(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 13:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var14 = r0.f6130c;
                        if (q0Var14.g(j4, abstractC0401u) != q0Var14.g(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 14:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var15 = r0.f6130c;
                        if (q0Var15.h(j4, abstractC0401u) != q0Var15.h(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 15:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var16 = r0.f6130c;
                        if (q0Var16.g(j4, abstractC0401u) != q0Var16.g(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 16:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var17 = r0.f6130c;
                        if (q0Var17.h(j4, abstractC0401u) != q0Var17.h(j4, obj)) {
                            zC = false;
                        }
                    }
                    break;
                case 17:
                    if (!j(abstractC0401u, obj, i4)) {
                        zC = false;
                    } else {
                        q0 q0Var18 = r0.f6130c;
                        if (!Z.C(q0Var18.i(j4, abstractC0401u), q0Var18.i(j4, obj))) {
                            zC = false;
                        }
                    }
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                case 37:
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                case 40:
                case 41:
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                case 43:
                case 44:
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    q0 q0Var19 = r0.f6130c;
                    zC = Z.C(q0Var19.i(j4, abstractC0401u), q0Var19.i(j4, obj));
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    q0 q0Var20 = r0.f6130c;
                    zC = Z.C(q0Var20.i(j4, abstractC0401u), q0Var20.i(j4, obj));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                case 68:
                    long j5 = iArr[i4 + 2] & 1048575;
                    q0 q0Var21 = r0.f6130c;
                    if (q0Var21.g(j5, abstractC0401u) != q0Var21.g(j5, obj) || !Z.C(q0Var21.i(j4, abstractC0401u), q0Var21.i(j4, obj))) {
                        zC = false;
                    }
                    break;
            }
            if (!zC) {
                return false;
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8 A[LOOP:2: B:59:0x00e7->B:64:0x00f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x011d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean f(Object obj) {
        List list;
        Y yN;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean zQ = true;
            if (i6 >= this.f6022i) {
                return true;
            }
            int i8 = this.f6021h[i6];
            int[] iArr = this.f6014a;
            int i9 = iArr[i8];
            int iP = P(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i7 = f6013p.getInt(obj, i11);
                }
                i5 = i11;
            }
            if ((268435456 & iP) != 0) {
                if (!(i5 == 1048575 ? q(i8, obj) : (i7 & i12) != 0)) {
                    return false;
                }
            }
            int iO = O(iP);
            if (iO == 9 || iO == 17) {
                if (i5 == 1048575) {
                    zQ = q(i8, obj);
                } else if ((i12 & i7) == 0) {
                    zQ = false;
                }
                if (zQ) {
                    if (!n(i8).f(r0.f6130c.i(iP & 1048575, obj))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iO == 27) {
                list = (List) r0.f6130c.i(iP & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    yN = n(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!yN.f(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iO == 60 || iO == 68) {
                if (s(i9, i8, obj)) {
                    if (!n(i8).f(r0.f6130c.i(iP & 1048575, obj))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iO == 49) {
                list = (List) r0.f6130c.i(iP & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    yN = n(i8);
                    while (i4 < list.size()) {
                        if (!yN.f(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iO != 50) {
                continue;
            } else {
                Object objI = r0.f6130c.i(iP & 1048575, obj);
                this.f6027n.getClass();
                J j4 = (J) objI;
                if (!j4.isEmpty() && ((I) m(i8)).f6006a.f6004b.f6157d == A0.MESSAGE) {
                    Y yA = null;
                    for (Object obj2 : j4.values()) {
                        if (yA == null) {
                            yA = V.f6033c.a(obj2.getClass());
                        }
                        if (!yA.f(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i6++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final void g(Object obj, C0031o c0031o, C0394m c0394m) {
        c0394m.getClass();
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        j0 j0Var = this.f6026m;
        int[] iArr = this.f6021h;
        int i4 = this.f6023j;
        int i5 = this.f6022i;
        i0 i0VarA = null;
        while (true) {
            try {
                int iC = c0031o.c();
                int iE = E(iC);
                if (iE >= 0) {
                    int iP = P(iE);
                    try {
                        int iO = O(iP);
                        AbstractC0391j abstractC0391j = (AbstractC0391j) c0031o.f517e;
                        E e4 = this.f6025l;
                        switch (iO) {
                            case 0:
                                long jB = B(iP);
                                c0031o.A(1);
                                r0.f6130c.m(obj, jB, abstractC0391j.h());
                                K(iE, obj);
                                continue;
                            case 1:
                                long jB2 = B(iP);
                                c0031o.A(5);
                                r0.f6130c.n(obj, jB2, abstractC0391j.l());
                                K(iE, obj);
                                continue;
                            case 2:
                                long jB3 = B(iP);
                                c0031o.A(0);
                                r0.r(obj, jB3, abstractC0391j.n());
                                K(iE, obj);
                                continue;
                            case 3:
                                long jB4 = B(iP);
                                c0031o.A(0);
                                r0.r(obj, jB4, abstractC0391j.w());
                                K(iE, obj);
                                continue;
                            case 4:
                                long jB5 = B(iP);
                                c0031o.A(0);
                                r0.q(abstractC0391j.m(), jB5, obj);
                                K(iE, obj);
                                continue;
                            case 5:
                                long jB6 = B(iP);
                                c0031o.A(1);
                                r0.r(obj, jB6, abstractC0391j.k());
                                K(iE, obj);
                                continue;
                            case 6:
                                long jB7 = B(iP);
                                c0031o.A(5);
                                r0.q(abstractC0391j.j(), jB7, obj);
                                K(iE, obj);
                                continue;
                            case 7:
                                long jB8 = B(iP);
                                c0031o.A(0);
                                r0.f6130c.k(obj, jB8, abstractC0391j.f());
                                K(iE, obj);
                                continue;
                            case 8:
                                H(obj, iP, c0031o);
                                K(iE, obj);
                                continue;
                            case 9:
                                AbstractC0381a abstractC0381a = (AbstractC0381a) x(iE, obj);
                                Y yN = n(iE);
                                c0031o.A(2);
                                c0031o.g(abstractC0381a, yN, c0394m);
                                M(obj, iE, abstractC0381a);
                                continue;
                            case 10:
                                r0.s(B(iP), obj, c0031o.i());
                                K(iE, obj);
                                continue;
                            case 11:
                                long jB9 = B(iP);
                                c0031o.A(0);
                                r0.q(abstractC0391j.v(), jB9, obj);
                                K(iE, obj);
                                continue;
                            case 12:
                                c0031o.A(0);
                                int i6 = abstractC0391j.i();
                                l(iE);
                                r0.q(i6, B(iP), obj);
                                K(iE, obj);
                                continue;
                            case 13:
                                long jB10 = B(iP);
                                c0031o.A(5);
                                r0.q(abstractC0391j.o(), jB10, obj);
                                K(iE, obj);
                                continue;
                            case 14:
                                long jB11 = B(iP);
                                c0031o.A(1);
                                r0.r(obj, jB11, abstractC0391j.p());
                                K(iE, obj);
                                continue;
                            case 15:
                                long jB12 = B(iP);
                                c0031o.A(0);
                                r0.q(abstractC0391j.q(), jB12, obj);
                                K(iE, obj);
                                continue;
                            case 16:
                                long jB13 = B(iP);
                                c0031o.A(0);
                                r0.r(obj, jB13, abstractC0391j.r());
                                K(iE, obj);
                                continue;
                            case 17:
                                AbstractC0381a abstractC0381a2 = (AbstractC0381a) x(iE, obj);
                                Y yN2 = n(iE);
                                c0031o.A(3);
                                c0031o.f(abstractC0381a2, yN2, c0394m);
                                M(obj, iE, abstractC0381a2);
                                continue;
                            case 18:
                                c0031o.k(e4.c(B(iP), obj));
                                continue;
                            case 19:
                                c0031o.p(e4.c(B(iP), obj));
                                continue;
                            case 20:
                                c0031o.r(e4.c(B(iP), obj));
                                continue;
                            case 21:
                                c0031o.y(e4.c(B(iP), obj));
                                continue;
                            case 22:
                                c0031o.q(e4.c(B(iP), obj));
                                continue;
                            case 23:
                                c0031o.o(e4.c(B(iP), obj));
                                continue;
                            case 24:
                                c0031o.n(e4.c(B(iP), obj));
                                continue;
                            case 25:
                                c0031o.h(e4.c(B(iP), obj));
                                continue;
                            case 26:
                                I(obj, iP, c0031o);
                                continue;
                            case 27:
                                G(obj, iP, c0031o, n(iE), c0394m);
                                continue;
                            case 28:
                                c0031o.j(e4.c(B(iP), obj));
                                continue;
                            case 29:
                                c0031o.x(e4.c(B(iP), obj));
                                continue;
                            case 30:
                                List listC = e4.c(B(iP), obj);
                                c0031o.l(listC);
                                l(iE);
                                Z.z(obj, iC, listC, i0VarA, j0Var);
                                continue;
                            case 31:
                                c0031o.s(e4.c(B(iP), obj));
                                continue;
                            case 32:
                                c0031o.t(e4.c(B(iP), obj));
                                continue;
                            case 33:
                                c0031o.u(e4.c(B(iP), obj));
                                continue;
                            case 34:
                                c0031o.v(e4.c(B(iP), obj));
                                continue;
                            case 35:
                                c0031o.k(e4.c(B(iP), obj));
                                continue;
                            case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                                c0031o.p(e4.c(B(iP), obj));
                                continue;
                            case 37:
                                c0031o.r(e4.c(B(iP), obj));
                                continue;
                            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                                c0031o.y(e4.c(B(iP), obj));
                                continue;
                            case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                                c0031o.q(e4.c(B(iP), obj));
                                continue;
                            case 40:
                                c0031o.o(e4.c(B(iP), obj));
                                continue;
                            case 41:
                                c0031o.n(e4.c(B(iP), obj));
                                continue;
                            case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                                c0031o.h(e4.c(B(iP), obj));
                                continue;
                            case 43:
                                c0031o.x(e4.c(B(iP), obj));
                                continue;
                            case 44:
                                List listC2 = e4.c(B(iP), obj);
                                c0031o.l(listC2);
                                l(iE);
                                Z.z(obj, iC, listC2, i0VarA, j0Var);
                                continue;
                            case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                                c0031o.s(e4.c(B(iP), obj));
                                continue;
                            case 46:
                                c0031o.t(e4.c(B(iP), obj));
                                continue;
                            case 47:
                                c0031o.u(e4.c(B(iP), obj));
                                continue;
                            case 48:
                                c0031o.v(e4.c(B(iP), obj));
                                continue;
                            case 49:
                                F(obj, B(iP), c0031o, n(iE), c0394m);
                                continue;
                            case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                                u(obj, iE, m(iE), c0394m, c0031o);
                                continue;
                            case 51:
                                long jB14 = B(iP);
                                c0031o.A(1);
                                r0.s(jB14, obj, Double.valueOf(abstractC0391j.h()));
                                L(iC, iE, obj);
                                continue;
                            case 52:
                                long jB15 = B(iP);
                                c0031o.A(5);
                                r0.s(jB15, obj, Float.valueOf(abstractC0391j.l()));
                                L(iC, iE, obj);
                                continue;
                            case 53:
                                long jB16 = B(iP);
                                c0031o.A(0);
                                r0.s(jB16, obj, Long.valueOf(abstractC0391j.n()));
                                L(iC, iE, obj);
                                continue;
                            case 54:
                                long jB17 = B(iP);
                                c0031o.A(0);
                                r0.s(jB17, obj, Long.valueOf(abstractC0391j.w()));
                                L(iC, iE, obj);
                                continue;
                            case 55:
                                long jB18 = B(iP);
                                c0031o.A(0);
                                r0.s(jB18, obj, Integer.valueOf(abstractC0391j.m()));
                                L(iC, iE, obj);
                                continue;
                            case 56:
                                long jB19 = B(iP);
                                c0031o.A(1);
                                r0.s(jB19, obj, Long.valueOf(abstractC0391j.k()));
                                L(iC, iE, obj);
                                continue;
                            case 57:
                                long jB20 = B(iP);
                                c0031o.A(5);
                                r0.s(jB20, obj, Integer.valueOf(abstractC0391j.j()));
                                L(iC, iE, obj);
                                continue;
                            case 58:
                                long jB21 = B(iP);
                                c0031o.A(0);
                                r0.s(jB21, obj, Boolean.valueOf(abstractC0391j.f()));
                                L(iC, iE, obj);
                                continue;
                            case 59:
                                H(obj, iP, c0031o);
                                L(iC, iE, obj);
                                continue;
                            case 60:
                                AbstractC0381a abstractC0381a3 = (AbstractC0381a) y(iC, iE, obj);
                                Y yN3 = n(iE);
                                c0031o.A(2);
                                c0031o.g(abstractC0381a3, yN3, c0394m);
                                N(obj, iC, iE, abstractC0381a3);
                                continue;
                            case 61:
                                r0.s(B(iP), obj, c0031o.i());
                                L(iC, iE, obj);
                                continue;
                            case 62:
                                long jB22 = B(iP);
                                c0031o.A(0);
                                r0.s(jB22, obj, Integer.valueOf(abstractC0391j.v()));
                                L(iC, iE, obj);
                                continue;
                            case 63:
                                c0031o.A(0);
                                int i7 = abstractC0391j.i();
                                l(iE);
                                r0.s(B(iP), obj, Integer.valueOf(i7));
                                L(iC, iE, obj);
                                continue;
                            case 64:
                                long jB23 = B(iP);
                                c0031o.A(5);
                                r0.s(jB23, obj, Integer.valueOf(abstractC0391j.o()));
                                L(iC, iE, obj);
                                continue;
                            case 65:
                                long jB24 = B(iP);
                                c0031o.A(1);
                                r0.s(jB24, obj, Long.valueOf(abstractC0391j.p()));
                                L(iC, iE, obj);
                                continue;
                            case 66:
                                long jB25 = B(iP);
                                c0031o.A(0);
                                r0.s(jB25, obj, Integer.valueOf(abstractC0391j.q()));
                                L(iC, iE, obj);
                                continue;
                            case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                                long jB26 = B(iP);
                                c0031o.A(0);
                                r0.s(jB26, obj, Long.valueOf(abstractC0391j.r()));
                                L(iC, iE, obj);
                                continue;
                            case 68:
                                AbstractC0381a abstractC0381a4 = (AbstractC0381a) y(iC, iE, obj);
                                Y yN4 = n(iE);
                                c0031o.A(3);
                                c0031o.f(abstractC0381a4, yN4, c0394m);
                                N(obj, iC, iE, abstractC0381a4);
                                continue;
                            default:
                                if (i0VarA == null) {
                                    j0Var.getClass();
                                    i0VarA = j0.a(obj);
                                }
                                j0Var.getClass();
                                if (!j0.c(i0VarA, c0031o)) {
                                    while (i5 < i4) {
                                        k(obj, iArr[i5], i0VarA);
                                        i5++;
                                    }
                                    if (i0VarA == null) {
                                        return;
                                    }
                                }
                                break;
                        }
                    } catch (C0404x unused) {
                        j0Var.getClass();
                        if (i0VarA == null) {
                            i0VarA = j0.a(obj);
                        }
                        if (!j0.c(i0VarA, c0031o)) {
                            while (i5 < i4) {
                                k(obj, iArr[i5], i0VarA);
                                i5++;
                            }
                            if (i0VarA == null) {
                                return;
                            }
                            ((AbstractC0401u) obj).unknownFields = i0VarA;
                        }
                    }
                } else if (iC == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        k(obj, iArr[i5], i0VarA);
                        i5++;
                    }
                    if (i0VarA == null) {
                        return;
                    } else {
                        j0Var.getClass();
                    }
                } else {
                    j0Var.getClass();
                    if (i0VarA == null) {
                        i0VarA = j0.a(obj);
                    }
                    if (!j0.c(i0VarA, c0031o)) {
                        while (i5 < i4) {
                            k(obj, iArr[i5], i0VarA);
                            i5++;
                        }
                        if (i0VarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i5 < i4) {
                    k(obj, iArr[i5], i0VarA);
                    i5++;
                }
                if (i0VarA != null) {
                    j0Var.getClass();
                    ((AbstractC0401u) obj).unknownFields = i0VarA;
                }
                throw th;
            }
        }
        ((AbstractC0401u) obj).unknownFields = i0VarA;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final int h(AbstractC0401u abstractC0401u) {
        return this.f6020g ? p(abstractC0401u) : o(abstractC0401u);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final AbstractC0401u i() {
        this.f6024k.getClass();
        return ((AbstractC0401u) this.f6018e).k();
    }

    public final boolean j(AbstractC0401u abstractC0401u, Object obj, int i4) {
        return q(i4, abstractC0401u) == q(i4, obj);
    }

    public final void k(Object obj, int i4, Object obj2) {
        int i5 = this.f6014a[i4];
        if (r0.f6130c.i(P(i4) & 1048575, obj) == null) {
            return;
        }
        l(i4);
    }

    public final void l(int i4) {
        if (this.f6015b[((i4 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Object m(int i4) {
        return this.f6015b[(i4 / 3) * 2];
    }

    public final Y n(int i4) {
        int i5 = (i4 / 3) * 2;
        Object[] objArr = this.f6015b;
        Y y3 = (Y) objArr[i5];
        if (y3 != null) {
            return y3;
        }
        Y yA = V.f6033c.a((Class) objArr[i5 + 1]);
        objArr[i5] = yA;
        return yA;
    }

    public final int o(AbstractC0401u abstractC0401u) {
        int i4;
        int iO;
        int iM;
        Unsafe unsafe = f6013p;
        int i5 = 0;
        int iA = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (true) {
            int[] iArr = this.f6014a;
            if (i5 >= iArr.length) {
                this.f6026m.getClass();
                return abstractC0401u.unknownFields.b() + iA;
            }
            int iP = P(i5);
            int i8 = iArr[i5];
            int iO2 = O(iP);
            if (iO2 <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & 1048575;
                i4 = 1 << (i9 >>> 20);
                if (i10 != i7) {
                    i6 = unsafe.getInt(abstractC0401u, i10);
                    i7 = i10;
                }
            } else {
                i4 = 0;
            }
            long j4 = iP & 1048575;
            switch (iO2) {
                case 0:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.o(i8);
                        iA += iO;
                    }
                    break;
                case 1:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.s(i8);
                        iA += iO;
                    }
                    break;
                case 2:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.w(i8, unsafe.getLong(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 3:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.G(i8, unsafe.getLong(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 4:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.u(i8, unsafe.getInt(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 5:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.r(i8);
                        iA += iO;
                    }
                    break;
                case 6:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.q(i8);
                        iA += iO;
                    }
                    break;
                case 7:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.l(i8);
                        iA += iO;
                    }
                    break;
                case 8:
                    if ((i4 & i6) != 0) {
                        Object object = unsafe.getObject(abstractC0401u, j4);
                        iM = object instanceof C0388g ? C0392k.m(i8, (C0388g) object) : C0392k.B(i8, (String) object);
                        iA = iM + iA;
                    }
                    break;
                case 9:
                    if ((i4 & i6) != 0) {
                        iO = Z.o(i8, unsafe.getObject(abstractC0401u, j4), n(i5));
                        iA += iO;
                    }
                    break;
                case 10:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.m(i8, (C0388g) unsafe.getObject(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 11:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.E(i8, unsafe.getInt(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 12:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.p(i8, unsafe.getInt(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 13:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.x(i8);
                        iA += iO;
                    }
                    break;
                case 14:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.y(i8);
                        iA += iO;
                    }
                    break;
                case 15:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.z(i8, unsafe.getInt(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 16:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.A(i8, unsafe.getLong(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 17:
                    if ((i4 & i6) != 0) {
                        iO = C0392k.t(i8, (AbstractC0381a) unsafe.getObject(abstractC0401u, j4), n(i5));
                        iA += iO;
                    }
                    break;
                case 18:
                    iO = Z.h(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 19:
                    iO = Z.f(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 20:
                    iO = Z.m(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 21:
                    iO = Z.x(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 22:
                    iO = Z.k(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 23:
                    iO = Z.h(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 24:
                    iO = Z.f(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 25:
                    iO = Z.a(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 26:
                    iO = Z.u(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 27:
                    iO = Z.p(i8, (List) unsafe.getObject(abstractC0401u, j4), n(i5));
                    iA += iO;
                    break;
                case 28:
                    iO = Z.c(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 29:
                    iO = Z.v(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 30:
                    iO = Z.d(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 31:
                    iO = Z.f(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 32:
                    iO = Z.h(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 33:
                    iO = Z.q(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 34:
                    iO = Z.s(i8, (List) unsafe.getObject(abstractC0401u, j4));
                    iA += iO;
                    break;
                case 35:
                    int i11 = Z.i((List) unsafe.getObject(abstractC0401u, j4));
                    if (i11 > 0) {
                        iA = B.j.a(i11, C0392k.D(i8), i11, iA);
                    }
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    int iG = Z.g((List) unsafe.getObject(abstractC0401u, j4));
                    if (iG > 0) {
                        iA = B.j.a(iG, C0392k.D(i8), iG, iA);
                    }
                    break;
                case 37:
                    int iN = Z.n((List) unsafe.getObject(abstractC0401u, j4));
                    if (iN > 0) {
                        iA = B.j.a(iN, C0392k.D(i8), iN, iA);
                    }
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    int iY = Z.y((List) unsafe.getObject(abstractC0401u, j4));
                    if (iY > 0) {
                        iA = B.j.a(iY, C0392k.D(i8), iY, iA);
                    }
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                    int iL = Z.l((List) unsafe.getObject(abstractC0401u, j4));
                    if (iL > 0) {
                        iA = B.j.a(iL, C0392k.D(i8), iL, iA);
                    }
                    break;
                case 40:
                    int i12 = Z.i((List) unsafe.getObject(abstractC0401u, j4));
                    if (i12 > 0) {
                        iA = B.j.a(i12, C0392k.D(i8), i12, iA);
                    }
                    break;
                case 41:
                    int iG2 = Z.g((List) unsafe.getObject(abstractC0401u, j4));
                    if (iG2 > 0) {
                        iA = B.j.a(iG2, C0392k.D(i8), iG2, iA);
                    }
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    int iB = Z.b((List) unsafe.getObject(abstractC0401u, j4));
                    if (iB > 0) {
                        iA = B.j.a(iB, C0392k.D(i8), iB, iA);
                    }
                    break;
                case 43:
                    int iW = Z.w((List) unsafe.getObject(abstractC0401u, j4));
                    if (iW > 0) {
                        iA = B.j.a(iW, C0392k.D(i8), iW, iA);
                    }
                    break;
                case 44:
                    int iE = Z.e((List) unsafe.getObject(abstractC0401u, j4));
                    if (iE > 0) {
                        iA = B.j.a(iE, C0392k.D(i8), iE, iA);
                    }
                    break;
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                    int iG3 = Z.g((List) unsafe.getObject(abstractC0401u, j4));
                    if (iG3 > 0) {
                        iA = B.j.a(iG3, C0392k.D(i8), iG3, iA);
                    }
                    break;
                case 46:
                    int i13 = Z.i((List) unsafe.getObject(abstractC0401u, j4));
                    if (i13 > 0) {
                        iA = B.j.a(i13, C0392k.D(i8), i13, iA);
                    }
                    break;
                case 47:
                    int iR = Z.r((List) unsafe.getObject(abstractC0401u, j4));
                    if (iR > 0) {
                        iA = B.j.a(iR, C0392k.D(i8), iR, iA);
                    }
                    break;
                case 48:
                    int iT = Z.t((List) unsafe.getObject(abstractC0401u, j4));
                    if (iT > 0) {
                        iA = B.j.a(iT, C0392k.D(i8), iT, iA);
                    }
                    break;
                case 49:
                    iO = Z.j(i8, (List) unsafe.getObject(abstractC0401u, j4), n(i5));
                    iA += iO;
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    Object object2 = unsafe.getObject(abstractC0401u, j4);
                    Object objM = m(i5);
                    this.f6027n.getClass();
                    iO = K.a(object2, i8, objM);
                    iA += iO;
                    break;
                case 51:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.o(i8);
                        iA += iO;
                    }
                    break;
                case 52:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.s(i8);
                        iA += iO;
                    }
                    break;
                case 53:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.w(i8, D(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case 54:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.G(i8, D(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case 55:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.u(i8, C(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case 56:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.r(i8);
                        iA += iO;
                    }
                    break;
                case 57:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.q(i8);
                        iA += iO;
                    }
                    break;
                case 58:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.l(i8);
                        iA += iO;
                    }
                    break;
                case 59:
                    if (s(i8, i5, abstractC0401u)) {
                        Object object3 = unsafe.getObject(abstractC0401u, j4);
                        iM = object3 instanceof C0388g ? C0392k.m(i8, (C0388g) object3) : C0392k.B(i8, (String) object3);
                        iA = iM + iA;
                    }
                    break;
                case 60:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = Z.o(i8, unsafe.getObject(abstractC0401u, j4), n(i5));
                        iA += iO;
                    }
                    break;
                case 61:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.m(i8, (C0388g) unsafe.getObject(abstractC0401u, j4));
                        iA += iO;
                    }
                    break;
                case 62:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.E(i8, C(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case 63:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.p(i8, C(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case 64:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.x(i8);
                        iA += iO;
                    }
                    break;
                case 65:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.y(i8);
                        iA += iO;
                    }
                    break;
                case 66:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.z(i8, C(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.A(i8, D(j4, abstractC0401u));
                        iA += iO;
                    }
                    break;
                case 68:
                    if (s(i8, i5, abstractC0401u)) {
                        iO = C0392k.t(i8, (AbstractC0381a) unsafe.getObject(abstractC0401u, j4), n(i5));
                        iA += iO;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    public final int p(AbstractC0401u abstractC0401u) {
        int iO;
        Unsafe unsafe = f6013p;
        int i4 = 0;
        int iA = 0;
        while (true) {
            int[] iArr = this.f6014a;
            if (i4 >= iArr.length) {
                this.f6026m.getClass();
                return abstractC0401u.unknownFields.b() + iA;
            }
            int iP = P(i4);
            int iO2 = O(iP);
            int i5 = iArr[i4];
            long j4 = iP & 1048575;
            if (iO2 >= EnumC0398q.f6120e.a() && iO2 <= EnumC0398q.f6121f.a()) {
                int i6 = iArr[i4 + 2];
            }
            switch (iO2) {
                case 0:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.o(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 1:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.s(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 2:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.w(i5, r0.k(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 3:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.G(i5, r0.k(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 4:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.u(i5, r0.j(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 5:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.r(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 6:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.q(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 7:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.l(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 8:
                    if (q(i4, abstractC0401u)) {
                        Object objL = r0.l(abstractC0401u, j4);
                        iO = !(objL instanceof C0388g) ? C0392k.B(i5, (String) objL) : C0392k.m(i5, (C0388g) objL);
                        break;
                    }
                    i4 += 3;
                    break;
                case 9:
                    if (q(i4, abstractC0401u)) {
                        iO = Z.o(i5, r0.l(abstractC0401u, j4), n(i4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 10:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.m(i5, (C0388g) r0.l(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 11:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.E(i5, r0.j(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 12:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.p(i5, r0.j(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 13:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.x(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 14:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.y(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 15:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.z(i5, r0.j(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 16:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.A(i5, r0.k(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 17:
                    if (q(i4, abstractC0401u)) {
                        iO = C0392k.t(i5, (AbstractC0381a) r0.l(abstractC0401u, j4), n(i4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 18:
                    iO = Z.h(i5, t(abstractC0401u, j4));
                    break;
                case 19:
                    iO = Z.f(i5, t(abstractC0401u, j4));
                    break;
                case 20:
                    iO = Z.m(i5, t(abstractC0401u, j4));
                    break;
                case 21:
                    iO = Z.x(i5, t(abstractC0401u, j4));
                    break;
                case 22:
                    iO = Z.k(i5, t(abstractC0401u, j4));
                    break;
                case 23:
                    iO = Z.h(i5, t(abstractC0401u, j4));
                    break;
                case 24:
                    iO = Z.f(i5, t(abstractC0401u, j4));
                    break;
                case 25:
                    iO = Z.a(i5, t(abstractC0401u, j4));
                    break;
                case 26:
                    iO = Z.u(i5, t(abstractC0401u, j4));
                    break;
                case 27:
                    iO = Z.p(i5, t(abstractC0401u, j4), n(i4));
                    break;
                case 28:
                    iO = Z.c(i5, t(abstractC0401u, j4));
                    break;
                case 29:
                    iO = Z.v(i5, t(abstractC0401u, j4));
                    break;
                case 30:
                    iO = Z.d(i5, t(abstractC0401u, j4));
                    break;
                case 31:
                    iO = Z.f(i5, t(abstractC0401u, j4));
                    break;
                case 32:
                    iO = Z.h(i5, t(abstractC0401u, j4));
                    break;
                case 33:
                    iO = Z.q(i5, t(abstractC0401u, j4));
                    break;
                case 34:
                    iO = Z.s(i5, t(abstractC0401u, j4));
                    break;
                case 35:
                    int i7 = Z.i((List) unsafe.getObject(abstractC0401u, j4));
                    if (i7 > 0) {
                        iA = B.j.a(i7, C0392k.D(i5), i7, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                    int iG = Z.g((List) unsafe.getObject(abstractC0401u, j4));
                    if (iG > 0) {
                        iA = B.j.a(iG, C0392k.D(i5), iG, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 37:
                    int iN = Z.n((List) unsafe.getObject(abstractC0401u, j4));
                    if (iN > 0) {
                        iA = B.j.a(iN, C0392k.D(i5), iN, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                    int iY = Z.y((List) unsafe.getObject(abstractC0401u, j4));
                    if (iY > 0) {
                        iA = B.j.a(iY, C0392k.D(i5), iY, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                    int iL = Z.l((List) unsafe.getObject(abstractC0401u, j4));
                    if (iL > 0) {
                        iA = B.j.a(iL, C0392k.D(i5), iL, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 40:
                    int i8 = Z.i((List) unsafe.getObject(abstractC0401u, j4));
                    if (i8 > 0) {
                        iA = B.j.a(i8, C0392k.D(i5), i8, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 41:
                    int iG2 = Z.g((List) unsafe.getObject(abstractC0401u, j4));
                    if (iG2 > 0) {
                        iA = B.j.a(iG2, C0392k.D(i5), iG2, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                    int iB = Z.b((List) unsafe.getObject(abstractC0401u, j4));
                    if (iB > 0) {
                        iA = B.j.a(iB, C0392k.D(i5), iB, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 43:
                    int iW = Z.w((List) unsafe.getObject(abstractC0401u, j4));
                    if (iW > 0) {
                        iA = B.j.a(iW, C0392k.D(i5), iW, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 44:
                    int iE = Z.e((List) unsafe.getObject(abstractC0401u, j4));
                    if (iE > 0) {
                        iA = B.j.a(iE, C0392k.D(i5), iE, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                    int iG3 = Z.g((List) unsafe.getObject(abstractC0401u, j4));
                    if (iG3 > 0) {
                        iA = B.j.a(iG3, C0392k.D(i5), iG3, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 46:
                    int i9 = Z.i((List) unsafe.getObject(abstractC0401u, j4));
                    if (i9 > 0) {
                        iA = B.j.a(i9, C0392k.D(i5), i9, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 47:
                    int iR = Z.r((List) unsafe.getObject(abstractC0401u, j4));
                    if (iR > 0) {
                        iA = B.j.a(iR, C0392k.D(i5), iR, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 48:
                    int iT = Z.t((List) unsafe.getObject(abstractC0401u, j4));
                    if (iT > 0) {
                        iA = B.j.a(iT, C0392k.D(i5), iT, iA);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    break;
                case 49:
                    iO = Z.j(i5, t(abstractC0401u, j4), n(i4));
                    break;
                case DefaultRenderersFactory.MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY /* 50 */:
                    Object objL2 = r0.l(abstractC0401u, j4);
                    Object objM = m(i4);
                    this.f6027n.getClass();
                    iO = K.a(objL2, i5, objM);
                    break;
                case 51:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.o(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 52:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.s(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 53:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.w(i5, D(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case 54:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.G(i5, D(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case 55:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.u(i5, C(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case 56:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.r(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 57:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.q(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 58:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.l(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 59:
                    if (s(i5, i4, abstractC0401u)) {
                        Object objL3 = r0.l(abstractC0401u, j4);
                        iO = !(objL3 instanceof C0388g) ? C0392k.B(i5, (String) objL3) : C0392k.m(i5, (C0388g) objL3);
                        break;
                    }
                    i4 += 3;
                    break;
                case 60:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = Z.o(i5, r0.l(abstractC0401u, j4), n(i4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 61:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.m(i5, (C0388g) r0.l(abstractC0401u, j4));
                        break;
                    }
                    i4 += 3;
                    break;
                case 62:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.E(i5, C(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case 63:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.p(i5, C(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case 64:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.x(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 65:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.y(i5);
                        break;
                    }
                    i4 += 3;
                    break;
                case 66:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.z(i5, C(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.A(i5, D(j4, abstractC0401u));
                        break;
                    }
                    i4 += 3;
                    break;
                case 68:
                    if (s(i5, i4, abstractC0401u)) {
                        iO = C0392k.t(i5, (AbstractC0381a) r0.l(abstractC0401u, j4), n(i4));
                        break;
                    }
                    i4 += 3;
                    break;
                default:
                    continue;
                    i4 += 3;
                    break;
            }
            iA = iO + iA;
            i4 += 3;
        }
    }

    public final boolean q(int i4, Object obj) {
        int i5 = this.f6014a[i4 + 2];
        long j4 = i5 & 1048575;
        if (j4 != 1048575) {
            return ((1 << (i5 >>> 20)) & r0.f6130c.g(j4, obj)) != 0;
        }
        int iP = P(i4);
        long j5 = iP & 1048575;
        switch (O(iP)) {
            case 0:
                return Double.doubleToRawLongBits(r0.f6130c.e(j5, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(r0.f6130c.f(j5, obj)) != 0;
            case 2:
                return r0.f6130c.h(j5, obj) != 0;
            case 3:
                return r0.f6130c.h(j5, obj) != 0;
            case 4:
                return r0.f6130c.g(j5, obj) != 0;
            case 5:
                return r0.f6130c.h(j5, obj) != 0;
            case 6:
                return r0.f6130c.g(j5, obj) != 0;
            case 7:
                return r0.f6130c.c(j5, obj);
            case 8:
                Object objI = r0.f6130c.i(j5, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof C0388g) {
                    return !C0388g.f6072f.equals(objI);
                }
                throw new IllegalArgumentException();
            case 9:
                return r0.f6130c.i(j5, obj) != null;
            case 10:
                return !C0388g.f6072f.equals(r0.f6130c.i(j5, obj));
            case 11:
                return r0.f6130c.g(j5, obj) != 0;
            case 12:
                return r0.f6130c.g(j5, obj) != 0;
            case 13:
                return r0.f6130c.g(j5, obj) != 0;
            case 14:
                return r0.f6130c.h(j5, obj) != 0;
            case 15:
                return r0.f6130c.g(j5, obj) != 0;
            case 16:
                return r0.f6130c.h(j5, obj) != 0;
            case 17:
                return r0.f6130c.i(j5, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean s(int i4, int i5, Object obj) {
        return r0.f6130c.g((long) (this.f6014a[i5 + 2] & 1048575), obj) == i4;
    }

    public final void u(Object obj, int i4, Object obj2, C0394m c0394m, C0031o c0031o) throws C0404x {
        long jP = P(i4) & 1048575;
        Object objI = r0.f6130c.i(jP, obj);
        K k4 = this.f6027n;
        if (objI == null) {
            k4.getClass();
            objI = J.f6007e.b();
            r0.s(jP, obj, objI);
        } else {
            k4.getClass();
            if (!((J) objI).f6008d) {
                J jB = J.f6007e.b();
                K.b(jB, objI);
                r0.s(jP, obj, jB);
                objI = jB;
            }
        }
        k4.getClass();
        J j4 = (J) objI;
        H h4 = ((I) obj2).f6006a;
        c0031o.A(2);
        AbstractC0391j abstractC0391j = (AbstractC0391j) c0031o.f517e;
        int iE = abstractC0391j.e(abstractC0391j.v());
        Object objM = "";
        p039k1.i iVar = h4.f6005c;
        Object objM2 = iVar;
        while (true) {
            try {
                int iC = c0031o.c();
                if (iC == Integer.MAX_VALUE || abstractC0391j.c()) {
                    break;
                }
                if (iC == 1) {
                    objM = c0031o.m(h4.f6003a, null, null);
                } else if (iC != 2) {
                    try {
                        if (!c0031o.B()) {
                            throw new C0405y("Unable to parse map entry.");
                        }
                    } catch (C0404x unused) {
                        if (!c0031o.B()) {
                            throw new C0405y("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM2 = c0031o.m(h4.f6004b, iVar.getClass(), c0394m);
                }
            } catch (Throwable th) {
                abstractC0391j.d(iE);
                throw th;
            }
        }
        j4.put(objM, objM2);
        abstractC0391j.d(iE);
    }

    public final void v(Object obj, int i4, Object obj2) {
        if (q(i4, obj2)) {
            long jP = P(i4) & 1048575;
            Unsafe unsafe = f6013p;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f6014a[i4] + " is present but null: " + obj2);
            }
            Y yN = n(i4);
            if (!q(i4, obj)) {
                if (r(object)) {
                    AbstractC0401u abstractC0401uI = yN.i();
                    yN.a(abstractC0401uI, object);
                    unsafe.putObject(obj, jP, abstractC0401uI);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                K(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!r(object2)) {
                AbstractC0401u abstractC0401uI2 = yN.i();
                yN.a(abstractC0401uI2, object2);
                unsafe.putObject(obj, jP, abstractC0401uI2);
                object2 = abstractC0401uI2;
            }
            yN.a(object2, object);
        }
    }

    public final void w(Object obj, int i4, Object obj2) {
        int[] iArr = this.f6014a;
        int i5 = iArr[i4];
        if (s(i5, i4, obj2)) {
            long jP = P(i4) & 1048575;
            Unsafe unsafe = f6013p;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2);
            }
            Y yN = n(i4);
            if (!s(i5, i4, obj)) {
                if (r(object)) {
                    AbstractC0401u abstractC0401uI = yN.i();
                    yN.a(abstractC0401uI, object);
                    unsafe.putObject(obj, jP, abstractC0401uI);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                L(i5, i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!r(object2)) {
                AbstractC0401u abstractC0401uI2 = yN.i();
                yN.a(abstractC0401uI2, object2);
                unsafe.putObject(obj, jP, abstractC0401uI2);
                object2 = abstractC0401uI2;
            }
            yN.a(object2, object);
        }
    }

    public final Object x(int i4, Object obj) {
        Y yN = n(i4);
        long jP = P(i4) & 1048575;
        if (!q(i4, obj)) {
            return yN.i();
        }
        Object object = f6013p.getObject(obj, jP);
        if (r(object)) {
            return object;
        }
        AbstractC0401u abstractC0401uI = yN.i();
        if (object != null) {
            yN.a(abstractC0401uI, object);
        }
        return abstractC0401uI;
    }

    public final Object y(int i4, int i5, Object obj) {
        Y yN = n(i5);
        if (!s(i4, i5, obj)) {
            return yN.i();
        }
        Object object = f6013p.getObject(obj, P(i5) & 1048575);
        if (r(object)) {
            return object;
        }
        AbstractC0401u abstractC0401uI = yN.i();
        if (object != null) {
            yN.a(abstractC0401uI, object);
        }
        return abstractC0401uI;
    }
}
