package V;

import D0.C0042a;
import J.C0127p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f3656a = new f(-1.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f3657b = new f(1.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f3658c = new e(-1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f3659d = new e(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final StackTraceElement[] f3660e = new StackTraceElement[0];

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final q b(q qVar, D2.f fVar) {
        return qVar.c(new l(fVar));
    }

    public static final q c(C0127p c0127p, q qVar) {
        if (qVar.b(m.f3687e)) {
            return qVar;
        }
        c0127p.W(1219399079);
        q qVar2 = (q) qVar.a(n.f3688a, new C0042a(5, c0127p));
        c0127p.q(false);
        return qVar2;
    }

    public static final q d(C0127p c0127p, q qVar) {
        c0127p.V(439770924);
        q qVarC = c(c0127p, qVar);
        c0127p.q(false);
        return qVarC;
    }
}
