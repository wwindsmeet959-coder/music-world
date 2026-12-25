package p031i0;

import p009c0.AbstractC0514p;
import p009c0.C0510l;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8411a = 0;

    static {
        int i4 = C0518u.f7300i;
    }

    public static final boolean a(C0510l c0510l) {
        if (c0510l instanceof C0510l) {
            if (AbstractC0514p.o(c0510l.f7280c, 5) || AbstractC0514p.o(c0510l.f7280c, 3)) {
                return true;
            }
        } else if (c0510l == null) {
            return true;
        }
        return false;
    }
}
