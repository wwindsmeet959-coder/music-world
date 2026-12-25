package p049n;

import E2.l;
import java.util.LinkedHashMap;
import java.util.Map;
import p013d1.AbstractC0551d;
import p046m0.a;
import p067r2.u;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f9025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f9026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f9028d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E(x xVar, C c4, AbstractC0551d abstractC0551d, boolean z3, Map map) {
        this.f9025a = xVar;
        this.f9026b = c4;
        this.f9027c = z3;
        this.f9028d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e4 = (E) obj;
        return l.a(this.f9025a, e4.f9025a) && l.a(this.f9026b, e4.f9026b) && l.a(null, null) && l.a(null, null) && this.f9027c == e4.f9027c && l.a(this.f9028d, e4.f9028d);
    }

    public final int hashCode() {
        x xVar = this.f9025a;
        int iHashCode = (xVar == null ? 0 : xVar.hashCode()) * 31;
        C c4 = this.f9026b;
        return this.f9028d.hashCode() + a.b((((iHashCode + (c4 == null ? 0 : c4.hashCode())) * 31) + 0) * 961, 31, this.f9027c);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f9025a + ", slide=" + this.f9026b + ", changeSize=" + ((Object) null) + ", scale=null, hold=" + this.f9027c + ", effectsMap=" + this.f9028d + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0027: CONSTRUCTOR 
      (wrap n.x:?: TERNARY null = ((wrap int:0x0000: ARITH (r10v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null n.x) : (r5v0 n.x))
      (wrap n.C:?: TERNARY null = ((wrap int:0x0008: ARITH (r10v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null n.C) : (r6v0 n.C))
      (wrap d1.d:?: TERNARY null = ((wrap int:0x000f: ARITH (r10v0 int) & (4 int) A[WRAPPED]) == (0 int)) ? (r7v0 d1.d) : (null d1.d))
      (wrap boolean:0x001a: TERNARY null = ((wrap int:0x0015: ARITH (r10v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? false : (r8v0 boolean))
      (wrap java.util.Map:?: TERNARY null = ((wrap int:0x001b: ARITH (r10v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap java.util.Map:SGET  A[WRAPPED] (LINE:6) r2.u.d r2.u) : (r9v0 java.util.LinkedHashMap))
     A[MD:(n.x, n.C, d1.d, boolean, java.util.Map):void (m)] (LINE:7) call: n.E.<init>(n.x, n.C, d1.d, boolean, java.util.Map):void type: THIS */
    public /* synthetic */ E(x xVar, C c4, AbstractC0551d abstractC0551d, boolean z3, LinkedHashMap linkedHashMap, int i4) {
        this((i4 & 1) != 0 ? null : xVar, (i4 & 2) != 0 ? null : c4, (i4 & 4) == 0 ? abstractC0551d : null, (i4 & 16) != 0 ? false : z3, (i4 & 32) != 0 ? u.f10571d : linkedHashMap);
    }
}
