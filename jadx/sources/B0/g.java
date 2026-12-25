package B0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2.m f254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E2.m f255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f256c;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.a */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.a */
    /* JADX WARN: Multi-variable type inference failed */
    public g(D2.a aVar, D2.a aVar2, boolean z3) {
        this.f254a = (E2.m) aVar;
        this.f255b = (E2.m) aVar2;
        this.f256c = z3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.a, E2.m] */
    public final D2.a a() {
        return this.f255b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r1v6, types: [D2.a, E2.m] */
    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f254a.a()).floatValue() + ", maxValue=" + ((Number) this.f255b.a()).floatValue() + ", reverseScrolling=" + this.f256c + ')';
    }
}
