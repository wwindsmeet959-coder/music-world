package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108f0 extends T.z implements Parcelable, T.q, InterfaceC0102c0, X0 {
    public static final Parcelable.Creator<C0108f0> CREATOR = new C0106e0(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I0 f2002e;

    public C0108f0(float f4) {
        I0 i1 = new I0(f4);
        if (T.p.f3299a.i() != null) {
            I0 i4 = new I0(f4);
            i4.f3234a = 1;
            i1.f3235b = i4;
        }
        this.f2002e = i1;
    }

    @Override // T.y
    public final T.A a() {
        return this.f2002e;
    }

    @Override // T.q
    public final M0 c() {
        return W.f1975i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float f() {
        return ((I0) T.p.t(this.f2002e, this)).f1908c;
    }

    @Override // T.y
    public final void g(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord", a3);
        this.f2002e = (I0) a3;
    }

    @Override // J.X0
    public Object getValue() {
        return Float.valueOf(f());
    }

    @Override // T.y
    public final T.A h(T.A a3, T.A a4, T.A a5) {
        if (((I0) a4).f1908c == ((I0) a5).f1908c) {
            return a4;
        }
        return null;
    }

    public final void i(float f4) {
        T.i iVarK;
        I0 i1 = (I0) T.p.i(this.f2002e);
        if (i1.f1908c == f4) {
            return;
        }
        I0 i4 = this.f2002e;
        synchronized (T.p.f3300b) {
            iVarK = T.p.k();
            ((I0) T.p.o(i4, this, iVarK, i1)).f1908c = f4;
        }
        T.p.n(iVarK, this);
    }

    @Override // J.InterfaceC0102c0
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((I0) T.p.i(this.f2002e)).f1908c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeFloat(f());
    }
}
