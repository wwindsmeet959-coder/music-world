package Z1;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends AbstractC0338b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient t0 f5523j;

    @Override // Z1.AbstractC0367q
    public final Map g() {
        Map map = this.f5511h;
        if (map instanceof NavigableMap) {
            return new C0350h(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new C0356k(this, (SortedMap) map) : new C0346f(this, map);
    }

    @Override // Z1.AbstractC0367q
    public final Collection h() {
        return (List) this.f5523j.get();
    }

    @Override // Z1.AbstractC0367q
    public final Set i() {
        Map map = this.f5511h;
        if (map instanceof NavigableMap) {
            return new C0352i(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new C0358l(this, (SortedMap) map) : new C0348g(this, map);
    }
}
