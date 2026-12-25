package U1;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static String a(int i4) {
        if (i4 == 0) {
            return "None";
        }
        if (i4 == 1) {
            return "Light";
        }
        if (i4 == 2) {
            return "Moderate";
        }
        if (i4 == 3) {
            return "Severe";
        }
        if (i4 != 4) {
            return i4 != 5 ? "Shutdown" : "Emergency";
        }
        return "Critical";
    }
}
