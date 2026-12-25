package D0;

import p053o.AbstractC0649j;

/* JADX INFO: renamed from: D0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0044c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f645d;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0008: CONSTRUCTOR 
      (r4v0 java.lang.Object)
      (r1v0 int)
      (wrap int:?: TERNARY null = ((wrap int:0x0000: ARITH (r3v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (Integer.MIN_VALUE int) : (r2v0 int))
      ("")
     A[MD:(java.lang.Object, int, int, java.lang.String):void (m)] (LINE:1) call: D0.c.<init>(java.lang.Object, int, int, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0044c(int i4, int i5, int i6, Object obj) {
        this(obj, i4, (i6 & 4) != 0 ? Integer.MIN_VALUE : i5, "");
    }

    public final C0046e a(int i4) {
        int i5 = this.f644c;
        if (i5 != Integer.MIN_VALUE) {
            i4 = i5;
        }
        if (i4 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first");
        }
        return new C0046e(this.f642a, this.f643b, i4, this.f645d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0044c)) {
            return false;
        }
        C0044c c0044c = (C0044c) obj;
        return E2.l.a(this.f642a, c0044c.f642a) && this.f643b == c0044c.f643b && this.f644c == c0044c.f644c && E2.l.a(this.f645d, c0044c.f645d);
    }

    public final int hashCode() {
        Object obj = this.f642a;
        return this.f645d.hashCode() + AbstractC0649j.a(this.f644c, AbstractC0649j.a(this.f643b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.f642a);
        sb.append(", start=");
        sb.append(this.f643b);
        sb.append(", end=");
        sb.append(this.f644c);
        sb.append(", tag=");
        return B.j.m(sb, this.f645d, ')');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0044c(Object obj, int i4, int i5, String str) {
        this.f642a = obj;
        this.f643b = i4;
        this.f644c = i5;
        this.f645d = str;
    }
}
