package Z1;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: Z1.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0343d0 extends O0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0 f5464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5465e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public O0 f5466f = C0357k0.f5492g;

    public C0343d0(Z z3) {
        this.f5464d = z3.f5445h.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5466f.hasNext() || this.f5464d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f5466f.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f5464d.next();
            this.f5465e = entry.getKey();
            this.f5466f = ((T) entry.getValue()).iterator();
        }
        Object obj = this.f5465e;
        Objects.requireNonNull(obj);
        return new U(obj, this.f5466f.next());
    }
}
