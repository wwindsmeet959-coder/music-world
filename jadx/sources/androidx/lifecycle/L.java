package androidx.lifecycle;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class L implements r, Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f6206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6207f;

    public L(String str, K k4) {
        this.f6205d = str;
        this.f6206e = k4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        if (enumC0420n == EnumC0420n.ON_DESTROY) {
            this.f6207f = false;
            interfaceC0425t.a().i(this);
        }
    }

    public final void k(C0427v c0427v, p088x1.e eVar) {
        E2.l.e("registry", eVar);
        E2.l.e("lifecycle", c0427v);
        if (this.f6207f) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f6207f = true;
        c0427v.a(this);
        eVar.c(this.f6205d, this.f6206e.f6204e);
    }
}
