package C;

/* JADX INFO: renamed from: C.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0033q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0032p f521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0032p f522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f523c;

    public C0033q(C0032p c0032p, C0032p c0032p2, boolean z3) {
        this.f521a = c0032p;
        this.f522b = c0032p2;
        this.f523c = z3;
    }

    public static C0033q a(C0033q c0033q, C0032p c0032p, C0032p c0032p2, boolean z3, int i4) {
        if ((i4 & 1) != 0) {
            c0032p = c0033q.f521a;
        }
        if ((i4 & 2) != 0) {
            c0032p2 = c0033q.f522b;
        }
        c0033q.getClass();
        return new C0033q(c0032p, c0032p2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0033q)) {
            return false;
        }
        C0033q c0033q = (C0033q) obj;
        return E2.l.a(this.f521a, c0033q.f521a) && E2.l.a(this.f522b, c0033q.f522b) && this.f523c == c0033q.f523c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f523c) + ((this.f522b.hashCode() + (this.f521a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.f521a + ", end=" + this.f522b + ", handlesCrossed=" + this.f523c + ')';
    }
}
