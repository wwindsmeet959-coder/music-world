package R;

import E2.l;
import J.AbstractC0128p0;
import J.a1;
import O.i;
import O.m;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractMap implements Map, F2.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q.b f3019d = new Q.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f3020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f3024i;

    public c(d dVar) {
        this.f3020e = dVar.f2654d;
        this.f3023h = dVar.f2655e;
        this.f3024i = dVar;
    }

    public final d a() {
        m mVar = this.f3020e;
        d dVar = this.f3024i;
        if (mVar != dVar.f2654d) {
            this.f3019d = new Q.b();
            dVar = new d(this.f3020e, this.f3023h);
        }
        this.f3024i = dVar;
        return dVar;
    }

    public final boolean b(Object obj) {
        return this.f3020e.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.f3020e.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f3020e = m.f2672e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC0128p0) {
            return b((AbstractC0128p0) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof a1) {
            return super.containsValue((a1) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.f3021f = null;
        m mVarN = this.f3020e.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (mVarN == null) {
            mVarN = m.f2672e;
        }
        this.f3020e = mVarN;
        return this.f3021f;
    }

    public final void e(int i4) {
        this.f3023h = i4;
        this.f3022g++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new O.f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC0128p0) {
            return (a1) c((AbstractC0128p0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC0128p0) ? obj2 : (a1) super.getOrDefault((AbstractC0128p0) obj, (a1) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new O.f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f3021f = null;
        this.f3020e = this.f3020e.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f3021f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        O.c cVarA = null;
        O.c cVar = map instanceof O.c ? (O.c) map : null;
        if (cVar == null) {
            c cVar2 = map instanceof c ? (c) map : null;
            if (cVar2 != null) {
                cVarA = cVar2.a();
            }
        } else {
            cVarA = cVar;
        }
        if (cVarA == null) {
            super.putAll(map);
            return;
        }
        Q.a aVar = new Q.a();
        aVar.f2889a = 0;
        int i4 = this.f3023h;
        m mVar = this.f3020e;
        m mVar2 = cVarA.f2654d;
        l.c("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>", mVar2);
        this.f3020e = mVar.m(mVar2, 0, aVar, this);
        int i5 = (cVarA.f2655e + i4) - aVar.f2889a;
        if (i4 != i5) {
            e(i5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i4 = this.f3023h;
        m mVarO = this.f3020e.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (mVarO == null) {
            mVarO = m.f2672e;
        }
        this.f3020e = mVarO;
        return i4 != this.f3023h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3023h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new i(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC0128p0) {
            return (a1) d((AbstractC0128p0) obj);
        }
        return null;
    }
}
