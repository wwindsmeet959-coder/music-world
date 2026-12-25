package Q0;

import E2.l;
import I0.E;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f2894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f2895b;

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f2894a = fArr;
        this.f2895b = fArr2;
    }

    @Override // Q0.a
    public final float a(float f4) {
        return E.g(f4, this.f2895b, this.f2894a);
    }

    @Override // Q0.a
    public final float b(float f4) {
        return E.g(f4, this.f2894a, this.f2895b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f2894a, cVar.f2894a) && Arrays.equals(this.f2895b, cVar.f2895b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2895b) + (Arrays.hashCode(this.f2894a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f2894a);
        l.d("toString(this)", string);
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f2895b);
        l.d("toString(this)", string2);
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
