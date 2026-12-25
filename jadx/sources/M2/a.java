package M2;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f2529a;

    public a(j jVar) {
        this.f2529a = new AtomicReference(jVar);
    }

    @Override // M2.j
    public final Iterator iterator() {
        j jVar = (j) this.f2529a.getAndSet(null);
        if (jVar != null) {
            return jVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
