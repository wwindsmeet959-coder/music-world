package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    private final v database;
    private final AtomicBoolean lock;
    private final p064q2.f stmt$delegate;

    public A(v vVar) {
        E2.l.e("database", vVar);
        this.database = vVar;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = p064q2.a.d(new A.z(19, this));
    }

    public p092y1.e acquire() {
        assertNotMainThread();
        if (this.lock.compareAndSet(false, true)) {
            return (p092y1.e) this.stmt$delegate.getValue();
        }
        return this.database.compileStatement(createQuery());
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(p092y1.e eVar) {
        E2.l.e("statement", eVar);
        if (eVar == ((p092y1.e) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}
