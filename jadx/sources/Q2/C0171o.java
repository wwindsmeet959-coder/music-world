package Q2;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Q2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0171o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0161e f2975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D2.f f2976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f2978e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0171o(Object obj, C0161e c0161e, D2.f fVar, Object obj2, Throwable th) {
        this.f2974a = obj;
        this.f2975b = c0161e;
        this.f2976c = fVar;
        this.f2977d = obj2;
        this.f2978e = th;
    }

    public static C0171o a(C0171o c0171o, C0161e c0161e, CancellationException cancellationException, int i4) {
        Object obj = c0171o.f2974a;
        if ((i4 & 2) != 0) {
            c0161e = c0171o.f2975b;
        }
        C0161e c0161e2 = c0161e;
        D2.f fVar = c0171o.f2976c;
        Object obj2 = c0171o.f2977d;
        Throwable th = cancellationException;
        if ((i4 & 16) != 0) {
            th = c0171o.f2978e;
        }
        c0171o.getClass();
        return new C0171o(obj, c0161e2, fVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0171o)) {
            return false;
        }
        C0171o c0171o = (C0171o) obj;
        return E2.l.a(this.f2974a, c0171o.f2974a) && E2.l.a(this.f2975b, c0171o.f2975b) && E2.l.a(this.f2976c, c0171o.f2976c) && E2.l.a(this.f2977d, c0171o.f2977d) && E2.l.a(this.f2978e, c0171o.f2978e);
    }

    public final int hashCode() {
        Object obj = this.f2974a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0161e c0161e = this.f2975b;
        int iHashCode2 = (iHashCode + (c0161e == null ? 0 : c0161e.hashCode())) * 31;
        D2.f fVar = this.f2976c;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Object obj2 = this.f2977d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f2978e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2974a + ", cancelHandler=" + this.f2975b + ", onCancellation=" + this.f2976c + ", idempotentResume=" + this.f2977d + ", cancelCause=" + this.f2978e + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0019: CONSTRUCTOR 
      (r9v0 java.lang.Object)
      (wrap Q2.e:?: TERNARY null = ((wrap int:0x0000: ARITH (r13v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null Q2.e) : (r10v0 Q2.e))
      (wrap D2.f:?: TERNARY null = ((wrap int:0x0008: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null D2.f) : (r11v0 D2.f))
      (wrap java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
      (wrap java.util.concurrent.CancellationException:?: TERNARY null = ((wrap int:0x000f: ARITH (r13v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.util.concurrent.CancellationException) : (r12v0 java.util.concurrent.CancellationException))
     A[MD:(java.lang.Object, Q2.e, D2.f, java.lang.Object, java.lang.Throwable):void (m)] (LINE:7) call: Q2.o.<init>(java.lang.Object, Q2.e, D2.f, java.lang.Object, java.lang.Throwable):void type: THIS */
    public /* synthetic */ C0171o(Object obj, C0161e c0161e, D2.f fVar, CancellationException cancellationException, int i4) {
        this(obj, (i4 & 2) != 0 ? null : c0161e, (i4 & 4) != 0 ? null : fVar, (Object) null, (i4 & 16) != 0 ? null : cancellationException);
    }
}
