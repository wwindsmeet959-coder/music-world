package J;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E2.m f1981f;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.c */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Y(int i4, D2.c cVar) {
        super(1);
        this.f1980e = i4;
        switch (i4) {
            case 1:
                this.f1981f = (E2.m) cVar;
                super(1);
                break;
            case 2:
                this.f1981f = (E2.m) cVar;
                super(1);
                break;
            default:
                this.f1981f = (E2.m) cVar;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r0v4, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r0v7, types: [D2.c, E2.m] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f1980e) {
            case 0:
                return this.f1981f.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 1:
                T.i iVar = (T.i) this.f1981f.invoke((T.n) obj);
                synchronized (T.p.f3300b) {
                    T.p.f3301c = T.p.f3301c.j(iVar.d());
                }
                return iVar;
            default:
                return this.f1981f.invoke(Long.valueOf(((Number) obj).longValue()));
        }
    }
}
