package T2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class S extends U2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f3453a = new AtomicReference(null);

    @Override // U2.d
    public final boolean a(U2.b bVar) {
        AtomicReference atomicReference = this.f3453a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(F.f3421b);
        return true;
    }

    @Override // U2.d
    public final p079u2.d[] b(U2.b bVar) {
        this.f3453a.set(null);
        return U2.c.f3606a;
    }
}
