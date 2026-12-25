package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0112h0 extends T.z implements Parcelable, T.q, InterfaceC0102c0, X0 {
    public static final Parcelable.Creator<C0112h0> CREATOR = new C0106e0(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K0 f2013e;

    public C0112h0(long j4) {
        K0 k4 = new K0(j4);
        if (T.p.f3299a.i() != null) {
            K0 k5 = new K0(j4);
            k5.f3234a = 1;
            k4.f3235b = k5;
        }
        this.f2013e = k4;
    }

    @Override // T.y
    public final T.A a() {
        return this.f2013e;
    }

    @Override // T.q
    public final M0 c() {
        return W.f1975i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long f() {
        return ((K0) T.p.t(this.f2013e, this)).f1911c;
    }

    @Override // T.y
    public final void g(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord", a3);
        this.f2013e = (K0) a3;
    }

    @Override // J.X0
    public Object getValue() {
        return Long.valueOf(f());
    }

    @Override // T.y
    public final T.A h(T.A a3, T.A a4, T.A a5) {
        if (((K0) a4).f1911c == ((K0) a5).f1911c) {
            return a4;
        }
        return null;
    }

    public final void i(long j4) {
        T.i iVarK;
        K0 k4 = (K0) T.p.i(this.f2013e);
        if (k4.f1911c != j4) {
            K0 k5 = this.f2013e;
            synchronized (T.p.f3300b) {
                iVarK = T.p.k();
                ((K0) T.p.o(k5, this, iVarK, k4)).f1911c = j4;
            }
            T.p.n(iVarK, this);
        }
    }

    @Override // J.InterfaceC0102c0
    public void setValue(Object obj) {
        i(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((K0) T.p.i(this.f2013e)).f1911c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(f());
    }
}
