package w2;

import E2.l;
import Q2.AbstractC0174s;
import Q2.C0164h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {
    private final p079u2.i _context;
    private transient p079u2.d intercepted;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(p079u2.d dVar, p079u2.i iVar) {
        super(dVar);
        this._context = iVar;
    }

    @Override // p079u2.d
    public p079u2.i getContext() {
        p079u2.i iVar = this._context;
        l.b(iVar);
        return iVar;
    }

    public final p079u2.d intercepted() {
        p079u2.d fVar = this.intercepted;
        if (fVar == null) {
            p079u2.f fVar2 = (p079u2.f) getContext().f(p079u2.e.f11433d);
            fVar = fVar2 != null ? new V2.f((AbstractC0174s) fVar2, this) : this;
            this.intercepted = fVar;
        }
        return fVar;
    }

    @Override // w2.a
    public void releaseIntercepted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p079u2.d dVar = this.intercepted;
        if (dVar != null && dVar != this) {
            p079u2.g gVarF = getContext().f(p079u2.e.f11433d);
            l.b(gVarF);
            V2.f fVar = (V2.f) dVar;
            do {
                atomicReferenceFieldUpdater = V2.f.f5098k;
            } while (atomicReferenceFieldUpdater.get(fVar) == V2.a.f5088c);
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            C0164h c0164h = obj instanceof C0164h ? (C0164h) obj : null;
            if (c0164h != null) {
                c0164h.n();
            }
        }
        this.intercepted = b.f12226d;
    }

    public c(p079u2.d dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
