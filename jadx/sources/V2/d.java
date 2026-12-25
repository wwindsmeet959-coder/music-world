package V2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f5096a;

    static {
        try {
            Iterator it = Arrays.asList(new R2.b()).iterator();
            E2.l.e("<this>", it);
            f5096a = M2.l.h0(new M2.a(new M2.g(1, it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
