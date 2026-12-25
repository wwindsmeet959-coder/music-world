package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0110g0 extends T.z implements Parcelable, T.q, InterfaceC0102c0, X0 {
    public static final Parcelable.Creator<C0110g0> CREATOR = new C0106e0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J0 f2009e;

    public C0110g0(int i4) {
        J0 j4 = new J0(i4);
        if (T.p.f3299a.i() != null) {
            J0 j5 = new J0(i4);
            j5.f3234a = 1;
            j4.f3235b = j5;
        }
        this.f2009e = j4;
    }

    @Override // T.y
    public final T.A a() {
        return this.f2009e;
    }

    @Override // T.q
    public final M0 c() {
        return W.f1975i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int f() {
        return ((J0) T.p.t(this.f2009e, this)).f1909c;
    }

    @Override // T.y
    public final void g(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord", a3);
        this.f2009e = (J0) a3;
    }

    @Override // J.X0
    public Object getValue() {
        return Integer.valueOf(f());
    }

    @Override // T.y
    public final T.A h(T.A a3, T.A a4, T.A a5) {
        if (((J0) a4).f1909c == ((J0) a5).f1909c) {
            return a4;
        }
        return null;
    }

    public final void i(int i4) {
        T.i iVarK;
        J0 j4 = (J0) T.p.i(this.f2009e);
        if (j4.f1909c != i4) {
            J0 j5 = this.f2009e;
            synchronized (T.p.f3300b) {
                iVarK = T.p.k();
                ((J0) T.p.o(j5, this, iVarK, j4)).f1909c = i4;
            }
            T.p.n(iVarK, this);
        }
    }

    @Override // J.InterfaceC0102c0
    public void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((J0) T.p.i(this.f2009e)).f1909c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(f());
    }
}
