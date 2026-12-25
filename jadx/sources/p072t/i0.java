package p072t;

import E2.l;
import P0.k;
import p069s0.J;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f10865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f10866b;

    public i0(l0 l0Var, l0 l0Var2) {
        this.f10865a = l0Var;
        this.f10866b = l0Var2;
    }

    @Override // p072t.l0
    public final int a(J j4) {
        return Math.max(this.f10865a.a(j4), this.f10866b.a(j4));
    }

    @Override // p072t.l0
    public final int b(J j4) {
        return Math.max(this.f10865a.b(j4), this.f10866b.b(j4));
    }

    @Override // p072t.l0
    public final int c(J j4, k kVar) {
        return Math.max(this.f10865a.c(j4, kVar), this.f10866b.c(j4, kVar));
    }

    @Override // p072t.l0
    public final int d(J j4, k kVar) {
        return Math.max(this.f10865a.d(j4, kVar), this.f10866b.d(j4, kVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return l.a(i0Var.f10865a, this.f10865a) && l.a(i0Var.f10866b, this.f10866b);
    }

    public final int hashCode() {
        return (this.f10866b.hashCode() * 31) + this.f10865a.hashCode();
    }

    public final String toString() {
        return "(" + this.f10865a + " ∪ " + this.f10866b + ')';
    }
}
