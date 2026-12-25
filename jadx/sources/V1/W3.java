package V1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f4355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4356d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public W3(String str, String str2, String str3, List list) {
        E2.l.e("query", str);
        E2.l.e("status", str2);
        E2.l.e("trackIds", list);
        this.f4353a = str;
        this.f4354b = str2;
        this.f4355c = list;
        this.f4356d = str3;
    }

    public final String a() {
        return this.f4356d;
    }

    public final String b() {
        return this.f4353a;
    }

    public final String c() {
        return this.f4354b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W3)) {
            return false;
        }
        W3 w3 = (W3) obj;
        return E2.l.a(this.f4353a, w3.f4353a) && E2.l.a(this.f4354b, w3.f4354b) && E2.l.a(this.f4355c, w3.f4355c) && E2.l.a(this.f4356d, w3.f4356d);
    }

    public final int hashCode() {
        int iC = B.j.c(this.f4355c, B.j.b(this.f4353a.hashCode() * 31, 31, this.f4354b), 31);
        String str = this.f4356d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchUiState(query=");
        sb.append(this.f4353a);
        sb.append(", status=");
        sb.append(this.f4354b);
        sb.append(", trackIds=");
        sb.append(this.f4355c);
        sb.append(", error=");
        return B.j.n(sb, this.f4356d, ")");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (r4v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? ("") : (r2v0 java.lang.String))
      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0006: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("idle") : (r3v0 java.lang.String))
      (null java.lang.String)
      (wrap r2.t:0x000c: SGET  A[WRAPPED] (LINE:8) r2.t.d r2.t)
     A[MD:(java.lang.String, java.lang.String, java.lang.String, java.util.List):void (m)] (LINE:9) call: V1.W3.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List):void type: THIS */
    public /* synthetic */ W3(String str, String str2, int i4) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "idle" : str2, null, p067r2.t.f10570d);
    }
}
