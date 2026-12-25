package p037k;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f8648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakHashMap f8650f = new WeakHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8651g = 0;

    public c a(Object obj) {
        c cVar = this.f8648d;
        while (cVar != null && !cVar.f8641d.equals(obj)) {
            cVar = cVar.f8643f;
        }
        return cVar;
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f8651g != fVar.f8651g) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = fVar.iterator();
        while (true) {
            bVar = (b) it;
            if (!bVar.hasNext()) {
                break;
            }
            b bVar2 = (b) it2;
            if (!bVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            Object next = bVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (bVar.hasNext() || ((b) it2).hasNext()) ? false : true;
    }

    public Object g(Object obj) {
        c cVarA = a(obj);
        if (cVarA == null) {
            return null;
        }
        this.f8651g--;
        WeakHashMap weakHashMap = this.f8650f;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(cVarA);
            }
        }
        c cVar = cVarA.f8644g;
        if (cVar != null) {
            cVar.f8643f = cVarA.f8643f;
        } else {
            this.f8648d = cVarA.f8643f;
        }
        c cVar2 = cVarA.f8643f;
        if (cVar2 != null) {
            cVar2.f8644g = cVar;
        } else {
            this.f8649e = cVar;
        }
        cVarA.f8643f = null;
        cVarA.f8644g = null;
        return cVarA.f8642e;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f8648d, this.f8649e, 0);
        this.f8650f.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) bVar.next()).toString());
            if (bVar.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
