package p056o2;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f9582c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c f9583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f9584b;

    public static c a(c cVar) {
        if (cVar instanceof a) {
            return cVar;
        }
        a aVar = new a();
        aVar.f9584b = f9582c;
        aVar.f9583a = cVar;
        return aVar;
    }

    @Override // p060p2.a
    public final Object get() {
        Object obj = this.f9584b;
        Object obj2 = f9582c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f9584b;
                    if (obj == obj2) {
                        obj = this.f9583a.get();
                        Object obj3 = this.f9584b;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f9584b = obj;
                        this.f9583a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
