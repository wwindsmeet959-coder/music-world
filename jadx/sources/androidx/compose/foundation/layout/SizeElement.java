package androidx.compose.foundation.layout;

import P0.e;
import V.p;
import p072t.h0;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5759e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SizeElement(float f4, float f5, float f6, float f7, boolean z3) {
        this.f5755a = f4;
        this.f5756b = f5;
        this.f5757c = f6;
        this.f5758d = f7;
        this.f5759e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return e.a(this.f5755a, sizeElement.f5755a) && e.a(this.f5756b, sizeElement.f5756b) && e.a(this.f5757c, sizeElement.f5757c) && e.a(this.f5758d, sizeElement.f5758d) && this.f5759e == sizeElement.f5759e;
    }

    @Override // p077u0.S
    public final p f() {
        h0 h0Var = new h0();
        h0Var.f10854q = this.f5755a;
        h0Var.f10855r = this.f5756b;
        h0Var.f10856s = this.f5757c;
        h0Var.f10857t = this.f5758d;
        h0Var.f10858u = this.f5759e;
        return h0Var;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        h0 h0Var = (h0) pVar;
        h0Var.f10854q = this.f5755a;
        h0Var.f10855r = this.f5756b;
        h0Var.f10856s = this.f5757c;
        h0Var.f10857t = this.f5758d;
        h0Var.f10858u = this.f5759e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5759e) + p046m0.a.a(this.f5758d, p046m0.a.a(this.f5757c, p046m0.a.a(this.f5756b, Float.hashCode(this.f5755a) * 31, 31), 31), 31);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0020: CONSTRUCTOR 
      (wrap float:?: TERNARY null = ((wrap int:0x0000: ARITH (r13v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (Float.NaN float) : (r9v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x0009: ARITH (r13v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (Float.NaN float) : (r10v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x0010: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (Float.NaN float) : (r11v0 float))
      (wrap float:?: TERNARY null = ((wrap int:0x0017: ARITH (r13v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (Float.NaN float) : (r12v0 float))
      true
     A[MD:(float, float, float, float, boolean):void (m)] (LINE:7) call: androidx.compose.foundation.layout.SizeElement.<init>(float, float, float, float, boolean):void type: THIS */
    public /* synthetic */ SizeElement(float f4, float f5, float f6, float f7, int i4) {
        this((i4 & 1) != 0 ? Float.NaN : f4, (i4 & 2) != 0 ? Float.NaN : f5, (i4 & 4) != 0 ? Float.NaN : f6, (i4 & 8) != 0 ? Float.NaN : f7, true);
    }
}
