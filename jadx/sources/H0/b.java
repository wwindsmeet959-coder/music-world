package H0;

import E2.A;
import I0.E;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p047m1.p;
import p067r2.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1448g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b() {
        this.f1442a = 0;
        this.f1446e = new E(2);
        this.f1447f = new HashMap(0, 0.75f);
        this.f1448g = new LinkedHashSet();
    }

    public Object a(Object obj) {
        synchronized (((E) this.f1446e)) {
            Object obj2 = ((HashMap) this.f1447f).get(obj);
            if (obj2 == null) {
                this.f1445d++;
                return null;
            }
            ((LinkedHashSet) this.f1448g).remove(obj);
            ((LinkedHashSet) this.f1448g).add(obj);
            this.f1444c++;
            return obj2;
        }
    }

    public Object b(Object obj, Object obj2) {
        Object objPut;
        Object objG;
        Object obj3;
        if (obj == null || obj2 == null) {
            throw null;
        }
        synchronized (((E) this.f1446e)) {
            try {
                this.f1443b = f() + 1;
                objPut = ((HashMap) this.f1447f).put(obj, obj2);
                if (objPut != null) {
                    this.f1443b = f() - 1;
                }
                if (((LinkedHashSet) this.f1448g).contains(obj)) {
                    ((LinkedHashSet) this.f1448g).remove(obj);
                }
                ((LinkedHashSet) this.f1448g).add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        while (true) {
            synchronized (((E) this.f1446e)) {
                try {
                    if (f() >= 0 && (!((HashMap) this.f1447f).isEmpty() || f() == 0)) {
                        if (((HashMap) this.f1447f).isEmpty() != ((LinkedHashSet) this.f1448g).isEmpty()) {
                            break;
                        }
                        if (f() <= 16 || ((HashMap) this.f1447f).isEmpty()) {
                            objG = null;
                            obj3 = null;
                        } else {
                            objG = l.G((LinkedHashSet) this.f1448g);
                            obj3 = ((HashMap) this.f1447f).get(objG);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            A.c((HashMap) this.f1447f).remove(objG);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f1448g;
                            A.a(linkedHashSet);
                            linkedHashSet.remove(objG);
                            int iF = f();
                            E2.l.b(objG);
                            this.f1443b = iF - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objG == null && obj3 == null) {
                return objPut;
            }
            E2.l.b(objG);
            E2.l.b(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public Object c(Object obj) {
        Object objRemove;
        synchronized (((E) this.f1446e)) {
            objRemove = ((HashMap) this.f1447f).remove(obj);
            ((LinkedHashSet) this.f1448g).remove(obj);
            if (objRemove != null) {
                this.f1443b = f() - 1;
            }
        }
        return objRemove;
    }

    public void d() {
        this.f1443b = 1;
        this.f1447f = (p) this.f1446e;
        this.f1445d = 0;
    }

    public boolean e() {
        p051n1.a aVarC = ((p) this.f1447f).f8993b.c();
        int iA = aVarC.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarC.f9136g).get(iA + aVarC.f9133d) == 0) || this.f1444c == 65039;
    }

    public int f() {
        int i4;
        synchronized (((E) this.f1446e)) {
            i4 = this.f1443b;
        }
        return i4;
    }

    public String toString() {
        String str;
        switch (this.f1442a) {
            case 0:
                synchronized (((E) this.f1446e)) {
                    try {
                        int i4 = this.f1444c;
                        int i5 = this.f1445d + i4;
                        str = "LruCache[maxSize=16,hits=" + this.f1444c + ",misses=" + this.f1445d + ",hitRate=" + (i5 != 0 ? (i4 * 100) / i5 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public b(p pVar) {
        this.f1442a = 1;
        this.f1443b = 1;
        this.f1446e = pVar;
        this.f1447f = pVar;
    }
}
