package p049n;

import D2.c;
import E2.m;
import p053o.m0;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f9022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f9023b;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public C(c cVar, m0 m0Var) {
        this.f9022a = (m) cVar;
        this.f9023b = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c4 = (C) obj;
        return this.f9022a.equals(c4.f9022a) && this.f9023b.equals(c4.f9023b);
    }

    public final int hashCode() {
        return this.f9023b.hashCode() + (this.f9022a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f9022a + ", animationSpec=" + this.f9023b + ')';
    }
}
