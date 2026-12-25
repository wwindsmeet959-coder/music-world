package p009c0;

import T2.I;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class S extends AbstractC0514p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7255e;

    public S(long j4) {
        this.f7255e = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof S) {
            return C0518u.d(this.f7255e, ((S) obj).f7255e);
        }
        return false;
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        return Long.hashCode(this.f7255e);
    }

    @Override // p009c0.AbstractC0514p
    public final void l(float f4, long j4, I i4) {
        i4.c(1.0f);
        long jC = this.f7255e;
        if (f4 != 1.0f) {
            jC = C0518u.c(C0518u.e(jC) * f4, jC);
        }
        i4.e(jC);
        if (((Shader) i4.f3431c) != null) {
            i4.h(null);
        }
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C0518u.j(this.f7255e)) + ')';
    }
}
