package p069s0;

import D2.c;
import P0.j;
import V.p;
import p077u0.InterfaceC0822v;

/* JADX INFO: loaded from: classes.dex */
public final class N extends p implements InterfaceC0822v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f10620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f10621r;

    @Override // p077u0.InterfaceC0822v
    public final void v(long j4) {
        if (j.a(this.f10621r, j4)) {
            return;
        }
        this.f10620q.invoke(new j(j4));
        this.f10621r = j4;
    }

    @Override // V.p
    public final boolean x0() {
        return true;
    }
}
