package Z1;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: renamed from: Z1.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0341c0 implements Map, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient AbstractC0353i0 f5460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient AbstractC0353i0 f5461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient T f5462f;

    public static C0339b0 a() {
        return new C0339b0(4);
    }

    public static AbstractC0341c0 b(Map map) {
        if ((map instanceof AbstractC0341c0) && !(map instanceof SortedMap)) {
            AbstractC0341c0 abstractC0341c0 = (AbstractC0341c0) map;
            abstractC0341c0.getClass();
            return abstractC0341c0;
        }
        Set setEntrySet = map.entrySet();
        C0339b0 c0339b0 = new C0339b0(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        c0339b0.e(setEntrySet);
        return c0339b0.a(true);
    }

    public abstract B0 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract C0 d();

    public abstract T e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC0374y.e(obj, this);
    }

    /* JADX DEBUG: Method merged with bridge method: entrySet()Ljava/util/Set; */
    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final AbstractC0353i0 entrySet() {
        AbstractC0353i0 abstractC0353i0 = this.f5460d;
        if (abstractC0353i0 != null) {
            return abstractC0353i0;
        }
        B0 b0C = c();
        this.f5460d = b0C;
        return b0C;
    }

    /* JADX DEBUG: Method merged with bridge method: values()Ljava/util/Collection; */
    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public T values() {
        T t4 = this.f5462f;
        if (t4 != null) {
            return t4;
        }
        T tE = e();
        this.f5462f = tE;
        return tE;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC0374y.i(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        AbstractC0353i0 abstractC0353i0 = this.f5461e;
        if (abstractC0353i0 != null) {
            return abstractC0353i0;
        }
        C0 c0D = d();
        this.f5461e = c0D;
        return c0D;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return AbstractC0374y.u(this);
    }
}
