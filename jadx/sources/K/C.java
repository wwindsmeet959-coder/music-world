package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2331b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C(int i4, int i5) {
        this.f2330a = i4;
        this.f2331b = i5;
    }

    public abstract void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t);

    public String b(int i4) {
        return "IntParameter(" + i4 + ')';
    }

    public String c(int i4) {
        return "ObjectParameter(" + i4 + ')';
    }

    public final String toString() {
        String strB = E2.x.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (wrap int:?: TERNARY null = ((wrap int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r3v0 int))
      (wrap int:?: TERNARY null = ((wrap int:0x0006: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r4v0 int))
     A[MD:(int, int):void (m)] (LINE:4) call: K.C.<init>(int, int):void type: THIS */
    public /* synthetic */ C(int i4, int i5, int i6) {
        this((i6 & 1) != 0 ? 0 : i4, (i6 & 2) != 0 ? 0 : i5);
    }
}
