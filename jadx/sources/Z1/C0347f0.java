package Z1;

import java.util.Map;

/* JADX INFO: renamed from: Z1.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0347f0 extends T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z f5477e;

    public C0347f0(Z z3) {
        this.f5477e = z3;
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f5477e.c(entry.getKey(), entry.getValue());
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        Z z3 = this.f5477e;
        z3.getClass();
        return new C0343d0(z3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        this.f5477e.getClass();
        return 0;
    }
}
