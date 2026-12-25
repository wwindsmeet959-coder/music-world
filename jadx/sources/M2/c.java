package M2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2534b;

    public c(j jVar, int i4) {
        this.f2533a = jVar;
        this.f2534b = i4;
        if (i4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i4 + '.').toString());
    }

    @Override // M2.d
    public final j a(int i4) {
        int i5 = this.f2534b + i4;
        return i5 < 0 ? new c(this, i4) : new c(this.f2533a, i5);
    }

    @Override // M2.j
    public final Iterator iterator() {
        return new b(this);
    }
}
