package p005b0;

import E1.b;
import p046m0.a;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7073h;

    static {
        long j4 = a.f7054a;
        l.f(a.b(j4), a.c(j4));
    }

    public e(float f4, float f5, float f6, float f7, long j4, long j5, long j6, long j7) {
        this.f7066a = f4;
        this.f7067b = f5;
        this.f7068c = f6;
        this.f7069d = f7;
        this.f7070e = j4;
        this.f7071f = j5;
        this.f7072g = j6;
        this.f7073h = j7;
    }

    public final float a() {
        return this.f7069d - this.f7067b;
    }

    public final float b() {
        return this.f7068c - this.f7066a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f7066a, eVar.f7066a) == 0 && Float.compare(this.f7067b, eVar.f7067b) == 0 && Float.compare(this.f7068c, eVar.f7068c) == 0 && Float.compare(this.f7069d, eVar.f7069d) == 0 && a.a(this.f7070e, eVar.f7070e) && a.a(this.f7071f, eVar.f7071f) && a.a(this.f7072g, eVar.f7072g) && a.a(this.f7073h, eVar.f7073h);
    }

    public final int hashCode() {
        int iA = a.a(this.f7069d, a.a(this.f7068c, a.a(this.f7067b, Float.hashCode(this.f7066a) * 31, 31), 31), 31);
        int i4 = a.f7055b;
        return Long.hashCode(this.f7073h) + a.c(a.c(a.c(iA, this.f7070e, 31), this.f7071f, 31), this.f7072g, 31);
    }

    public final String toString() {
        String str = b.e0(this.f7066a) + ", " + b.e0(this.f7067b) + ", " + b.e0(this.f7068c) + ", " + b.e0(this.f7069d);
        long j4 = this.f7070e;
        long j5 = this.f7071f;
        boolean zA = a.a(j4, j5);
        long j6 = this.f7072g;
        long j7 = this.f7073h;
        if (!zA || !a.a(j5, j6) || !a.a(j6, j7)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.d(j4)) + ", topRight=" + ((Object) a.d(j5)) + ", bottomRight=" + ((Object) a.d(j6)) + ", bottomLeft=" + ((Object) a.d(j7)) + ')';
        }
        if (a.b(j4) == a.c(j4)) {
            return "RoundRect(rect=" + str + ", radius=" + b.e0(a.b(j4)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + b.e0(a.b(j4)) + ", y=" + b.e0(a.c(j4)) + ')';
    }
}
