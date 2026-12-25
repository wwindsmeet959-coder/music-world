package M2;

import java.util.Iterator;
import p057p.K;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterable, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2553e;

    public /* synthetic */ n(int i4, Object obj) {
        this.f2552d = i4;
        this.f2553e = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2552d) {
            case 0:
                return new N2.b((N2.c) this.f2553e);
            default:
                return new b(E2.l.g((Object[]) ((K) this.f2553e).f9781f));
        }
    }
}
