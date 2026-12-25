package Z1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class G0 extends x0 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G0 f5419d = new G0();

    @Override // Z1.x0
    public final x0 a() {
        return w0.f5525d;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
