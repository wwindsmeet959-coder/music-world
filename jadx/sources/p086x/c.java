package p086x;

import P0.b;
import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12231a;

    public c(float f4) {
        this.f12231a = f4;
        if (f4 < 0.0f || f4 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p086x.a
    public final float a(long j4, b bVar) {
        return (this.f12231a / 100.0f) * f.d(j4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f12231a, ((c) obj).f12231a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12231a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f12231a + "%)";
    }
}
