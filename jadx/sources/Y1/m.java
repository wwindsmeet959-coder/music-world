package Y1;

/* JADX INFO: loaded from: classes.dex */
public final class m implements j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f5324g = new l(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5325d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile j f5326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5327f;

    public m(j jVar) {
        this.f5326e = jVar;
    }

    @Override // Y1.j
    public final Object get() {
        j jVar = this.f5326e;
        l lVar = f5324g;
        if (jVar != lVar) {
            synchronized (this.f5325d) {
                try {
                    if (this.f5326e != lVar) {
                        Object obj = this.f5326e.get();
                        this.f5327f = obj;
                        this.f5326e = lVar;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5327f;
    }

    public final String toString() {
        Object obj = this.f5326e;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f5324g) {
            obj = "<supplier that returned " + this.f5327f + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
