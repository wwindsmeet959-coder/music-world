package p041l;

import E2.l;
import java.util.ConcurrentModificationException;
import p045m.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8761a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f8762b = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f8763c = new Object();

    public static final void a(C0631f c0631f, int i4) {
        l.e("<this>", c0631f);
        c0631f.f8744d = new int[i4];
        c0631f.f8745e = new Object[i4];
    }

    public static final int b(C0631f c0631f, Object obj, int i4) {
        l.e("<this>", c0631f);
        int i5 = c0631f.f8746f;
        if (i5 == 0) {
            return -1;
        }
        try {
            int iA = a.a(c0631f.f8746f, i4, c0631f.f8744d);
            if (iA < 0 || l.a(obj, c0631f.f8745e[iA])) {
                return iA;
            }
            int i6 = iA + 1;
            while (i6 < i5 && c0631f.f8744d[i6] == i4) {
                if (l.a(obj, c0631f.f8745e[i6])) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = iA - 1; i7 >= 0 && c0631f.f8744d[i7] == i4; i7--) {
                if (l.a(obj, c0631f.f8745e[i7])) {
                    return i7;
                }
            }
            return ~i6;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
