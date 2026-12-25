package p079u2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p083v2.a;
import w2.d;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d, d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f11435e = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f11436d;
    private volatile Object result;

    public k(d dVar, a aVar) {
        this.f11436d = dVar;
        this.result = aVar;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        a aVar = a.f12118e;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11435e;
            a aVar2 = a.f12117d;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return a.f12117d;
        }
        if (obj == a.f12119f) {
            return a.f12117d;
        }
        if (obj instanceof p064q2.k) {
            throw ((p064q2.k) obj).f10130d;
        }
        return obj;
    }

    @Override // w2.d
    public final d getCallerFrame() {
        d dVar = this.f11436d;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    @Override // p079u2.d
    public final i getContext() {
        return this.f11436d.getContext();
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            a aVar = a.f12118e;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11435e;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            a aVar2 = a.f12117d;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f11435e;
            a aVar3 = a.f12119f;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f11436d.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f11436d;
    }
}
