package o3;

import u3.C0837k;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0837k f9616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f9617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f9618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f9619d;

    static {
        C0837k c0837k = C0837k.f11490g;
        f9616a = p078u1.c.g("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f9617b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f9618c = new String[64];
        String[] strArr = new String[256];
        for (int i4 = 0; i4 < 256; i4++) {
            String binaryString = Integer.toBinaryString(i4);
            E2.l.d("toBinaryString(it)", binaryString);
            String strReplace = i3.b.i("%8s", binaryString).replace(' ', '0');
            E2.l.d("replace(...)", strReplace);
            strArr[i4] = strReplace;
        }
        f9619d = strArr;
        String[] strArr2 = f9618c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i5 = iArr[0];
        strArr2[i5 | 8] = B.j.n(new StringBuilder(), strArr2[i5], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i6 = 0; i6 < 3; i6++) {
            int i7 = iArr2[i6];
            int i8 = iArr[0];
            String[] strArr3 = f9618c;
            int i9 = i8 | i7;
            strArr3[i9] = strArr3[i8] + '|' + strArr3[i7];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i8]);
            sb.append('|');
            strArr3[i9 | 8] = B.j.n(sb, strArr3[i7], "|PADDED");
        }
        int length = f9618c.length;
        for (int i10 = 0; i10 < length; i10++) {
            String[] strArr4 = f9618c;
            if (strArr4[i10] == null) {
                strArr4[i10] = f9619d[i10];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    public static String a(boolean z3, int i4, int i5, int i6, int i7) {
        String strQ0;
        String str;
        String[] strArr = f9617b;
        String strI = i6 < strArr.length ? strArr[i6] : i3.b.i("0x%02x", Integer.valueOf(i6));
        if (i7 == 0) {
            strQ0 = "";
        } else {
            String[] strArr2 = f9619d;
            if (i6 == 2 || i6 == 3) {
                strQ0 = strArr2[i7];
            } else if (i6 == 4 || i6 == 6) {
                strQ0 = i7 == 1 ? "ACK" : strArr2[i7];
            } else if (i6 == 7 || i6 == 8) {
                strQ0 = strArr2[i7];
            } else {
                String[] strArr3 = f9618c;
                if (i7 < strArr3.length) {
                    str = strArr3[i7];
                    E2.l.b(str);
                } else {
                    str = strArr2[i7];
                }
                if (i6 != 5 || (i7 & 4) == 0) {
                    strQ0 = (i6 != 0 || (i7 & 32) == 0) ? str : N2.v.q0(str, "PRIORITY", "COMPRESSED");
                } else {
                    strQ0 = N2.v.q0(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return i3.b.i("%s 0x%08x %5d %-13s %s", z3 ? "<<" : ">>", Integer.valueOf(i4), Integer.valueOf(i5), strI, strQ0);
    }
}
