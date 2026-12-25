package V2;

import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import Q2.C0172p;
import Q2.E;
import Q2.M;
import Q2.o0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class f extends E implements w2.d, p079u2.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5098k = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0174s f5099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w2.c f5100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f5101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f5102j;

    public f(AbstractC0174s abstractC0174s, w2.c cVar) {
        super(-1);
        this.f5099g = abstractC0174s;
        this.f5100h = cVar;
        this.f5101i = a.f5087b;
        this.f5102j = a.m(cVar.getContext());
    }

    @Override // Q2.E
    public final p079u2.d c() {
        return this;
    }

    @Override // w2.d
    public final w2.d getCallerFrame() {
        return this.f5100h;
    }

    @Override // p079u2.d
    public final p079u2.i getContext() {
        return this.f5100h.getContext();
    }

    @Override // Q2.E
    public final Object j() {
        Object obj = this.f5101i;
        this.f5101i = a.f5087b;
        return obj;
    }

    @Override // p079u2.d
    public final void resumeWith(Object obj) {
        Throwable thA = p064q2.l.a(obj);
        Object c0172p = thA == null ? obj : new C0172p(thA, false);
        w2.c cVar = this.f5100h;
        p079u2.i context = cVar.getContext();
        AbstractC0174s abstractC0174s = this.f5099g;
        if (abstractC0174s.T(context)) {
            this.f5101i = c0172p;
            this.f2913f = 0;
            abstractC0174s.R(cVar.getContext(), this);
            return;
        }
        M mA = o0.a();
        if (mA.Z()) {
            this.f5101i = c0172p;
            this.f2913f = 0;
            mA.W(this);
            return;
        }
        mA.Y(true);
        try {
            p079u2.i context2 = cVar.getContext();
            Object objN = a.n(context2, this.f5102j);
            try {
                cVar.resumeWith(obj);
                a.i(context2, objN);
                while (mA.b0()) {
                }
            } catch (Throwable th) {
                a.i(context2, objN);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2);
            } finally {
                mA.V(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f5099g + ", " + AbstractC0180y.v(this.f5100h) + ']';
    }
}
