package J;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class W0 implements Iterable, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F0 f1977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0103d f1979f;

    public W0(F0 f4, int i4, N n4, C0103d c0103d) {
        this.f1977d = f4;
        this.f1978e = i4;
        this.f1979f = c0103d;
        n4.getClass();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new M(this.f1977d, this.f1978e, null, this.f1979f);
    }
}
