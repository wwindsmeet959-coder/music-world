package p080v;

import B1.c;
import P0.k;
import p054o0.h;
import p065r.T;
import p069s0.AbstractC0757f;
import p069s0.W;
import p073t0.e;
import p073t0.g;
import p076u.f;

/* JADX INFO: renamed from: v.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0855p implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0853n f11643f = new C0853n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f11644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f11645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f11647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T f11648e;

    public C0855p(f fVar, h hVar, boolean z3, k kVar, T t4) {
        this.f11644a = fVar;
        this.f11645b = hVar;
        this.f11646c = z3;
        this.f11647d = kVar;
        this.f11648e = t4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public final boolean f(C0852m c0852m, int i4) {
        boolean z3;
        boolean zF = W.f(i4, 5) ? true : W.f(i4, 6);
        T t4 = this.f11648e;
        if (!zF) {
            if (!(W.f(i4, 3) ? true : W.f(i4, 4))) {
                if (!(W.f(i4, 1) ? true : W.f(i4, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                }
            } else if (t4 == T.f10318d) {
                z3 = true;
            }
            z3 = false;
        } else if (t4 == T.f10319e) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return false;
        }
        if (g(i4)) {
            if (c0852m.f11639b < this.f11644a.f10976a.g().f11049m - 1) {
                return true;
            }
        } else if (c0852m.f11638a > 0) {
            return true;
        }
        return false;
    }

    public final boolean g(int i4) {
        if (!W.f(i4, 1)) {
            if (W.f(i4, 2)) {
                return true;
            }
            boolean zF = W.f(i4, 5);
            boolean z3 = this.f11646c;
            if (!zF) {
                if (!W.f(i4, 6)) {
                    boolean zF2 = W.f(i4, 3);
                    k kVar = this.f11647d;
                    if (zF2) {
                        int iOrdinal = kVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw new c();
                            }
                            if (!z3) {
                                return true;
                            }
                        }
                    } else {
                        if (!W.f(i4, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int iOrdinal2 = kVar.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw new c();
                            }
                        } else if (!z3) {
                            return true;
                        }
                    }
                } else if (!z3) {
                    return true;
                }
            }
            return z3;
        }
        return false;
    }

    @Override // p073t0.e
    public final g getKey() {
        return AbstractC0757f.f10653a;
    }

    @Override // p073t0.e
    public final Object getValue() {
        return this;
    }
}
