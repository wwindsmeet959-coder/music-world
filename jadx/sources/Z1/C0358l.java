package Z1;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: Z1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0358l extends C0348g implements SortedSet {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f5494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0358l(u0 u0Var, SortedMap sortedMap) {
        super(u0Var, sortedMap);
        this.f5494f = u0Var;
    }

    public SortedMap a() {
        return (SortedMap) this.f5478d;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C0358l(this.f5494f, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C0358l(this.f5494f, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C0358l(this.f5494f, a().tailMap(obj));
    }
}
