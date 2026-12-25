package Y2;

import Q2.AbstractC0180y;
import Q2.C0164h;
import V2.u;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p013d1.S;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5331h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public c(boolean z3) {
        super(1, z3 ? 1 : 0);
        this.owner$volatile = z3 ? null : d.f5332a;
    }

    public final Object c(Object obj, w2.c cVar) {
        boolean zD = d(obj);
        y yVar = y.f10150a;
        if (zD) {
            return yVar;
        }
        C0164h c0164hK = AbstractC0180y.k(S.m(cVar));
        try {
            b bVar = new b(this, c0164hK, obj);
            while (true) {
                int andDecrement = h.f5339g.getAndDecrement(this);
                if (andDecrement <= this.f5340a) {
                    if (andDecrement > 0) {
                        bVar.e(yVar, this.f5341b);
                        break;
                    }
                    if (a(bVar)) {
                        break;
                    }
                }
            }
            Object objQ = c0164hK.q();
            p083v2.a aVar = p083v2.a.f12117d;
            if (objQ != aVar) {
                objQ = yVar;
            }
            return objQ == aVar ? objQ : yVar;
        } catch (Throwable th) {
            c0164hK.z();
            throw th;
        }
    }

    public final boolean d(Object obj) {
        int i4;
        char c4;
        char c5;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f5339g;
            int i5 = atomicIntegerFieldUpdater.get(this);
            int i6 = this.f5340a;
            if (i5 > i6) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= i6) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, i6));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5331h;
                if (i5 <= 0) {
                    if (obj != null) {
                        while (true) {
                            if (Math.max(atomicIntegerFieldUpdater.get(this), 0) != 0) {
                                c5 = 0;
                                break;
                            }
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != d.f5332a) {
                                if (obj2 != obj) {
                                    c5 = 2;
                                    break;
                                }
                                c5 = 1;
                                break;
                            }
                        }
                        if (c5 == 1) {
                            c4 = 2;
                            break;
                        }
                        if (c5 != 2) {
                        }
                    }
                    c4 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i5, i5 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c4 = 0;
                    break;
                }
            }
        }
        if (c4 == 0) {
            return true;
        }
        if (c4 == 1) {
            return false;
        }
        if (c4 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    public final void e(Object obj) {
        while (Math.max(h.f5339g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5331h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            u uVar = d.f5332a;
            if (obj2 != uVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, uVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0180y.i(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f5339g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f5331h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
