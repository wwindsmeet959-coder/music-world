package p053o;

import J.C0103d;
import J.C0116j0;
import J.W;
import J.X0;

/* JADX INFO: renamed from: o.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0652m implements X0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0 f9373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f9374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f9375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9378i;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000e: CONSTRUCTOR 
      (r10v0 o.n0)
      (r11v0 java.lang.Object)
      (wrap o.r:?: TERNARY null = ((wrap int:0x0000: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null o.r) : (r12v0 o.r))
      (Long.MIN_VALUE long)
      (Long.MIN_VALUE long)
      false
     A[MD:(o.n0, java.lang.Object, o.r, long, long, boolean):void (m)] (LINE:1) call: o.m.<init>(o.n0, java.lang.Object, o.r, long, long, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0652m(n0 n0Var, Object obj, r rVar, int i4) {
        this(n0Var, obj, (i4 & 4) != 0 ? null : rVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // J.X0
    public final Object getValue() {
        return this.f9374e.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f9374e.getValue() + ", velocity=" + this.f9373d.f9384b.invoke(this.f9375f) + ", isRunning=" + this.f9378i + ", lastFrameTimeNanos=" + this.f9376g + ", finishedTimeNanos=" + this.f9377h + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0652m(n0 n0Var, Object obj, r rVar, long j4, long j5, boolean z3) {
        r rVarF;
        this.f9373d = n0Var;
        this.f9374e = C0103d.N(obj, W.f1975i);
        if (rVar != null) {
            rVarF = AbstractC0644e.f(rVar);
        } else {
            rVarF = (r) n0Var.f9383a.invoke(obj);
            rVarF.d();
        }
        this.f9375f = rVarF;
        this.f9376g = j4;
        this.f9377h = j5;
        this.f9378i = z3;
    }
}
