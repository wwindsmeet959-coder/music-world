package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class F implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M[] f6000a;

    @Override // androidx.datastore.preferences.protobuf.M
    public final X a(Class cls) {
        for (M m4 : this.f6000a) {
            if (m4.b(cls)) {
                return m4.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.M
    public final boolean b(Class cls) {
        for (M m4 : this.f6000a) {
            if (m4.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
