package T;

import A.J;
import D0.C0042a;
import I0.C0091h;
import J.C0103d;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E2.m f3330a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3332c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f3336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f3337h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f3331b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0042a f3333d = new C0042a(4, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f3334e = new J(10, this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L.d f3335f = new L.d(new v[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3338i = -1;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public w(D2.c cVar) {
        this.f3330a = (E2.m) cVar;
    }

    public static final boolean a(w wVar) {
        boolean z3;
        Set set;
        synchronized (wVar.f3335f) {
            z3 = wVar.f3332c;
        }
        if (z3) {
            return false;
        }
        boolean z4 = false;
        while (true) {
            AtomicReference atomicReference = wVar.f3331b;
            Object obj = atomicReference.get();
            Set set2 = null;
            objSubList = null;
            Object objSubList = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        C0103d.z("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                while (true) {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set2 = set;
                    } else if (atomicReference.get() != obj) {
                    }
                }
            }
            if (set2 == null) {
                return z4;
            }
            synchronized (wVar.f3335f) {
                L.d dVar = wVar.f3335f;
                int i4 = dVar.f2478f;
                if (i4 > 0) {
                    Object[] objArr = dVar.f2476d;
                    int i5 = 0;
                    do {
                        z4 = ((v) objArr[i5]).b(set2) || z4;
                        i5++;
                    } while (i5 < i4);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f3335f) {
            L.d dVar = this.f3335f;
            int i4 = dVar.f2478f;
            if (i4 > 0) {
                Object[] objArr = dVar.f2476d;
                int i5 = 0;
                do {
                    v vVar = (v) objArr[i5];
                    ((p041l.A) vVar.f3322e.f30e).a();
                    vVar.f3323f.a();
                    ((p041l.A) vVar.f3328k.f30e).a();
                    vVar.f3329l.clear();
                    i5++;
                } while (i5 < i4);
            }
        }
    }

    public final void c(Object obj, D2.c cVar, D2.a aVar) {
        Object obj2;
        v vVar;
        synchronized (this.f3335f) {
            L.d dVar = this.f3335f;
            int i4 = dVar.f2478f;
            if (i4 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = dVar.f2476d;
            int i5 = 0;
            while (true) {
                obj2 = objArr[i5];
                if (((v) obj2).f3318a == cVar) {
                    break;
                }
                i5++;
                if (i5 >= i4) {
                    obj2 = null;
                    break;
                }
            }
            vVar = (v) obj2;
            if (vVar == null) {
                E2.l.c("null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>", cVar);
                E2.A.d(1, cVar);
                vVar = new v(cVar);
                dVar.c(vVar);
            }
        }
        v vVar2 = this.f3337h;
        long j4 = this.f3338i;
        if (j4 == -1 || j4 == C0103d.C()) {
            try {
                this.f3337h = vVar;
                this.f3338i = C0103d.C();
                vVar.a(obj, this.f3334e, aVar);
                return;
            } finally {
                this.f3337h = vVar2;
                this.f3338i = j4;
            }
        }
        C0103d.X("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j4 + "), currentThread={id=" + C0103d.C() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        throw null;
    }

    public final void d() {
        C0042a c0042a = this.f3333d;
        C0091h c0091h = p.f3299a;
        p.f(o.f3297g);
        synchronized (p.f3300b) {
            p.f3305g = p067r2.l.R((List) p.f3305g, c0042a);
        }
        this.f3336g = new h(c0042a);
    }
}
