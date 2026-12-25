package androidx.room;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final u Companion = new u();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private AbstractC0493a autoCloser;
    private final Map<String, Object> backingFieldMap;
    private p092y1.b internalOpenHelper;
    private Executor internalQueryExecutor;
    private Executor internalTransactionExecutor;
    protected List<Object> mCallbacks;
    protected volatile p092y1.a mDatabase;
    private final Map<Class<?>, Object> typeConverters;
    private boolean writeAheadLoggingEnabled;
    private final r invalidationTracker = createInvalidationTracker();
    private Map<Class<Object>, Object> autoMigrationSpecs = new LinkedHashMap();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    public v() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        E2.l.d("synchronizedMap(mutableMapOf())", mapSynchronizedMap);
        this.backingFieldMap = mapSynchronizedMap;
        this.typeConverters = new LinkedHashMap();
    }

    @p064q2.c
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @p064q2.c
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isOpenInternal$annotations() {
    }

    public static /* synthetic */ Cursor query$default(v vVar, p092y1.d dVar, CancellationSignal cancellationSignal, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i4 & 2) != 0) {
            cancellationSignal = null;
        }
        return vVar.query(dVar, cancellationSignal);
    }

    public final void a() {
        assertNotMainThread();
        p092y1.a aVarB = ((p096z1.g) getOpenHelper()).b();
        getInvalidationTracker().d(aVarB);
        if (aVarB.D()) {
            aVarB.H();
        } else {
            aVarB.e();
        }
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime_release()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void b() {
        ((p096z1.g) getOpenHelper()).b().d();
        if (inTransaction()) {
            return;
        }
        r invalidationTracker = getInvalidationTracker();
        if (invalidationTracker.f7029f.compareAndSet(false, true)) {
            invalidationTracker.f7024a.getQueryExecutor().execute(invalidationTracker.f7036m);
        }
    }

    @p064q2.c
    public void beginTransaction() {
        assertNotMainThread();
        a();
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
            E2.l.d("readWriteLock.writeLock()", writeLock);
            writeLock.lock();
            try {
                getInvalidationTracker().getClass();
                ((p096z1.g) getOpenHelper()).close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public p092y1.e compileStatement(String str) {
        E2.l.e("sql", str);
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return ((p096z1.g) getOpenHelper()).b().p(str);
    }

    public abstract r createInvalidationTracker();

    public abstract p092y1.b createOpenHelper(i iVar);

    @p064q2.c
    public void endTransaction() {
        b();
    }

    public final Map<Class<Object>, Object> getAutoMigrationSpecs() {
        return this.autoMigrationSpecs;
    }

    public List<p082v1.a> getAutoMigrations(Map<Class<Object>, Object> map) {
        E2.l.e("autoMigrationSpecs", map);
        return p067r2.t.f10570d;
    }

    public final Map<String, Object> getBackingFieldMap() {
        return this.backingFieldMap;
    }

    public final Lock getCloseLock$room_runtime_release() {
        ReentrantReadWriteLock.ReadLock lock = this.readWriteLock.readLock();
        E2.l.d("readWriteLock.readLock()", lock);
        return lock;
    }

    public r getInvalidationTracker() {
        return this.invalidationTracker;
    }

    public p092y1.b getOpenHelper() {
        p092y1.b bVar = this.internalOpenHelper;
        if (bVar != null) {
            return bVar;
        }
        E2.l.i("internalOpenHelper");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        E2.l.i("internalQueryExecutor");
        throw null;
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return p067r2.v.f10572d;
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return p067r2.u.f10571d;
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        E2.l.i("internalTransactionExecutor");
        throw null;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        E2.l.e("klass", cls);
        return (T) this.typeConverters.get(cls);
    }

    public boolean inTransaction() {
        return ((p096z1.g) getOpenHelper()).b().y();
    }

    public void init(i iVar) {
        E2.l.e("configuration", iVar);
        this.internalOpenHelper = createOpenHelper(iVar);
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator<Class<Object>> it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList arrayList = iVar.f7011f;
            int i4 = -1;
            if (zHasNext) {
                Class<Object> next = it.next();
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (next.isAssignableFrom(arrayList.get(size).getClass())) {
                            bitSet.set(size);
                            i4 = size;
                            break;
                        } else if (i5 < 0) {
                            break;
                        } else {
                            size = i5;
                        }
                    }
                }
                if (i4 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.autoMigrationSpecs.put(next, arrayList.get(i4));
            } else {
                int size2 = arrayList.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i6 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i6 < 0) {
                            break;
                        } else {
                            size2 = i6;
                        }
                    }
                }
                Iterator<p082v1.a> it2 = getAutoMigrations(this.autoMigrationSpecs).iterator();
                while (true) {
                    boolean zContainsKey = false;
                    if (!it2.hasNext()) {
                        break;
                    }
                    p082v1.a next2 = it2.next();
                    int i7 = next2.startVersion;
                    int i8 = next2.endVersion;
                    P1.n nVar = iVar.f7007b;
                    LinkedHashMap linkedHashMap = nVar.f2874a;
                    if (linkedHashMap.containsKey(Integer.valueOf(i7))) {
                        Map map = (Map) linkedHashMap.get(Integer.valueOf(i7));
                        if (map == null) {
                            map = p067r2.u.f10571d;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(i8));
                    }
                    if (!zContainsKey) {
                        nVar.a(next2);
                    }
                }
                p092y1.b openHelper = getOpenHelper();
                if (!z.class.isInstance(openHelper)) {
                    openHelper = null;
                }
                if (openHelper != null) {
                    throw new ClassCastException();
                }
                p092y1.b openHelper2 = getOpenHelper();
                if ((AbstractC0494b.class.isInstance(openHelper2) ? openHelper2 : null) != null) {
                    throw new ClassCastException();
                }
                boolean z3 = iVar.f7009d == 3;
                p096z1.g gVar = (p096z1.g) getOpenHelper();
                if (gVar.f12740g.f10136e != p064q2.v.f10147a) {
                    p096z1.f fVar = (p096z1.f) gVar.f12740g.getValue();
                    E2.l.e("sQLiteOpenHelper", fVar);
                    fVar.setWriteAheadLoggingEnabled(z3);
                }
                gVar.f12741h = z3;
                this.mCallbacks = iVar.f7008c;
                this.internalQueryExecutor = p033j.b.f8582c;
                this.internalTransactionExecutor = new C();
                this.allowMainThreadQueries = false;
                this.writeAheadLoggingEnabled = z3;
                Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                Iterator<Map.Entry<Class<?>, List<Class<?>>>> it3 = requiredTypeConverters.entrySet().iterator();
                while (true) {
                    boolean zHasNext2 = it3.hasNext();
                    ArrayList arrayList2 = iVar.f7010e;
                    if (zHasNext2) {
                        Map.Entry<Class<?>, List<Class<?>>> next3 = it3.next();
                        Class<?> key = next3.getKey();
                        for (Class<?> cls : next3.getValue()) {
                            int size3 = arrayList2.size() - 1;
                            if (size3 < 0) {
                                size3 = -1;
                                break;
                            }
                            while (true) {
                                int i9 = size3 - 1;
                                if (cls.isAssignableFrom(arrayList2.get(size3).getClass())) {
                                    bitSet2.set(size3);
                                    break;
                                } else {
                                    if (i9 < 0) {
                                        size3 = -1;
                                        break;
                                    }
                                    size3 = i9;
                                }
                            }
                            if (!(size3 >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            this.typeConverters.put(cls, arrayList2.get(size3));
                        }
                    } else {
                        int size4 = arrayList2.size() - 1;
                        if (size4 < 0) {
                            return;
                        }
                        while (true) {
                            int i10 = size4 - 1;
                            if (!bitSet2.get(size4)) {
                                throw new IllegalArgumentException("Unexpected type converter " + arrayList2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                            if (i10 < 0) {
                                return;
                            } else {
                                size4 = i10;
                            }
                        }
                    }
                }
            }
        }
    }

    public void internalInitInvalidationTracker(p092y1.a aVar) {
        E2.l.e("db", aVar);
        r invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        synchronized (invalidationTracker.f7035l) {
            if (invalidationTracker.f7030g) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            aVar.g("PRAGMA temp_store = MEMORY;");
            aVar.g("PRAGMA recursive_triggers='ON';");
            aVar.g("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            invalidationTracker.d(aVar);
            invalidationTracker.f7031h = aVar.p("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            invalidationTracker.f7030g = true;
        }
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        p092y1.a aVar = this.mDatabase;
        return E2.l.a(aVar != null ? Boolean.valueOf(aVar.isOpen()) : null, Boolean.TRUE);
    }

    public final boolean isOpenInternal() {
        p092y1.a aVar = this.mDatabase;
        return aVar != null && aVar.isOpen();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Cursor query(p092y1.d dVar) {
        E2.l.e("query", dVar);
        return query$default(this, dVar, null, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void runInTransaction(Runnable runnable) {
        E2.l.e(TtmlNode.TAG_BODY, runnable);
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public final void setAutoMigrationSpecs(Map<Class<Object>, Object> map) {
        E2.l.e("<set-?>", map);
        this.autoMigrationSpecs = map;
    }

    @p064q2.c
    public void setTransactionSuccessful() {
        ((p096z1.g) getOpenHelper()).b().F();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Cursor query(String str, Object[] objArr) {
        E2.l.e("query", str);
        return ((p096z1.g) getOpenHelper()).b().q(new A.A(str, objArr));
    }

    public Cursor query(p092y1.d dVar, CancellationSignal cancellationSignal) {
        E2.l.e("query", dVar);
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return ((p096z1.g) getOpenHelper()).b().r(dVar, cancellationSignal);
        }
        return ((p096z1.g) getOpenHelper()).b().q(dVar);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        E2.l.e(TtmlNode.TAG_BODY, callable);
        beginTransaction();
        try {
            V vCall = callable.call();
            setTransactionSuccessful();
            return vCall;
        } finally {
            endTransaction();
        }
    }
}
