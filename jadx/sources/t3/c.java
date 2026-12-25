package t3;

import B.j;
import E2.l;
import N2.o;
import N2.v;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import p013d1.L;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class c implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f10955a = new c();

    public static List a(X509Certificate x509Certificate, int i4) {
        Object obj;
        t tVar = t.f10570d;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return tVar;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && l.a(list.get(0), Integer.valueOf(i4)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return tVar;
        }
    }

    public static boolean b(String str) {
        int i4;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(j.j("endIndex < beginIndex: ", " < 0", length2).toString());
        }
        if (length2 > str.length()) {
            StringBuilder sbP = j.p("endIndex > string.length: ", " > ", length2);
            sbP.append(str.length());
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        long j4 = 0;
        int i5 = 0;
        while (i5 < length2) {
            char cCharAt = str.charAt(i5);
            if (cCharAt < 128) {
                j4++;
            } else {
                if (cCharAt < 2048) {
                    i4 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i4 = 3;
                } else {
                    int i6 = i5 + 1;
                    char cCharAt2 = i6 < length2 ? str.charAt(i6) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j4++;
                        i5 = i6;
                    } else {
                        j4 += (long) 4;
                        i5 += 2;
                    }
                }
                j4 += (long) i4;
            }
            i5++;
        }
        return length == ((int) j4);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    public static boolean c(String str, X509Certificate x509Certificate) {
        boolean zA;
        int length;
        l.e("host", str);
        byte[] bArr = i3.b.f8574a;
        if (i3.b.f8579f.d(str)) {
            String strU = L.u(str);
            List listA = a(x509Certificate, 7);
            if (!listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (l.a(strU, L.u((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (b(str)) {
                Locale locale = Locale.US;
                l.d("US", locale);
                str = str.toLowerCase(locale);
                l.d("this as java.lang.String).toLowerCase(locale)", str);
            }
            List<String> listA2 = a(x509Certificate, 2);
            if (!listA2.isEmpty()) {
                for (String lowerCase : listA2) {
                    if (str.length() == 0 || v.s0(str, false, ".") || v.l0(str, false, "..") || lowerCase == null || lowerCase.length() == 0 || v.s0(lowerCase, false, ".") || v.l0(lowerCase, false, "..")) {
                        zA = false;
                    } else {
                        String strConcat = !v.l0(str, false, ".") ? str.concat(".") : str;
                        if (!v.l0(lowerCase, false, ".")) {
                            lowerCase = lowerCase.concat(".");
                        }
                        if (b(lowerCase)) {
                            Locale locale2 = Locale.US;
                            l.d("US", locale2);
                            lowerCase = lowerCase.toLowerCase(locale2);
                            l.d("this as java.lang.String).toLowerCase(locale)", lowerCase);
                        }
                        if (!o.v0(lowerCase, "*", false)) {
                            zA = l.a(strConcat, lowerCase);
                        } else if (!v.s0(lowerCase, false, "*.") || o.D0(lowerCase, '*', 1, false, 4) != -1 || strConcat.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                            zA = false;
                        } else {
                            String strSubstring = lowerCase.substring(1);
                            l.d("this as java.lang.String).substring(startIndex)", strSubstring);
                            if (v.l0(strConcat, false, strSubstring) && ((length = strConcat.length() - strSubstring.length()) <= 0 || o.I0(strConcat, '.', length - 1, 4) == -1)) {
                                zA = true;
                            } else {
                                zA = false;
                            }
                        }
                    }
                    if (zA) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        l.e("host", str);
        l.e("session", sSLSession);
        if (!b(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            l.c("null cannot be cast to non-null type java.security.cert.X509Certificate", certificate);
            return c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
