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
public final class K0 implements InterfaceC0769s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0 f12337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f12339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f12340d;

    public K0(B0 b4, int i4, D d4, a aVar) {
        this.f12337a = b4;
        this.f12338b = i4;
        this.f12339c = d4;
        this.f12340d = aVar;
    }

    @Override // p069s0.InterfaceC0769s
    public final I e(J j4, G g4, long j5) {
        Q qC = g4.c(P0.a.a(j5, 0, 0, 0, Log.LOG_LEVEL_OFF, 7));
        int iMin = Math.min(qC.f10625e, P0.a.g(j5));
        return j4.R(qC.f10624d, iMin, u.f10571d, new F(iMin, 5, j4, this, qC));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k4 = (K0) obj;
        return l.a(this.f12337a, k4.f12337a) && this.f12338b == k4.f12338b && l.a(this.f12339c, k4.f12339c) && l.a(this.f12340d, k4.f12340d);
    }

    public final int hashCode() {
        return this.f12340d.hashCode() + ((this.f12339c.hashCode() + AbstractC0649j.a(this.f12338b, this.f12337a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f12337a + ", cursorOffset=" + this.f12338b + ", transformedText=" + this.f12339c + ", textLayoutResultProvider=" + this.f12340d + ')';
    }
}
