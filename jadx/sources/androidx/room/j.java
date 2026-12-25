package androidx.room;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends A {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(v vVar) {
        super(vVar);
        E2.l.e("database", vVar);
    }

    public abstract void bind(p092y1.e eVar, Object obj);

    public final int handle(Object obj) {
        p092y1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.o();
        } finally {
            release(eVarAcquire);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int handleMultiple(Iterable<Object> iterable) {
        E2.l.e("entities", iterable);
        p092y1.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            int iO = 0;
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                iO += eVarAcquire.o();
            }
            release(eVarAcquire);
            return iO;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final int handleMultiple(Object[] objArr) {
        E2.l.e("entities", objArr);
        p092y1.e eVarAcquire = acquire();
        try {
            int iO = 0;
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                iO += eVarAcquire.o();
            }
            release(eVarAcquire);
            return iO;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
