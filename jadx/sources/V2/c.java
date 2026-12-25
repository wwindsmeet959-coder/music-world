package V2;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0178w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p079u2.i f5095d;

    public c(p079u2.i iVar) {
        this.f5095d = iVar;
    }

    @Override // Q2.InterfaceC0178w
    public final p079u2.i n() {
        return this.f5095d;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f5095d + ')';
    }
}
