package p053o;

import E2.l;
import k3.d;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public final class S implements InterfaceC0664z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9219c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public S(float f4, float f5, Object obj) {
        this.f9217a = f4;
        this.f9218b = f5;
        this.f9219c = obj;
    }

    @Override // p053o.InterfaceC0651l
    public final p0 a(n0 n0Var) {
        Object obj = this.f9219c;
        return new d(this.f9217a, this.f9218b, obj == null ? null : (r) n0Var.f9383a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof S)) {
            return false;
        }
        S s3 = (S) obj;
        return s3.f9217a == this.f9217a && s3.f9218b == this.f9218b && l.a(s3.f9219c, this.f9219c);
    }

    public final int hashCode() {
        Object obj = this.f9219c;
        return Float.hashCode(this.f9218b) + a.a(this.f9217a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR (1.0f float), (1500.0f float), (r3v0 java.lang.Object) A[MD:(float, float, java.lang.Object):void (m)] (LINE:5) call: o.S.<init>(float, float, java.lang.Object):void type: THIS */
    public /* synthetic */ S(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
