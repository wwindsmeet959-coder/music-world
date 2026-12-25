package h3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f8248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f8249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p064q2.n f8251d;

    public l(z zVar, h hVar, List list, D2.a aVar) {
        this.f8248a = zVar;
        this.f8249b = hVar;
        this.f8250c = list;
        this.f8251d = p064q2.a.d(new A.z(aVar));
    }

    public final List a() {
        return (List) this.f8251d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (lVar.f8248a == this.f8248a && E2.l.a(lVar.f8249b, this.f8249b) && E2.l.a(lVar.a(), a()) && E2.l.a(lVar.f8250c, this.f8250c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8250c.hashCode() + ((a().hashCode() + ((this.f8249b.hashCode() + ((this.f8248a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> listA = a();
        ArrayList arrayList = new ArrayList(p067r2.n.y(listA, 10));
        for (Certificate certificate : listA) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                E2.l.d("type", type2);
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f8248a);
        sb.append(" cipherSuite=");
        sb.append(this.f8249b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f8250c;
        ArrayList arrayList2 = new ArrayList(p067r2.n.y(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                E2.l.d("type", type);
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
