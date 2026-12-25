package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public interface V {
    default T a(Class cls) {
        E2.l.e("modelClass", cls);
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default T b(E2.f fVar, p066r1.d dVar) {
        return c(E1.b.K(fVar), dVar);
    }

    T c(Class cls, p066r1.c cVar);
}
