package Z1;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends AbstractC0341c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final E0 f5402j = new E0(0, null, new Object[0]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Object f5403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object[] f5404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f5405i;

    public E0(int i4, Object obj, Object[] objArr) {
        this.f5403g = obj;
        this.f5404h = objArr;
        this.f5405i = i4;
    }

    public static E0 h(int i4, Object[] objArr, C0339b0 c0339b0) {
        if (i4 == 0) {
            return f5402j;
        }
        if (i4 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new E0(1, null, objArr);
        }
        android.support.v4.media.session.b.z(i4, objArr.length >> 1);
        Object objI = i(objArr, i4, AbstractC0353i0.m(i4), 0);
        if (objI instanceof Object[]) {
            Object[] objArr2 = (Object[]) objI;
            C0337a0 c0337a0 = (C0337a0) objArr2[2];
            if (c0339b0 == null) {
                throw c0337a0.a();
            }
            c0339b0.f5453c = c0337a0;
            Object obj = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objI = obj;
            i4 = iIntValue;
        }
        return new E0(i4, objI, objArr);
    }

    public static Object i(Object[] objArr, int i4, int i5, int i6) {
        C0337a0 c0337a0 = null;
        if (i4 == 1) {
            Objects.requireNonNull(objArr[i6]);
            Objects.requireNonNull(objArr[i6 ^ 1]);
            return null;
        }
        int i7 = i5 - 1;
        int i8 = -1;
        if (i5 <= 128) {
            byte[] bArr = new byte[i5];
            Arrays.fill(bArr, (byte) -1);
            int i9 = 0;
            for (int i10 = 0; i10 < i4; i10++) {
                int i11 = (i10 * 2) + i6;
                int i12 = (i9 * 2) + i6;
                Object obj = objArr[i11];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i11 ^ 1];
                Objects.requireNonNull(obj2);
                int iP = AbstractC0374y.p(obj.hashCode());
                while (true) {
                    int i13 = iP & i7;
                    int i14 = bArr[i13] & 255;
                    if (i14 == 255) {
                        bArr[i13] = (byte) i12;
                        if (i9 < i10) {
                            objArr[i12] = obj;
                            objArr[i12 ^ 1] = obj2;
                        }
                        i9++;
                        break;
                    }
                    if (obj.equals(objArr[i14])) {
                        int i15 = i14 ^ 1;
                        Object obj3 = objArr[i15];
                        Objects.requireNonNull(obj3);
                        c0337a0 = new C0337a0(obj, obj2, obj3);
                        objArr[i15] = obj2;
                        break;
                    }
                    iP = i13 + 1;
                }
            }
            return i9 == i4 ? bArr : new Object[]{bArr, Integer.valueOf(i9), c0337a0};
        }
        if (i5 <= 32768) {
            short[] sArr = new short[i5];
            Arrays.fill(sArr, (short) -1);
            int i16 = 0;
            for (int i17 = 0; i17 < i4; i17++) {
                int i18 = (i17 * 2) + i6;
                int i19 = (i16 * 2) + i6;
                Object obj4 = objArr[i18];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i18 ^ 1];
                Objects.requireNonNull(obj5);
                int iP2 = AbstractC0374y.p(obj4.hashCode());
                while (true) {
                    int i20 = iP2 & i7;
                    int i21 = sArr[i20] & 65535;
                    if (i21 == 65535) {
                        sArr[i20] = (short) i19;
                        if (i16 < i17) {
                            objArr[i19] = obj4;
                            objArr[i19 ^ 1] = obj5;
                        }
                        i16++;
                        break;
                    }
                    if (obj4.equals(objArr[i21])) {
                        int i22 = i21 ^ 1;
                        Object obj6 = objArr[i22];
                        Objects.requireNonNull(obj6);
                        c0337a0 = new C0337a0(obj4, obj5, obj6);
                        objArr[i22] = obj5;
                        break;
                    }
                    iP2 = i20 + 1;
                }
            }
            return i16 == i4 ? sArr : new Object[]{sArr, Integer.valueOf(i16), c0337a0};
        }
        int[] iArr = new int[i5];
        Arrays.fill(iArr, -1);
        int i23 = 0;
        int i24 = 0;
        while (i23 < i4) {
            int i25 = (i23 * 2) + i6;
            int i26 = (i24 * 2) + i6;
            Object obj7 = objArr[i25];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i25 ^ 1];
            Objects.requireNonNull(obj8);
            int iP3 = AbstractC0374y.p(obj7.hashCode());
            while (true) {
                int i27 = iP3 & i7;
                int i28 = iArr[i27];
                if (i28 == i8) {
                    iArr[i27] = i26;
                    if (i24 < i23) {
                        objArr[i26] = obj7;
                        objArr[i26 ^ 1] = obj8;
                    }
                    i24++;
                    break;
                }
                if (obj7.equals(objArr[i28])) {
                    int i29 = i28 ^ 1;
                    Object obj9 = objArr[i29];
                    Objects.requireNonNull(obj9);
                    c0337a0 = new C0337a0(obj7, obj8, obj9);
                    objArr[i29] = obj8;
                    break;
                }
                iP3 = i27 + 1;
                i8 = -1;
            }
            i23++;
            i8 = -1;
        }
        return i24 == i4 ? iArr : new Object[]{iArr, Integer.valueOf(i24), c0337a0};
    }

    public static Object j(Object obj, Object[] objArr, int i4, int i5, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i4 == 1) {
            Object obj3 = objArr[i5];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i5 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iP = AbstractC0374y.p(obj2.hashCode());
            while (true) {
                int i6 = iP & length;
                int i7 = bArr[i6] & 255;
                if (i7 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i7])) {
                    return objArr[i7 ^ 1];
                }
                iP = i6 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iP2 = AbstractC0374y.p(obj2.hashCode());
            while (true) {
                int i8 = iP2 & length2;
                int i9 = sArr[i8] & 65535;
                if (i9 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i9])) {
                    return objArr[i9 ^ 1];
                }
                iP2 = i8 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iP3 = AbstractC0374y.p(obj2.hashCode());
            while (true) {
                int i10 = iP3 & length3;
                int i11 = iArr[i10];
                if (i11 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i11])) {
                    return objArr[i11 ^ 1];
                }
                iP3 = i10 + 1;
            }
        }
    }

    @Override // Z1.AbstractC0341c0
    public final B0 c() {
        return new B0(this, this.f5404h, 0, this.f5405i);
    }

    @Override // Z1.AbstractC0341c0
    public final C0 d() {
        return new C0(this, new D0(this.f5404h, 0, this.f5405i));
    }

    @Override // Z1.AbstractC0341c0
    public final T e() {
        return new D0(this.f5404h, 1, this.f5405i);
    }

    @Override // Z1.AbstractC0341c0, java.util.Map
    public final Object get(Object obj) {
        Object objJ = j(this.f5403g, this.f5404h, this.f5405i, 0, obj);
        if (objJ == null) {
            return null;
        }
        return objJ;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f5405i;
    }
}
