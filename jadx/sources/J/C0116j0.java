package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: J.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0116j0 extends T.z implements Parcelable, T.q {
    public static final Parcelable.Creator<C0116j0> CREATOR = new C0114i0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0 f2016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public L0 f2017f;

    public C0116j0(Object obj, M0 m4) {
        this.f2016e = m4;
        L0 l4 = new L0(obj);
        if (T.p.f3299a.i() != null) {
            L0 l5 = new L0(obj);
            l5.f3234a = 1;
            l4.f3235b = l5;
        }
        this.f2017f = l4;
    }

    @Override // T.y
    public final T.A a() {
        return this.f2017f;
    }

    @Override // T.q
    public final M0 c() {
        return this.f2016e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // T.y
    public final void g(T.A a3) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>", a3);
        this.f2017f = (L0) a3;
    }

    @Override // J.X0
    public final Object getValue() {
        return ((L0) T.p.t(this.f2017f, this)).f1915c;
    }

    @Override // T.y
    public final T.A h(T.A a3, T.A a4, T.A a5) {
        if (this.f2016e.a(((L0) a4).f1915c, ((L0) a5).f1915c)) {
            return a4;
        }
        return null;
    }

    @Override // J.InterfaceC0102c0
    public final void setValue(Object obj) {
        T.i iVarK;
        L0 l4 = (L0) T.p.i(this.f2017f);
        if (this.f2016e.a(l4.f1915c, obj)) {
            return;
        }
        L0 l5 = this.f2017f;
        synchronized (T.p.f3300b) {
            iVarK = T.p.k();
            ((L0) T.p.o(l5, this, iVarK, l4)).f1915c = obj;
        }
        T.p.n(iVarK, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((L0) T.p.i(this.f2017f)).f1915c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int i5;
        parcel.writeValue(getValue());
        W w3 = W.f1972f;
        M0 m4 = this.f2016e;
        if (E2.l.a(m4, w3)) {
            i5 = 0;
        } else if (E2.l.a(m4, W.f1975i)) {
            i5 = 1;
        } else {
            if (!E2.l.a(m4, W.f1973g)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i5 = 2;
        }
        parcel.writeInt(i5);
    }
}
