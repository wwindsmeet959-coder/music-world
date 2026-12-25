package p072t;

import E2.l;
import P0.a;
import p069s0.a0;

/* JADX INFO: renamed from: t.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0795t implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f10928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10929b;

    public C0795t(a0 a0Var, long j4) {
        this.f10928a = a0Var;
        this.f10929b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0795t)) {
            return false;
        }
        C0795t c0795t = (C0795t) obj;
        return l.a(this.f10928a, c0795t.f10928a) && a.b(this.f10929b, c0795t.f10929b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f10929b) + (this.f10928a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f10928a + ", constraints=" + ((Object) a.l(this.f10929b)) + ')';
    }
}
