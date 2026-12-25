package o3;

import u3.C0837k;

/* JADX INFO: renamed from: o3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0669b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0837k f9589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0837k f9590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0837k f9591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0837k f9592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0837k f9593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0837k f9594i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0837k f9595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0837k f9596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9597c;

    static {
        C0837k c0837k = C0837k.f11490g;
        f9589d = p078u1.c.g(":");
        f9590e = p078u1.c.g(":status");
        f9591f = p078u1.c.g(":method");
        f9592g = p078u1.c.g(":path");
        f9593h = p078u1.c.g(":scheme");
        f9594i = p078u1.c.g(":authority");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0669b(C0837k c0837k, C0837k c0837k2) {
        E2.l.e("name", c0837k);
        E2.l.e("value", c0837k2);
        this.f9595a = c0837k;
        this.f9596b = c0837k2;
        this.f9597c = c0837k2.c() + c0837k.c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0669b)) {
            return false;
        }
        C0669b c0669b = (C0669b) obj;
        return E2.l.a(this.f9595a, c0669b.f9595a) && E2.l.a(this.f9596b, c0669b.f9596b);
    }

    public final int hashCode() {
        return this.f9596b.hashCode() + (this.f9595a.hashCode() * 31);
    }

    public final String toString() {
        return this.f9595a.p() + ": " + this.f9596b.p();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0669b(String str, String str2) {
        this(p078u1.c.g(str), p078u1.c.g(str2));
        E2.l.e("name", str);
        E2.l.e("value", str2);
        C0837k c0837k = C0837k.f11490g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0669b(C0837k c0837k, String str) {
        this(c0837k, p078u1.c.g(str));
        E2.l.e("name", c0837k);
        E2.l.e("value", str);
        C0837k c0837k2 = C0837k.f11490g;
    }
}
