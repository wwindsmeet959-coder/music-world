package Z1;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: Z1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0356k extends C0346f implements SortedMap {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SortedSet f5490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u0 f5491i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356k(u0 u0Var, SortedMap sortedMap) {
        super(u0Var, sortedMap);
        this.f5491i = u0Var;
    }

    public SortedSet b() {
        return new C0358l(this.f5491i, d());
    }

    /* JADX DEBUG: Method merged with bridge method: keySet()Ljava/util/Set; */
    @Override // Z1.C0346f, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f5490h;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.f5490h = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.f5475f;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C0356k(this.f5491i, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C0356k(this.f5491i, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C0356k(this.f5491i, d().tailMap(obj));
    }
}
