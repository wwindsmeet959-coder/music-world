package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f6060a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f6061b = new c0();

    public static String c(C0388g c0388g) {
        StringBuilder sb = new StringBuilder(c0388g.size());
        for (int i4 = 0; i4 < c0388g.size(); i4++) {
            byte bA = c0388g.a(i4);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static boolean d(byte b4) {
        return b4 > -65;
    }

    public abstract String a(byte[] bArr, int i4, int i5);

    public abstract int b(String str, byte[] bArr, int i4, int i5);

    public abstract int e(byte[] bArr, int i4, int i5);

    public abstract void f(byte[] bArr, int i4, int i5);
}
