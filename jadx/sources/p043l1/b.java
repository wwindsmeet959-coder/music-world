package p043l1;

import E2.l;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p035j1.a;
import p064q2.i;
import p067r2.n;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f8823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8824b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Map map, boolean z3) {
        l.e("preferencesMap", map);
        this.f8823a = map;
        this.f8824b = new a(z3);
    }

    public final Map a() {
        i iVar;
        Set<Map.Entry> setEntrySet = this.f8823a.entrySet();
        int iN = x.n(n.y(setEntrySet, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                l.d("copyOf(this, size)", bArrCopyOf);
                iVar = new i(key, bArrCopyOf);
            } else {
                iVar = new i(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(iVar.f10128d, iVar.f10129e);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        l.d("unmodifiableMap(map)", mapUnmodifiableMap);
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (this.f8824b.f8594a.get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(e eVar) {
        l.e("key", eVar);
        Object obj = this.f8823a.get(eVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        l.d("copyOf(this, size)", bArrCopyOf);
        return bArrCopyOf;
    }

    public final void d(e eVar, Object obj) {
        l.e("key", eVar);
        e(eVar, obj);
    }

    public final void e(e eVar, Object obj) {
        l.e("key", eVar);
        b();
        Map map = this.f8823a;
        if (obj == null) {
            b();
            map.remove(eVar);
            return;
        }
        if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(p067r2.l.b0((Set) obj));
            l.d("unmodifiableSet(set.toSet())", setUnmodifiableSet);
            map.put(eVar, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                map.put(eVar, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            l.d("copyOf(this, size)", bArrCopyOf);
            map.put(eVar, bArrCopyOf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final boolean equals(Object obj) {
        boolean zA;
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        Map map = bVar.f8823a;
        Map map2 = this.f8823a;
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        Map map3 = bVar.f8823a;
        if (!map3.isEmpty()) {
            for (Map.Entry entry : map3.entrySet()) {
                Object obj2 = map2.get(entry.getKey());
                if (obj2 != null) {
                    Object value = entry.getValue();
                    if (!(value instanceof byte[])) {
                        zA = l.a(value, obj2);
                    } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                        zA = true;
                    } else {
                        zA = false;
                    }
                } else {
                    zA = false;
                }
                if (!zA) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator it = this.f8823a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return p067r2.l.M(this.f8823a.entrySet(), ",\n", "{\n", "\n}", a.f8822e, 24);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap java.util.LinkedHashMap:0x0002: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:4) call: java.util.LinkedHashMap.<init>():void type: CONSTRUCTOR)
      (r2v0 boolean)
     A[MD:(java.util.Map, boolean):void (m)] (LINE:5) call: l1.b.<init>(java.util.Map, boolean):void type: THIS */
    public /* synthetic */ b(boolean z3) {
        this(new LinkedHashMap(), z3);
    }
}
