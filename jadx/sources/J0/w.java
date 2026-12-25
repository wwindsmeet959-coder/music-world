package J0;

import D0.C0048g;
import D0.I;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f2271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f2273c;

    static {
        A.A a3 = S.o.f3082a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public w(C0048g c0048g, long j4, I i4) {
        this.f2271a = c0048g;
        this.f2272b = p046m0.d.w(c0048g.f655a.length(), j4);
        this.f2273c = i4 != null ? new I(p046m0.d.w(c0048g.f655a.length(), i4.f627a)) : null;
    }

    public static w a(w wVar, C0048g c0048g, long j4, int i4) {
        if ((i4 & 1) != 0) {
            c0048g = wVar.f2271a;
        }
        if ((i4 & 2) != 0) {
            j4 = wVar.f2272b;
        }
        I i5 = (i4 & 4) != 0 ? wVar.f2273c : null;
        wVar.getClass();
        return new w(c0048g, j4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return I.a(this.f2272b, wVar.f2272b) && E2.l.a(this.f2273c, wVar.f2273c) && E2.l.a(this.f2271a, wVar.f2271a);
    }

    public final int hashCode() {
        int iHashCode = this.f2271a.hashCode() * 31;
        int i4 = I.f626c;
        int iC = p046m0.a.c(iHashCode, this.f2272b, 31);
        I i5 = this.f2273c;
        return iC + (i5 != null ? Long.hashCode(i5.f627a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f2271a) + "', selection=" + ((Object) I.g(this.f2272b)) + ", composition=" + this.f2273c + ')';
    }

    public w(String str, int i4, long j4) {
        this(new C0048g((i4 & 1) != 0 ? "" : str, null, 6), (i4 & 2) != 0 ? I.f625b : j4, (I) null);
    }
}
