package S0;

import J.C0146z;
import androidx.media3.session.MediaUtils;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3152e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x(boolean z3, int i4) {
        this((i4 & 1) != 0 ? false : z3, true, true, 1, true, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f3148a == xVar.f3148a && this.f3149b == xVar.f3149b && this.f3150c == xVar.f3150c && this.f3151d == xVar.f3151d && this.f3152e == xVar.f3152e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b(this.f3148a * 31, 31, this.f3149b), 31, this.f3150c), 31, this.f3151d), 31, this.f3152e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public x(boolean z3, boolean z4, boolean z5, int i4, boolean z6, boolean z7) {
        C0146z c0146z = k.f3114a;
        int i5 = !z3 ? 262152 : MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES;
        i5 = i4 == 2 ? i5 | 8192 : i5;
        i5 = z7 ? i5 : i5 | 512;
        boolean z8 = i4 == 1;
        this.f3148a = i5;
        this.f3149b = z8;
        this.f3150c = z4;
        this.f3151d = z5;
        this.f3152e = z6;
    }
}
