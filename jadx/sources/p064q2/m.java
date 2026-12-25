package p064q2;

import D2.a;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class m implements f, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f10132f = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "e");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile a f10133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f10134e;

    @Override // p064q2.f
    public final Object getValue() {
        Object obj = this.f10134e;
        v vVar = v.f10147a;
        if (obj != vVar) {
            return obj;
        }
        a aVar = this.f10133d;
        if (aVar != null) {
            Object objA = aVar.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10132f;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, objA)) {
                if (atomicReferenceFieldUpdater.get(this) != vVar) {
                }
            }
            this.f10133d = null;
            return objA;
        }
        return this.f10134e;
    }

    public final String toString() {
        return this.f10134e != v.f10147a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
