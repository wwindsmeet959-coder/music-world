package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f5319d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f5320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile transient boolean f5321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Object f5322g;

    public k(j jVar) {
        this.f5320e = jVar;
    }

    @Override // Y1.j
    public final Object get() {
        if (!this.f5321f) {
            synchronized (this.f5319d) {
                try {
                    if (!this.f5321f) {
                        Object obj = this.f5320e.get();
                        this.f5322g = obj;
                        this.f5321f = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5322g;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f5321f) {
            obj = "<supplier that returned " + this.f5322g + ">";
        } else {
            obj = this.f5320e;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
