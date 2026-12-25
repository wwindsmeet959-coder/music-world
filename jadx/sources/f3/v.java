package f3;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f7957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f7958b;

    static {
        String[] strArr = new String[93];
        for (int i4 = 0; i4 < 32; i4++) {
            strArr[i4] = "\\u" + b(i4 >> 12) + b(i4 >> 8) + b(i4 >> 4) + b(i4);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f7957a = strArr;
        byte[] bArr = new byte[93];
        for (int i5 = 0; i5 < 32; i5++) {
            bArr[i5] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f7958b = bArr;
    }

    public static final void a(StringBuilder sb, String str) {
        E2.l.e("value", str);
        sb.append('\"');
        int length = str.length();
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            String[] strArr = f7957a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                sb.append((CharSequence) str, i4, i5);
                sb.append(strArr[cCharAt]);
                i4 = i5 + 1;
            }
        }
        if (i4 != 0) {
            sb.append((CharSequence) str, i4, str.length());
        } else {
            sb.append(str);
        }
        sb.append('\"');
    }

    public static final char b(int i4) {
        int i5 = i4 & 15;
        return (char) (i5 < 10 ? i5 + 48 : i5 + 87);
    }
}
