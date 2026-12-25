package h3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f8368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f8369c;

    public y(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        E2.l.e("socketAddress", inetSocketAddress);
        this.f8367a = aVar;
        this.f8368b = proxy;
        this.f8369c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (E2.l.a(yVar.f8367a, this.f8367a) && E2.l.a(yVar.f8368b, this.f8368b) && E2.l.a(yVar.f8369c, this.f8369c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8369c.hashCode() + ((this.f8368b.hashCode() + ((this.f8367a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f8369c + '}';
    }
}
