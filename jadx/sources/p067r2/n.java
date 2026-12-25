package p067r2;

import E2.l;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public static int y(Iterable iterable, int i4) {
        l.e("<this>", iterable);
        return iterable instanceof Collection ? ((Collection) iterable).size() : i4;
    }
}
