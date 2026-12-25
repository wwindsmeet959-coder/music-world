package J;

import Q2.InterfaceC0178w;

/* JADX INFO: renamed from: J.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0126o0 implements InterfaceC0102c0, InterfaceC0178w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p079u2.i f2044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f2045e;

    public C0126o0(InterfaceC0102c0 interfaceC0102c0, p079u2.i iVar) {
        this.f2044d = iVar;
        this.f2045e = interfaceC0102c0;
    }

    @Override // J.X0
    public final Object getValue() {
        return this.f2045e.getValue();
    }

    @Override // Q2.InterfaceC0178w
    public final p079u2.i n() {
        return this.f2044d;
    }

    @Override // J.InterfaceC0102c0
    public final void setValue(Object obj) {
        this.f2045e.setValue(obj);
    }
}
