package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class K {
    /* JADX WARN: Code duplicated, block: B:44:0x012d  */
    /* JADX WARN: Code duplicated, block: B:49:0x013b  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0165  */
    /* JADX WARN: Code duplicated, block: B:55:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0179  */
    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    /* JADX WARN: Code duplicated, block: B:59:0x0189  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x019c  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135 A[SYNTHETIC] */
    public static int a(Object obj, int i4, Object obj2) {
        int iH;
        int iA;
        int iF;
        int i5;
        int iD;
        x0 x0Var;
        int iH2;
        int iA2;
        int iF2;
        J j4 = (J) obj;
        I i6 = (I) obj2;
        int iA3 = 0;
        if (!j4.isEmpty()) {
            for (Map.Entry entry : j4.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                i6.getClass();
                int iD2 = C0392k.D(i4);
                H h4 = i6.f6006a;
                int i7 = C0397p.f6117c;
                int iD3 = C0392k.D(1);
                w0 w0Var = z0.f6154g;
                v0 v0Var = h4.f6003a;
                if (v0Var == w0Var) {
                    iD3 *= 2;
                }
                switch (v0Var.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        iH = 8;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i8 = iH2 + iD + i5;
                                iA3 = B.j.a(i8, i8, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i9 = iH2 + iD + i5;
                                iA3 = B.j.a(i9, i9, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i10 = iH2 + iD + i5;
                                iA3 = B.j.a(i10, i10, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11 = iH2 + iD + i5;
                                iA3 = B.j.a(i11, i11, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i12 = iH2 + iD + i5;
                                iA3 = B.j.a(i12, i12, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i13 = iH2 + iD + i5;
                                iA3 = B.j.a(i13, i13, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i14 = iH2 + iD + i5;
                                iA3 = B.j.a(i14, i14, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i15 = iH2 + iD + i5;
                                iA3 = B.j.a(i15, i15, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i16 = iH2 + iD + i5;
                                iA3 = B.j.a(i16, i16, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i17 = iH2 + iD + i5;
                                iA3 = B.j.a(i17, i17, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i18 = iH2 + iD + i5;
                                iA3 = B.j.a(i18, i18, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i19 = iH2 + iD + i5;
                                iA3 = B.j.a(i19, i19, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i110 = iH2 + iD + i5;
                                iA3 = B.j.a(i110, i110, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111, i111, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i112 = iH2 + iD + i5;
                                iA3 = B.j.a(i112, i112, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i113 = iH2 + iD + i5;
                                iA3 = B.j.a(i113, i113, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue >> 31) ^ (iIntValue << 1));
                                int i114 = iH2 + iD + i5;
                                iA3 = B.j.a(i114, i114, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue >> 63) ^ (jLongValue << 1));
                                int i115 = iH2 + iD + i5;
                                iA3 = B.j.a(i115, i115, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        ((Float) key).getClass();
                        iH = 4;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i116 = iH2 + iD + i5;
                                iA3 = B.j.a(i116, i116, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i117 = iH2 + iD + i5;
                                iA3 = B.j.a(i117, i117, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i118 = iH2 + iD + i5;
                                iA3 = B.j.a(i118, i118, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i119 = iH2 + iD + i5;
                                iA3 = B.j.a(i119, i119, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1110, i1110, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111, i1111, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1112, i1112, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1113, i1113, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i1114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1114, i1114, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i1115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1115, i1115, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1116, i1116, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1117, i1117, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1118, i1118, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1119, i1119, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11110, i11110, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111, i11111, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                int i11112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11112, i11112, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue2 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                int i11113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11113, i11113, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iH = C0392k.H(((Long) key).longValue());
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i11114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11114, i11114, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i11115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11115, i11115, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11116, i11116, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11117, i11117, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11118, i11118, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11119, i11119, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111110, i111110, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111, i111111, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111112, i111112, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111113, i111113, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111114, i111114, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111115, i111115, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111116, i111116, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111117, i111117, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111118, i111118, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111119, i111119, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                int i1111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111110, i1111110, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue3 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                int i1111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111, i1111111, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iH = C0392k.H(((Long) key).longValue());
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i1111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111112, i1111112, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i1111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111113, i1111113, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i1111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111114, i1111114, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i1111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111115, i1111115, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111116, i1111116, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111117, i1111117, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111118, i1111118, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111119, i1111119, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i11111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111110, i11111110, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i11111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111, i11111111, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111112, i11111112, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111113, i11111113, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i11111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111114, i11111114, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111115, i11111115, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111116, i11111116, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111117, i11111117, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                int i11111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111118, i11111118, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue4 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                int i11111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111119, i11111119, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iH = C0392k.v(((Integer) key).intValue());
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111110, i111111110, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111, i111111111, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111112, i111111112, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111113, i111111113, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111114, i111111114, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111115, i111111115, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111116, i111111116, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111117, i111111117, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111118, i111111118, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111119, i111111119, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111110, i1111111110, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111, i1111111111, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111112, i1111111112, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111113, i1111111113, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111114, i1111111114, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111115, i1111111115, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                int i1111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111116, i1111111116, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue5 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                int i1111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111117, i1111111117, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                        ((Long) key).getClass();
                        iH = 8;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i1111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111118, i1111111118, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i1111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111119, i1111111119, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111110, i11111111110, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111, i11111111111, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111112, i11111111112, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111113, i11111111113, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111114, i11111111114, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111115, i11111111115, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i11111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111116, i11111111116, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i11111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111117, i11111111117, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111118, i11111111118, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111119, i11111111119, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111110, i111111111110, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111, i111111111111, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111112, i111111111112, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111113, i111111111113, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                int i111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111114, i111111111114, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue6 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                int i111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111115, i111111111115, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 6:
                        ((Integer) key).getClass();
                        iH = 4;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111116, i111111111116, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111117, i111111111117, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111118, i111111111118, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111119, i111111111119, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111110, i1111111111110, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111, i1111111111111, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111112, i1111111111112, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111113, i1111111111113, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i1111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111114, i1111111111114, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i1111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111115, i1111111111115, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111116, i1111111111116, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111117, i1111111111117, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111118, i1111111111118, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111119, i1111111111119, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111110, i11111111111110, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111, i11111111111111, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                int i11111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111112, i11111111111112, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue7 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                int i11111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111113, i11111111111113, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 7:
                        ((Boolean) key).getClass();
                        iH = 1;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i11111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111114, i11111111111114, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i11111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111115, i11111111111115, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111116, i11111111111116, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111117, i11111111111117, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111118, i11111111111118, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111119, i11111111111119, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111110, i111111111111110, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111, i111111111111111, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111112, i111111111111112, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111113, i111111111111113, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111114, i111111111111114, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111115, i111111111111115, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111116, i111111111111116, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111117, i111111111111117, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111118, i111111111111118, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111119, i111111111111119, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                int i1111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111110, i1111111111111110, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue8 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                int i1111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111, i1111111111111111, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 8:
                        iH = key instanceof C0388g ? C0392k.n((C0388g) key) : C0392k.C((String) key);
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i1111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111112, i1111111111111112, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i1111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111113, i1111111111111113, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i1111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111114, i1111111111111114, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i1111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111115, i1111111111111115, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111116, i1111111111111116, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111117, i1111111111111117, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111118, i1111111111111118, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111119, i1111111111111119, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i11111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111110, i11111111111111110, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i11111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111, i11111111111111111, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111112, i11111111111111112, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111113, i11111111111111113, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i11111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111114, i11111111111111114, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111115, i11111111111111115, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111116, i11111111111111116, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111117, i11111111111111117, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                int i11111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111118, i11111111111111118, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue9 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                int i11111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111119, i11111111111111119, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iH = ((AbstractC0401u) ((AbstractC0381a) key)).a(null);
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111110, i111111111111111110, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111, i111111111111111111, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111112, i111111111111111112, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111113, i111111111111111113, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111114, i111111111111111114, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111115, i111111111111111115, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111116, i111111111111111116, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111117, i111111111111111117, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111118, i111111111111111118, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111119, i111111111111111119, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111110, i1111111111111111110, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111, i1111111111111111111, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111112, i1111111111111111112, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111113, i1111111111111111113, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111114, i1111111111111111114, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111115, i1111111111111111115, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                int i1111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111116, i1111111111111111116, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue10 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                int i1111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111117, i1111111111111111117, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC0401u) ((AbstractC0381a) key)).a(null);
                        iF = C0392k.F(iA);
                        iH = iA + iF;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i1111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111118, i1111111111111111118, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i1111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111119, i1111111111111111119, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111110, i11111111111111111110, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111, i11111111111111111111, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111112, i11111111111111111112, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111113, i11111111111111111113, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111114, i11111111111111111114, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111115, i11111111111111111115, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i11111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111116, i11111111111111111116, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i11111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111117, i11111111111111111117, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111118, i11111111111111111118, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111119, i11111111111111111119, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111110, i111111111111111111110, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111, i111111111111111111111, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111112, i111111111111111111112, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111113, i111111111111111111113, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                int i111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111114, i111111111111111111114, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue11 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                int i111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111115, i111111111111111111115, iD2, iA3);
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
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111116, i111111111111111111116, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111117, i111111111111111111117, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111118, i111111111111111111118, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111119, i111111111111111111119, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111110, i1111111111111111111110, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111, i1111111111111111111111, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111112, i1111111111111111111112, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111113, i1111111111111111111113, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i1111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111114, i1111111111111111111114, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i1111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111115, i1111111111111111111115, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111116, i1111111111111111111116, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111117, i1111111111111111111117, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111118, i1111111111111111111118, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111119, i1111111111111111111119, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111110, i11111111111111111111110, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111, i11111111111111111111111, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                int i11111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111112, i11111111111111111111112, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue12 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                int i11111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111113, i11111111111111111111113, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iH = C0392k.F(((Integer) key).intValue());
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111114, i11111111111111111111114, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i11111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111115, i11111111111111111111115, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111116, i11111111111111111111116, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111117, i11111111111111111111117, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111118, i11111111111111111111118, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111119, i11111111111111111111119, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111110, i111111111111111111111110, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111, i111111111111111111111111, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111112, i111111111111111111111112, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111113, i111111111111111111111113, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111114, i111111111111111111111114, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111115, i111111111111111111111115, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111116, i111111111111111111111116, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111117, i111111111111111111111117, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111118, i111111111111111111111118, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111119, i111111111111111111111119, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                int i1111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111110, i1111111111111111111111110, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue13 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                int i1111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111, i1111111111111111111111111, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 13:
                        iH = C0392k.v(((Integer) key).intValue());
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i1111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111112, i1111111111111111111111112, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i1111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111113, i1111111111111111111111113, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i1111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111114, i1111111111111111111111114, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i1111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111115, i1111111111111111111111115, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111116, i1111111111111111111111116, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111117, i1111111111111111111111117, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111118, i1111111111111111111111118, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111119, i1111111111111111111111119, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i11111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111110, i11111111111111111111111110, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i11111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111, i11111111111111111111111111, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111112, i11111111111111111111111112, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111113, i11111111111111111111111113, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i11111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111114, i11111111111111111111111114, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111115, i11111111111111111111111115, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111116, i11111111111111111111111116, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111117, i11111111111111111111111117, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                int i11111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111118, i11111111111111111111111118, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue14 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                int i11111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111119, i11111111111111111111111119, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 14:
                        ((Integer) key).getClass();
                        iH = 4;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111110, i111111111111111111111111110, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111, i111111111111111111111111111, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111112, i111111111111111111111111112, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111113, i111111111111111111111111113, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111114, i111111111111111111111111114, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111115, i111111111111111111111111115, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111116, i111111111111111111111111116, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111117, i111111111111111111111111117, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111118, i111111111111111111111111118, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111119, i111111111111111111111111119, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111110, i1111111111111111111111111110, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111, i1111111111111111111111111111, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111112, i1111111111111111111111111112, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111113, i1111111111111111111111111113, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111114, i1111111111111111111111111114, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111115, i1111111111111111111111111115, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue15 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                int i1111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111116, i1111111111111111111111111116, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue15 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                int i1111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111117, i1111111111111111111111111117, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 15:
                        ((Long) key).getClass();
                        iH = 8;
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i1111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111118, i1111111111111111111111111118, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i1111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111119, i1111111111111111111111111119, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111110, i11111111111111111111111111110, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111, i11111111111111111111111111111, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111112, i11111111111111111111111111112, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111113, i11111111111111111111111111113, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111114, i11111111111111111111111111114, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i11111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111115, i11111111111111111111111111115, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i11111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111116, i11111111111111111111111111116, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i11111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111117, i11111111111111111111111111117, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i11111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111118, i11111111111111111111111111118, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i11111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111119, i11111111111111111111111111119, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111110, i111111111111111111111111111110, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111, i111111111111111111111111111111, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111112, i111111111111111111111111111112, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111113, i111111111111111111111111111113, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                int i111111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111114, i111111111111111111111111111114, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue16 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                                int i111111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111115, i111111111111111111111111111115, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue17 = ((Integer) key).intValue();
                        iH = C0392k.F((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i111111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111116, i111111111111111111111111111116, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111117, i111111111111111111111111111117, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111118, i111111111111111111111111111118, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i111111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111119, i111111111111111111111111111119, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111110, i1111111111111111111111111111110, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i1111111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111111, i1111111111111111111111111111111, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i1111111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111112, i1111111111111111111111111111112, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i1111111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111113, i1111111111111111111111111111113, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i1111111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111114, i1111111111111111111111111111114, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i1111111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111115, i1111111111111111111111111111115, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i1111111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111116, i1111111111111111111111111111116, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i1111111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111117, i1111111111111111111111111111117, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i1111111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111118, i1111111111111111111111111111118, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i1111111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111119, i1111111111111111111111111111119, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i11111111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111110, i11111111111111111111111111111110, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111111, i11111111111111111111111111111111, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue18 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                int i11111111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111112, i11111111111111111111111111111112, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue17 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                int i11111111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111113, i11111111111111111111111111111113, iD2, iA3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 17:
                        long jLongValue18 = ((Long) key).longValue();
                        iH = C0392k.H((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                        i5 = iH + iD3;
                        iD = C0392k.D(2);
                        x0Var = h4.f6004b;
                        if (x0Var == w0Var) {
                            iD *= 2;
                        }
                        switch (x0Var.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111114, i11111111111111111111111111111114, iD2, iA3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iH2 = 4;
                                int i11111111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111115, i11111111111111111111111111111115, iD2, iA3);
                                break;
                            case 2:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111116, i11111111111111111111111111111116, iD2, iA3);
                                break;
                            case 3:
                                iH2 = C0392k.H(((Long) value).longValue());
                                int i11111111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111117, i11111111111111111111111111111117, iD2, iA3);
                                break;
                            case 4:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i11111111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111118, i11111111111111111111111111111118, iD2, iA3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i11111111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i11111111111111111111111111111119, i11111111111111111111111111111119, iD2, iA3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111110, i111111111111111111111111111111110, iD2, iA3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iH2 = 1;
                                int i111111111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111111, i111111111111111111111111111111111, iD2, iA3);
                                break;
                            case 8:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iH2 = C0392k.C((String) value);
                                }
                                int i111111111111111111111111111111112 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111112, i111111111111111111111111111111112, iD2, iA3);
                                break;
                            case 9:
                                iH2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                int i111111111111111111111111111111113 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111113, i111111111111111111111111111111113, iD2, iA3);
                                break;
                            case 10:
                                iA2 = ((AbstractC0401u) ((AbstractC0381a) value)).a(null);
                                iF2 = C0392k.F(iA2);
                                iH2 = iF2 + iA2;
                                int i111111111111111111111111111111114 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111114, i111111111111111111111111111111114, iD2, iA3);
                                break;
                            case 11:
                                if (value instanceof C0388g) {
                                    iH2 = C0392k.n((C0388g) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iF2 = C0392k.F(iA2);
                                    iH2 = iF2 + iA2;
                                }
                                int i111111111111111111111111111111115 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111115, i111111111111111111111111111111115, iD2, iA3);
                                break;
                            case 12:
                                iH2 = C0392k.F(((Integer) value).intValue());
                                int i111111111111111111111111111111116 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111116, i111111111111111111111111111111116, iD2, iA3);
                                break;
                            case 13:
                                iH2 = C0392k.v(((Integer) value).intValue());
                                int i111111111111111111111111111111117 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111117, i111111111111111111111111111111117, iD2, iA3);
                                break;
                            case 14:
                                ((Integer) value).getClass();
                                iH2 = 4;
                                int i111111111111111111111111111111118 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111118, i111111111111111111111111111111118, iD2, iA3);
                                break;
                            case 15:
                                ((Long) value).getClass();
                                iH2 = 8;
                                int i111111111111111111111111111111119 = iH2 + iD + i5;
                                iA3 = B.j.a(i111111111111111111111111111111119, i111111111111111111111111111111119, iD2, iA3);
                                break;
                            case 16:
                                int iIntValue19 = ((Integer) value).intValue();
                                iH2 = C0392k.F((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                int i1111111111111111111111111111111110 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111111110, i1111111111111111111111111111111110, iD2, iA3);
                                break;
                            case 17:
                                long jLongValue19 = ((Long) value).longValue();
                                iH2 = C0392k.H((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                                int i1111111111111111111111111111111111 = iH2 + iD + i5;
                                iA3 = B.j.a(i1111111111111111111111111111111111, i1111111111111111111111111111111111, iD2, iA3);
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
        return iA3;
    }

    public static J b(Object obj, Object obj2) {
        J jB = (J) obj;
        J j4 = (J) obj2;
        if (!j4.isEmpty()) {
            if (!jB.f6008d) {
                jB = jB.b();
            }
            jB.a();
            if (!j4.isEmpty()) {
                jB.putAll(j4);
            }
        }
        return jB;
    }

    public static void c(Object obj) {
        ((J) obj).f6008d = false;
    }
}
