package p090y;

import D2.a;
import E2.l;
import J.F;
import J0.D;
import androidx.media3.common.util.Log;
import p053o.AbstractC0649j;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0769s;
import p069s0.J;
import p069s0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class S implements InterfaceC0769s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0 f12361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f12363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f12364d;

    public S(B0 b4, int i4, D d4, a aVar) {
        this.f12361a = b4;
        this.f12362b = i4;
        this.f12363c = d4;
        this.f12364d = aVar;
    }

    @Override // p069s0.InterfaceC0769s
    public final I e(J j4, G g4, long j5) {
        Q qC = g4.c(g4.i0(P0.a.g(j5)) < P0.a.h(j5) ? j5 : P0.a.a(j5, 0, Log.LOG_LEVEL_OFF, 0, 0, 13));
        int iMin = Math.min(qC.f10624d, P0.a.h(j5));
        return j4.R(iMin, qC.f10625e, u.f10571d, new F(iMin, 4, j4, this, qC));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s3 = (S) obj;
        return l.a(this.f12361a, s3.f12361a) && this.f12362b == s3.f12362b && l.a(this.f12363c, s3.f12363c) && l.a(this.f12364d, s3.f12364d);
    }

    public final int hashCode() {
        return this.f12364d.hashCode() + ((this.f12363c.hashCode() + AbstractC0649j.a(this.f12362b, this.f12361a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f12361a + ", cursorOffset=" + this.f12362b + ", transformedText=" + this.f12363c + ", textLayoutResultProvider=" + this.f12364d + ')';
    }
}
