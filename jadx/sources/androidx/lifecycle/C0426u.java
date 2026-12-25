package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0426u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC0421o f6254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f6255b;

    public final void a(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        EnumC0421o enumC0421oA = enumC0420n.a();
        EnumC0421o enumC0421o = this.f6254a;
        E2.l.e("state1", enumC0421o);
        if (enumC0421oA.compareTo(enumC0421o) < 0) {
            enumC0421o = enumC0421oA;
        }
        this.f6254a = enumC0421o;
        this.f6255b.f(interfaceC0425t, enumC0420n);
        this.f6254a = enumC0421oA;
    }
}
