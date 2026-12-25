package D0;

/* JADX INFO: loaded from: classes.dex */
public final class z implements S.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E2.m f760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E2.m f761e;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.e */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public z(D2.e eVar, D2.c cVar) {
        this.f760d = (E2.m) eVar;
        this.f761e = (E2.m) cVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.e, E2.m] */
    @Override // S.n
    public final Object c(S.b bVar, Object obj) {
        return this.f760d.invoke(bVar, obj);
    }
}
