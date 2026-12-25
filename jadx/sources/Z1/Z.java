package Z1;

import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z extends AbstractC0372w implements InterfaceC0363n0, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient E0 f5445h = E0.f5402j;

    @Override // Z1.s0
    public final Collection a() {
        Collection c0347f0 = this.f5519d;
        if (c0347f0 == null) {
            c0347f0 = new C0347f0(this);
            this.f5519d = c0347f0;
        }
        return (T) c0347f0;
    }

    @Override // Z1.AbstractC0370u
    public final boolean d(Object obj) {
        return obj != null && super.d(obj);
    }

    /* JADX DEBUG: Method merged with bridge method: get(Ljava/lang/Object;)Ljava/util/Collection; */
    /* JADX DEBUG: Method merged with bridge method: get(Ljava/lang/Object;)Ljava/util/List; */
    @Override // Z1.s0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Y get(Object obj) {
        Y y3 = (Y) this.f5445h.get(obj);
        if (y3 != null) {
            return y3;
        }
        W w3 = Y.f5444e;
        return z0.f5540h;
    }

    @Override // Z1.s0
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // Z1.AbstractC0370u, Z1.s0
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // Z1.s0
    public final int size() {
        return 0;
    }

    @Override // Z1.s0
    public final Collection values() {
        Collection c0349g0 = this.f5521f;
        if (c0349g0 == null) {
            c0349g0 = new C0349g0(this);
            this.f5521f = c0349g0;
        }
        return (T) c0349g0;
    }
}
