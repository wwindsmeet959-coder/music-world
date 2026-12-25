package Z1;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class H extends J {
    public static J g(int i4) {
        if (i4 < 0) {
            return J.f5425b;
        }
        return i4 > 0 ? J.f5426c : J.f5424a;
    }

    @Override // Z1.J
    public final J a(int i4, int i5) {
        return g(Integer.compare(i4, i5));
    }

    @Override // Z1.J
    public final J b(long j4, long j5) {
        return g(Long.compare(j4, j5));
    }

    @Override // Z1.J
    public final J c(Object obj, Object obj2, Comparator comparator) {
        return g(comparator.compare(obj, obj2));
    }

    @Override // Z1.J
    public final J d(boolean z3, boolean z4) {
        return g(Boolean.compare(z3, z4));
    }

    @Override // Z1.J
    public final J e(boolean z3, boolean z4) {
        return g(Boolean.compare(z4, z3));
    }

    @Override // Z1.J
    public final int f() {
        return 0;
    }
}
