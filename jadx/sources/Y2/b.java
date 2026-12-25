package Y2;

import Q2.C0163g;
import Q2.C0164h;
import Q2.InterfaceC0162f;
import Q2.u0;
import V2.s;
import V2.u;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0162f, u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0164h f5328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f5329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f5330f;

    public b(c cVar, C0164h c0164h, Object obj) {
        this.f5330f = cVar;
        this.f5328d = c0164h;
        this.f5329e = obj;
    }

    @Override // Q2.u0
    public final void a(s sVar, int i4) {
        this.f5328d.a(sVar, i4);
    }

    @Override // Q2.InterfaceC0162f
    public final u d(Object obj, D2.f fVar) {
        c cVar = this.f5330f;
        S2.b bVar = new S2.b(cVar, this, 1);
        u uVarD = this.f5328d.d((y) obj, bVar);
        if (uVarD != null) {
            c.f5331h.set(cVar, this.f5329e);
        }
        return uVarD;
    }

    @Override // Q2.InterfaceC0162f
    public final void e(Object obj, D2.f fVar) {
        y yVar = y.f10150a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f5331h;
        c cVar = this.f5330f;
        atomicReferenceFieldUpdater.set(cVar, this.f5329e);
        R2.c cVar2 = new R2.c(cVar, this, 9);
        C0164h c0164h = this.f5328d;
        c0164h.A(yVar, c0164h.f2913f, new C0163g(0, cVar2));
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return this.f5328d.f2967h;
    }

    @Override // Q2.InterfaceC0162f
    public final boolean h(Throwable th) {
        return this.f5328d.h(th);
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        this.f5328d.resumeWith(obj);
    }

    @Override // Q2.InterfaceC0162f
    public final void v(Object obj) {
        this.f5328d.v(obj);
    }
}
