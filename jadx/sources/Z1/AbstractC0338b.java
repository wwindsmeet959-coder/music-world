package Z1;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: renamed from: Z1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0338b extends AbstractC0367q implements InterfaceC0363n0 {
    @Override // Z1.s0
    public final Map b() {
        Map map = this.f5522g;
        if (map != null) {
            return map;
        }
        Map mapG = g();
        this.f5522g = mapG;
        return mapG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // Z1.AbstractC0367q, Z1.s0
    public final Collection get(Object obj) {
        return (List) super.get(obj);
    }

    @Override // Z1.AbstractC0367q
    public final Collection j(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new C0354j(this, obj, list, null) : new C0364o(this, obj, list, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // Z1.AbstractC0367q, Z1.s0
    public final List get(Object obj) {
        return (List) super.get(obj);
    }
}
