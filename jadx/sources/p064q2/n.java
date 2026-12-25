package p064q2;

import D2.a;
import E2.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class n implements f, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f10135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f10136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10137f;

    public n(a aVar) {
        l.e("initializer", aVar);
        this.f10135d = aVar;
        this.f10136e = v.f10147a;
        this.f10137f = this;
    }

    @Override // p064q2.f
    public final Object getValue() {
        Object objA;
        Object obj = this.f10136e;
        v vVar = v.f10147a;
        if (obj != vVar) {
            return obj;
        }
        synchronized (this.f10137f) {
            objA = this.f10136e;
            if (objA == vVar) {
                a aVar = this.f10135d;
                l.b(aVar);
                objA = aVar.a();
                this.f10136e = objA;
                this.f10135d = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f10136e != v.f10147a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
