package J0;

import D0.C0048g;
import p090y.J0;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f2206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J0 f2207b;

    public D(C0048g c0048g, J0 j4) {
        this.f2206a = c0048g;
        this.f2207b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d4 = (D) obj;
        return E2.l.a(this.f2206a, d4.f2206a) && E2.l.a(this.f2207b, d4.f2207b);
    }

    public final int hashCode() {
        return this.f2207b.hashCode() + (this.f2206a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f2206a) + ", offsetMapping=" + this.f2207b + ')';
    }
}
