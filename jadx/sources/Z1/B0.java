package Z1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends AbstractC0353i0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient AbstractC0341c0 f5377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient Object[] f5378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient int f5379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f5380j;

    public B0(AbstractC0341c0 abstractC0341c0, Object[] objArr, int i4, int i5) {
        this.f5377g = abstractC0341c0;
        this.f5378h = objArr;
        this.f5379i = i4;
        this.f5380j = i5;
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f5377g.get(key));
    }

    @Override // Z1.T
    public final int g(Object[] objArr, int i4) {
        return a().g(objArr, i4);
    }

    @Override // Z1.T
    public final boolean k() {
        return true;
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        return a().listIterator(0);
    }

    @Override // Z1.AbstractC0353i0
    public final Y p() {
        return new A0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f5380j;
    }
}
