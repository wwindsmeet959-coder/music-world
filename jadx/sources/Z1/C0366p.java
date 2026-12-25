package Z1;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: Z1.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0366p extends AbstractC0360m implements Set {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f5508i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0366p(O o4, Object obj, Set set) {
        super(o4, obj, set, null);
        this.f5508i = o4;
    }

    @Override // Z1.AbstractC0360m, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zN = AbstractC0374y.n((Set) this.f5498e, collection);
        if (zN) {
            int size2 = this.f5498e.size();
            this.f5508i.f5512i += size2 - size;
            h();
        }
        return zN;
    }
}
