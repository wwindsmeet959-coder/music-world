package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends A {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(v vVar) {
        super(vVar);
        E2.l.e("database", vVar);
    }

    public abstract void bind(p092y1.e eVar, Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void insert(Object obj) {
        p092y1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            eVarAcquire.M();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        p092y1.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.M();
        } finally {
            release(eVarAcquire);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long[] insertAndReturnIdsArray(Collection<Object> collection) {
        E2.l.e("entities", collection);
        p092y1.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i4 = 0;
            for (Object obj : collection) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    p067r2.m.x();
                    throw null;
                }
                bind(eVarAcquire, obj);
                jArr[i4] = eVarAcquire.M();
                i4 = i5;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> collection) {
        E2.l.e("entities", collection);
        p092y1.e eVarAcquire = acquire();
        Iterator<Object> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i4 = 0; i4 < size; i4++) {
                bind(eVarAcquire, it.next());
                lArr[i4] = Long.valueOf(eVarAcquire.M());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List<Long> insertAndReturnIdsList(Object[] objArr) {
        E2.l.e("entities", objArr);
        p092y1.e eVarAcquire = acquire();
        try {
            p071s2.b bVar = new p071s2.b(10);
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                bVar.add(Long.valueOf(eVarAcquire.M()));
            }
            return p016e1.f.f(bVar);
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Object[] objArr) {
        E2.l.e("entities", objArr);
        p092y1.e eVarAcquire = acquire();
        try {
            for (Object obj : objArr) {
                bind(eVarAcquire, obj);
                eVarAcquire.M();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] objArr) {
        E2.l.e("entities", objArr);
        p092y1.e eVarAcquire = acquire();
        E2.b bVarG = E2.l.g(objArr);
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            for (int i4 = 0; i4 < length; i4++) {
                bind(eVarAcquire, bVarG.next());
                lArr[i4] = Long.valueOf(eVarAcquire.M());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] objArr) {
        E2.l.e("entities", objArr);
        p092y1.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[objArr.length];
            int length = objArr.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                int i6 = i5 + 1;
                bind(eVarAcquire, objArr[i4]);
                jArr[i5] = eVarAcquire.M();
                i4++;
                i5 = i6;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> collection) {
        E2.l.e("entities", collection);
        p092y1.e eVarAcquire = acquire();
        try {
            p071s2.b bVar = new p071s2.b(10);
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                bVar.add(Long.valueOf(eVarAcquire.M()));
            }
            return p016e1.f.f(bVar);
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Iterable<Object> iterable) {
        E2.l.e("entities", iterable);
        p092y1.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                eVarAcquire.M();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
