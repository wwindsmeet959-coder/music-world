package p041l;

import E2.l;
import I0.E;
import P1.n;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p045m.a;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f8765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f8766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8769f;

    public p(int i4) {
        this.f8764a = i4;
        if (i4 <= 0) {
            a.c("maxSize <= 0");
            throw null;
        }
        this.f8765b = new n(3);
        this.f8766c = new E(21);
    }

    public void a(Object obj, Object obj2, Object obj3) {
        l.e("key", obj);
        l.e("oldValue", obj2);
    }

    public final Object b(Object obj) {
        l.e("key", obj);
        synchronized (this.f8766c) {
            n nVar = this.f8765b;
            nVar.getClass();
            Object obj2 = nVar.f2874a.get(obj);
            if (obj2 != null) {
                this.f8768e++;
                return obj2;
            }
            this.f8769f++;
            return null;
        }
    }

    public final void c(Object obj, Object obj2) {
        Object objPut;
        l.e("key", obj);
        synchronized (this.f8766c) {
            this.f8767d += d(obj, obj2);
            n nVar = this.f8765b;
            nVar.getClass();
            objPut = nVar.f2874a.put(obj, obj2);
            if (objPut != null) {
                this.f8767d -= d(obj, objPut);
            }
        }
        if (objPut != null) {
            a(obj, objPut, obj2);
        }
        f(this.f8764a);
    }

    public final int d(Object obj, Object obj2) {
        int iE = e(obj, obj2);
        if (iE >= 0) {
            return iE;
        }
        String str = "Negative size: " + obj + '=' + obj2;
        l.e("message", str);
        throw new IllegalStateException(str);
    }

    public int e(Object obj, Object obj2) {
        l.e("key", obj);
        l.e("value", obj2);
        return 1;
    }

    public final void f(int i4) {
        Object next;
        Object key;
        Object value;
        while (true) {
            synchronized (this.f8766c) {
                try {
                    if (!(this.f8767d >= 0 && (!this.f8765b.f2874a.isEmpty() || this.f8767d == 0))) {
                        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f8767d > i4 && !this.f8765b.f2874a.isEmpty()) {
                        Set setEntrySet = this.f8765b.f2874a.entrySet();
                        l.d("map.entries", setEntrySet);
                        Set set = setEntrySet;
                        if (set instanceof List) {
                            List list = (List) set;
                            next = list.isEmpty() ? null : list.get(0);
                        } else {
                            Iterator it = set.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        n nVar = this.f8765b;
                        nVar.getClass();
                        l.e("key", key);
                        nVar.f2874a.remove(key);
                        this.f8767d -= d(key, value);
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            a(key, value, null);
        }
    }

    public final String toString() {
        String str;
        synchronized (this.f8766c) {
            try {
                int i4 = this.f8768e;
                int i5 = this.f8769f + i4;
                str = "LruCache[maxSize=" + this.f8764a + ",hits=" + this.f8768e + ",misses=" + this.f8769f + ",hitRate=" + (i5 != 0 ? (i4 * 100) / i5 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
