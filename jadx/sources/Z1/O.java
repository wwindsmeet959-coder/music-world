package Z1;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class O extends AbstractC0367q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f5433j;

    public O() {
        super(D.a(12));
        this.f5433j = 2;
        this.f5433j = 2;
    }

    @Override // Z1.AbstractC0367q, Z1.s0
    public final Collection a() {
        return (Set) super.a();
    }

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

    @Override // Z1.AbstractC0367q, Z1.s0
    public final Collection get(Object obj) {
        return (Set) super.get(obj);
    }

    @Override // Z1.AbstractC0367q
    public final Collection h() {
        return F.a(this.f5433j);
    }

    @Override // Z1.AbstractC0367q
    public final Collection j(Object obj, Collection collection) {
        return new C0366p(this, obj, (Set) collection);
    }

    public final Set k(Object obj) {
        return (Set) super.get(obj);
    }
}
