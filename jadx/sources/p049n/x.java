package p049n;

import E2.l;
import p053o.InterfaceC0664z;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0664z f9107b;

    public x(float f4, InterfaceC0664z interfaceC0664z) {
        this.f9106a = f4;
        this.f9107b = interfaceC0664z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Float.compare(this.f9106a, xVar.f9106a) == 0 && l.a(this.f9107b, xVar.f9107b);
    }

    public final int hashCode() {
        return this.f9107b.hashCode() + (Float.hashCode(this.f9106a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f9106a + ", animationSpec=" + this.f9107b + ')';
    }
}
