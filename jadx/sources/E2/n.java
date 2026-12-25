package E2;

/* JADX INFO: loaded from: classes.dex */
public final class n extends o implements L2.d, L2.e {
    public n(String str, String str2) {
        super(c.f860d, B0.s.class, str, str2, 1);
    }

    @Override // L2.d
    public final void c() {
        if (this.f876j) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        L2.a aVarG = g();
        if (aVarG == this) {
            throw new C2.a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((n) ((L2.e) aVarG)).c();
    }

    @Override // E2.d
    public final L2.a d() {
        x.f882a.getClass();
        return this;
    }

    @Override // L2.d
    public final Object get(Object obj) {
        throw null;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        c();
        throw null;
    }
}
