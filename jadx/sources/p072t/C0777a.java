package p072t;

import B.j;
import J.C0103d;
import J.C0116j0;
import J.W;
import P0.k;
import X0.c;
import p013d1.N;
import p069s0.J;

/* JADX INFO: renamed from: t.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0777a implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0116j0 f10834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0116j0 f10835d;

    public C0777a(int i4, String str) {
        this.f10832a = i4;
        this.f10833b = str;
        c cVar = c.f5234e;
        W w3 = W.f1975i;
        this.f10834c = C0103d.N(cVar, w3);
        this.f10835d = C0103d.N(Boolean.TRUE, w3);
    }

    @Override // p072t.l0
    public final int a(J j4) {
        return e().f5236b;
    }

    @Override // p072t.l0
    public final int b(J j4) {
        return e().f5238d;
    }

    @Override // p072t.l0
    public final int c(J j4, k kVar) {
        return e().f5237c;
    }

    @Override // p072t.l0
    public final int d(J j4, k kVar) {
        return e().f5235a;
    }

    public final c e() {
        return (c) this.f10834c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0777a) {
            return this.f10832a == ((C0777a) obj).f10832a;
        }
        return false;
    }

    public final void f(N n4, int i4) {
        int i5 = this.f10832a;
        if (i4 == 0 || (i4 & i5) != 0) {
            this.f10834c.setValue(n4.f7516a.f(i5));
            this.f10835d.setValue(Boolean.valueOf(n4.f7516a.o(i5)));
        }
    }

    public final int hashCode() {
        return this.f10832a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10833b);
        sb.append('(');
        sb.append(e().f5235a);
        sb.append(", ");
        sb.append(e().f5236b);
        sb.append(", ");
        sb.append(e().f5237c);
        sb.append(", ");
        return j.l(sb, e().f5238d, ')');
    }
}
