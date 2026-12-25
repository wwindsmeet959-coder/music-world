package p079u2;

import D2.e;
import E2.l;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f11434d = new j();

    @Override // p079u2.i
    public final Object A(Object obj, e eVar) {
        return obj;
    }

    @Override // p079u2.i
    public final g f(h hVar) {
        l.e("key", hVar);
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // p079u2.i
    public final i k(h hVar) {
        l.e("key", hVar);
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p079u2.i
    public final i z(i iVar) {
        l.e("context", iVar);
        return iVar;
    }
}
