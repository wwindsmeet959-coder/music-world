package O;

/* JADX INFO: loaded from: classes.dex */
public class c extends p067r2.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f2653f = new c(m.f2672e, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f2654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2655e;

    public c(m mVar, int i4) {
        this.f2654d = mVar;
        this.f2655e = i4;
    }

    public final c a(Object obj, P.a aVar) {
        N1.h hVarU = this.f2654d.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        return hVarU == null ? this : new c((m) hVarU.f2612f, this.f2655e + hVarU.f2611e);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f2654d.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f2654d.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
