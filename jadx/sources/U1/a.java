package U1;

import java.util.List;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3545f;

    public a(float f4, float f5, List list, int i4, boolean z3, boolean z4) {
        E2.l.e("supportedRates", list);
        this.f3540a = f4;
        this.f3541b = f5;
        this.f3542c = list;
        this.f3543d = i4;
        this.f3544e = z3;
        this.f3545f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f3540a, aVar.f3540a) == 0 && Float.compare(this.f3541b, aVar.f3541b) == 0 && E2.l.a(this.f3542c, aVar.f3542c) && this.f3543d == aVar.f3543d && this.f3544e == aVar.f3544e && this.f3545f == aVar.f3545f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3545f) + p046m0.a.b(AbstractC0649j.a(this.f3543d, B.j.c(this.f3542c, p046m0.a.a(this.f3541b, Float.hashCode(this.f3540a) * 31, 31), 31), 31), 31, this.f3544e);
    }

    public final String toString() {
        return "DeviceSignals(currentRefreshRate=" + this.f3540a + ", maxSupportedRefreshRate=" + this.f3541b + ", supportedRates=" + this.f3542c + ", thermalStatus=" + this.f3543d + ", powerSave=" + this.f3544e + ", lowRam=" + this.f3545f + ")";
    }
}
