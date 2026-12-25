package p086x;

import P0.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12230a;

    public b(float f4) {
        this.f12230a = f4;
    }

    @Override // p086x.a
    public final float a(long j4, P0.b bVar) {
        return bVar.E(this.f12230a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && e.a(this.f12230a, ((b) obj).f12230a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f12230a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f12230a + ".dp)";
    }
}
