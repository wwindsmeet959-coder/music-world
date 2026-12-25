package p031i0;

import E2.l;
import I0.E;
import P0.e;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p046m0.a;
import p053o.AbstractC0649j;

/* JADX INFO: renamed from: i0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0621f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final E f8479k = new E(18);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f8480l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f8486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f8487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8490j;

    public C0621f(String str, float f4, float f5, float f6, float f7, F f8, long j4, int i4, boolean z3) {
        int i5;
        synchronized (f8479k) {
            i5 = f8480l;
            f8480l = i5 + 1;
        }
        this.f8481a = str;
        this.f8482b = f4;
        this.f8483c = f5;
        this.f8484d = f6;
        this.f8485e = f7;
        this.f8486f = f8;
        this.f8487g = j4;
        this.f8488h = i4;
        this.f8489i = z3;
        this.f8490j = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0621f)) {
            return false;
        }
        C0621f c0621f = (C0621f) obj;
        return l.a(this.f8481a, c0621f.f8481a) && e.a(this.f8482b, c0621f.f8482b) && e.a(this.f8483c, c0621f.f8483c) && this.f8484d == c0621f.f8484d && this.f8485e == c0621f.f8485e && this.f8486f.equals(c0621f.f8486f) && C0518u.d(this.f8487g, c0621f.f8487g) && AbstractC0514p.o(this.f8488h, c0621f.f8488h) && this.f8489i == c0621f.f8489i;
    }

    public final int hashCode() {
        int iHashCode = (this.f8486f.hashCode() + a.a(this.f8485e, a.a(this.f8484d, a.a(this.f8483c, a.a(this.f8482b, this.f8481a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i4 = C0518u.f7300i;
        return Boolean.hashCode(this.f8489i) + AbstractC0649j.a(this.f8488h, a.c(iHashCode, this.f8487g, 31), 31);
    }
}
