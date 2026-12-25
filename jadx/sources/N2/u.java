package N2;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends t {
    public static Double k0(String str) {
        E2.l.e("<this>", str);
        try {
            if (n.f2645a.d(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
