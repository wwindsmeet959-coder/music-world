package p072t;

import E2.l;
import P0.k;
import p069s0.J;

/* JADX INFO: loaded from: classes.dex */
public final class A implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0777a f10733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f10734b;

    public A(C0777a c0777a, l0 l0Var) {
        this.f10733a = c0777a;
        this.f10734b = l0Var;
    }

    @Override // p072t.l0
    public final int a(J j4) {
        int iA = this.f10733a.e().f5236b - this.f10734b.a(j4);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // p072t.l0
    public final int b(J j4) {
        int iB = this.f10733a.e().f5238d - this.f10734b.b(j4);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // p072t.l0
    public final int c(J j4, k kVar) {
        int iC = this.f10733a.e().f5237c - this.f10734b.c(j4, kVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // p072t.l0
    public final int d(J j4, k kVar) {
        int iD = this.f10733a.e().f5235a - this.f10734b.d(j4, kVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        return l.a(a3.f10733a, this.f10733a) && l.a(a3.f10734b, this.f10734b);
    }

    public final int hashCode() {
        return this.f10734b.hashCode() + (this.f10733a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f10733a + " - " + this.f10734b + ')';
    }
}
