package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6116b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(Unsafe unsafe, int i4) {
        super(unsafe);
        this.f6116b = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final boolean c(long j4, Object obj) {
        switch (this.f6116b) {
            case 0:
                if (r0.f6134g) {
                    if (r0.h(j4, obj) == 0) {
                        return false;
                    }
                } else if (r0.i(j4, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (r0.f6134g) {
                    if (r0.h(j4, obj) == 0) {
                        return false;
                    }
                } else if (r0.i(j4, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final byte d(long j4, Object obj) {
        switch (this.f6116b) {
            case 0:
                return r0.f6134g ? r0.h(j4, obj) : r0.i(j4, obj);
            default:
                return r0.f6134g ? r0.h(j4, obj) : r0.i(j4, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final double e(long j4, Object obj) {
        switch (this.f6116b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(h(j4, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final float f(long j4, Object obj) {
        switch (this.f6116b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(g(j4, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final void k(Object obj, long j4, boolean z3) {
        switch (this.f6116b) {
            case 0:
                if (!r0.f6134g) {
                    r0.p(obj, j4, z3 ? (byte) 1 : (byte) 0);
                } else {
                    r0.o(obj, j4, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!r0.f6134g) {
                    r0.p(obj, j4, z3 ? (byte) 1 : (byte) 0);
                } else {
                    r0.o(obj, j4, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final void l(Object obj, long j4, byte b4) {
        switch (this.f6116b) {
            case 0:
                if (!r0.f6134g) {
                    r0.p(obj, j4, b4);
                } else {
                    r0.o(obj, j4, b4);
                }
                break;
            default:
                if (!r0.f6134g) {
                    r0.p(obj, j4, b4);
                } else {
                    r0.o(obj, j4, b4);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final void m(Object obj, long j4, double d4) {
        switch (this.f6116b) {
            case 0:
                p(obj, j4, Double.doubleToLongBits(d4));
                break;
            default:
                p(obj, j4, Double.doubleToLongBits(d4));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final void n(Object obj, long j4, float f4) {
        switch (this.f6116b) {
            case 0:
                o(Float.floatToIntBits(f4), j4, obj);
                break;
            default:
                o(Float.floatToIntBits(f4), j4, obj);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.q0
    public final boolean s() {
        switch (this.f6116b) {
        }
        return false;
    }
}
