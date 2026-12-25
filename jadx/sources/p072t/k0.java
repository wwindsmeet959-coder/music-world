package p072t;

import B.j;
import E2.l;
import J.C0103d;
import J.C0116j0;
import J.W;
import P0.k;
import p069s0.J;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0116j0 f10873b;

    public k0(U u4, String str) {
        this.f10872a = str;
        this.f10873b = C0103d.N(u4, W.f1975i);
    }

    @Override // p072t.l0
    public final int a(J j4) {
        return e().f10813b;
    }

    @Override // p072t.l0
    public final int b(J j4) {
        return e().f10815d;
    }

    @Override // p072t.l0
    public final int c(J j4, k kVar) {
        return e().f10814c;
    }

    @Override // p072t.l0
    public final int d(J j4, k kVar) {
        return e().f10812a;
    }

    public final U e() {
        return (U) this.f10873b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            return l.a(e(), ((k0) obj).e());
        }
        return false;
    }

    public final void f(U u4) {
        this.f10873b.setValue(u4);
    }

    public final int hashCode() {
        return this.f10872a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10872a);
        sb.append("(left=");
        sb.append(e().f10812a);
        sb.append(", top=");
        sb.append(e().f10813b);
        sb.append(", right=");
        sb.append(e().f10814c);
        sb.append(", bottom=");
        return j.l(sb, e().f10815d, ')');
    }
}
