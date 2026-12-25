package h3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f8229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f8230f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f8233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f8234d;

    static {
        h hVar = h.f8221r;
        h hVar2 = h.f8222s;
        h hVar3 = h.f8223t;
        h hVar4 = h.f8215l;
        h hVar5 = h.f8217n;
        h hVar6 = h.f8216m;
        h hVar7 = h.f8218o;
        h hVar8 = h.f8220q;
        h hVar9 = h.f8219p;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, h.f8213j, h.f8214k, h.f8211h, h.f8212i, h.f8209f, h.f8210g, h.f8208e};
        i iVar = new i();
        iVar.b((h[]) Arrays.copyOf(new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9}, 9));
        z zVar = z.TLS_1_3;
        z zVar2 = z.TLS_1_2;
        iVar.d(zVar, zVar2);
        if (!iVar.f8225a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        iVar.f8228d = true;
        iVar.a();
        i iVar2 = new i();
        iVar2.b((h[]) Arrays.copyOf(hVarArr, 16));
        iVar2.d(zVar, zVar2);
        if (!iVar2.f8225a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        iVar2.f8228d = true;
        f8229e = iVar2.a();
        i iVar3 = new i();
        iVar3.b((h[]) Arrays.copyOf(hVarArr, 16));
        iVar3.d(zVar, zVar2, z.TLS_1_1, z.TLS_1_0);
        if (!iVar3.f8225a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        iVar3.f8228d = true;
        iVar3.a();
        f8230f = new j(false, false, null, null);
    }

    public j(boolean z3, boolean z4, String[] strArr, String[] strArr2) {
        this.f8231a = z3;
        this.f8232b = z4;
        this.f8233c = strArr;
        this.f8234d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f8233c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(h.f8205b.c(str));
        }
        return p067r2.l.Y(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f8231a) {
            return false;
        }
        String[] strArr = this.f8234d;
        if (strArr != null && !i3.b.j(strArr, sSLSocket.getEnabledProtocols(), p075t2.b.f10950e)) {
            return false;
        }
        String[] strArr2 = this.f8233c;
        return strArr2 == null || i3.b.j(strArr2, sSLSocket.getEnabledCipherSuites(), h.f8206c);
    }

    public final List c() {
        String[] strArr = this.f8234d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(p013d1.r.h(str));
        }
        return p067r2.l.Y(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        j jVar = (j) obj;
        boolean z3 = jVar.f8231a;
        boolean z4 = this.f8231a;
        if (z4 != z3) {
            return false;
        }
        return !z4 || (Arrays.equals(this.f8233c, jVar.f8233c) && Arrays.equals(this.f8234d, jVar.f8234d) && this.f8232b == jVar.f8232b);
    }

    public final int hashCode() {
        if (!this.f8231a) {
            return 17;
        }
        String[] strArr = this.f8233c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f8234d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f8232b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f8231a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f8232b + ')';
    }
}
