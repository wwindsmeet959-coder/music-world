package V1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4152c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Q3(String str, String str2, List list) {
        E2.l.e("status", str);
        E2.l.e("ids", list);
        this.f4150a = str;
        this.f4151b = list;
        this.f4152c = str2;
    }

    public final List a() {
        return this.f4151b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q3)) {
            return false;
        }
        Q3 q4 = (Q3) obj;
        return E2.l.a(this.f4150a, q4.f4150a) && E2.l.a(this.f4151b, q4.f4151b) && E2.l.a(this.f4152c, q4.f4152c);
    }

    public final int hashCode() {
        int iC = B.j.c(this.f4151b, this.f4150a.hashCode() * 31, 31);
        String str = this.f4152c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecState(status=");
        sb.append(this.f4150a);
        sb.append(", ids=");
        sb.append(this.f4151b);
        sb.append(", error=");
        return B.j.n(sb, this.f4152c, ")");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR ("idle"), (null java.lang.String), (wrap r2.t:0x0000: SGET  A[WRAPPED] (LINE:5) r2.t.d r2.t) A[MD:(java.lang.String, java.lang.String, java.util.List):void (m)] (LINE:6) call: V1.Q3.<init>(java.lang.String, java.lang.String, java.util.List):void type: THIS */
    public /* synthetic */ Q3() {
        this("idle", null, p067r2.t.f10570d);
    }
}
