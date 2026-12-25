package M2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2546a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D2.c f2547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2548c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(j jVar, D2.c cVar) {
        this.f2548c = jVar;
        this.f2547b = cVar;
    }

    @Override // M2.j
    public final Iterator iterator() {
        switch (this.f2546a) {
            case 0:
                return new h(this);
            default:
                return new p(this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.a */
    /* JADX WARN: Multi-variable type inference failed */
    public i(D2.a aVar, D2.c cVar) {
        this.f2548c = (E2.m) aVar;
        this.f2547b = cVar;
    }
}
