package p008c;

import E2.l;
import d.e;
import p067r2.j;

/* JADX INFO: loaded from: classes.dex */
public final class y implements InterfaceC0498c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f7184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f7185e;

    public y(z zVar, e eVar) {
        l.e("onBackPressedCallback", eVar);
        this.f7185e = zVar;
        this.f7184d = eVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [D2.a, E2.j] */
    @Override // p008c.InterfaceC0498c
    public final void cancel() {
        z zVar = this.f7185e;
        j jVar = zVar.f7187b;
        e eVar = this.f7184d;
        jVar.remove(eVar);
        if (l.a(zVar.f7188c, eVar)) {
            eVar.getClass();
            zVar.f7188c = null;
        }
        eVar.f7401b.remove(this);
        ?? r0 = eVar.f7402c;
        if (r0 != 0) {
            r0.a();
        }
        eVar.f7402c = null;
    }
}
