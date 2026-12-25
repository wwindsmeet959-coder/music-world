package p053o;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f9191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0662x f9192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9193c;

    public K(Float f4, InterfaceC0662x interfaceC0662x) {
        this.f9191a = f4;
        this.f9192b = interfaceC0662x;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k4 = (K) obj;
        return k4.f9191a.equals(this.f9191a) && l.a(k4.f9192b, this.f9192b) && k4.f9193c == this.f9193c;
    }

    public final int hashCode() {
        return this.f9192b.hashCode() + AbstractC0649j.a(this.f9193c, this.f9191a.hashCode() * 31, 31);
    }
}
