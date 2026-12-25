package p012d0;

import E2.l;
import p046m0.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7417c;

    public c(String str, int i4, long j4) {
        this.f7415a = str;
        this.f7416b = j4;
        this.f7417c = i4;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i4 < -1 || i4 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i4);

    public abstract float b(int i4);

    public boolean c() {
        return false;
    }

    public abstract long d(float f4, float f5, float f6);

    public abstract float e(float f4, float f5, float f6);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f7417c == cVar.f7417c && l.a(this.f7415a, cVar.f7415a)) {
            return b.a(this.f7416b, cVar.f7416b);
        }
        return false;
    }

    public abstract long f(float f4, float f5, float f6, float f7, c cVar);

    public int hashCode() {
        int iHashCode = this.f7415a.hashCode() * 31;
        int i4 = b.f7414e;
        return a.c(iHashCode, this.f7416b, 31) + this.f7417c;
    }

    public final String toString() {
        return this.f7415a + " (id=" + this.f7417c + ", model=" + ((Object) b.b(this.f7416b)) + ')';
    }
}
