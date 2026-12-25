package p081v0;

/* JADX INFO: renamed from: v0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0868e extends AbstractC0862b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C0868e f11897c;

    @Override // p081v0.AbstractC0862b
    public final int[] a(int i4) {
        int length = c().length();
        if (length <= 0 || i4 >= length) {
            return null;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        while (i4 < length && c().charAt(i4) == '\n' && !f(i4)) {
            i4++;
        }
        if (i4 >= length) {
            return null;
        }
        int i5 = i4 + 1;
        while (i5 < length && !e(i5)) {
            i5++;
        }
        return b(i4, i5);
    }

    @Override // p081v0.AbstractC0862b
    public final int[] d(int i4) {
        int length = c().length();
        if (length <= 0 || i4 <= 0) {
            return null;
        }
        if (i4 > length) {
            i4 = length;
        }
        while (i4 > 0 && c().charAt(i4 - 1) == '\n' && !e(i4)) {
            i4--;
        }
        if (i4 <= 0) {
            return null;
        }
        int i5 = i4 - 1;
        while (i5 > 0 && !f(i5)) {
            i5--;
        }
        return b(i5, i4);
    }

    public final boolean e(int i4) {
        return i4 > 0 && c().charAt(i4 + (-1)) != '\n' && (i4 == c().length() || c().charAt(i4) == '\n');
    }

    public final boolean f(int i4) {
        return c().charAt(i4) != '\n' && (i4 == 0 || c().charAt(i4 - 1) == '\n');
    }
}
