package V2;

import Q2.A;
import Q2.AbstractC0174s;
import Q2.C;
import Q2.C0164h;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC0174s implements C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C f5125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0174s f5126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5127h;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Q2.s */
    /* JADX WARN: Multi-variable type inference failed */
    public o(AbstractC0174s abstractC0174s, String str) {
        C c4 = abstractC0174s instanceof C ? (C) abstractC0174s : null;
        this.f5125f = c4 == null ? A.f2910a : c4;
        this.f5126g = abstractC0174s;
        this.f5127h = str;
    }

    @Override // Q2.AbstractC0174s
    public final void R(p079u2.i iVar, Runnable runnable) {
        this.f5126g.R(iVar, runnable);
    }

    @Override // Q2.AbstractC0174s
    public final void S(p079u2.i iVar, Runnable runnable) {
        this.f5126g.S(iVar, runnable);
    }

    @Override // Q2.AbstractC0174s
    public final boolean T(p079u2.i iVar) {
        return this.f5126g.T(iVar);
    }

    @Override // Q2.C
    public final void n(long j4, C0164h c0164h) {
        this.f5125f.n(j4, c0164h);
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        return this.f5127h;
    }
}
