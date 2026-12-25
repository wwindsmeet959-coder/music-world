package o3;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import u3.C0837k;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0669b[] f9614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f9615b;

    static {
        C0669b c0669b = new C0669b(C0669b.f9594i, "");
        C0837k c0837k = C0669b.f9591f;
        C0669b c0669b2 = new C0669b(c0837k, "GET");
        C0669b c0669b3 = new C0669b(c0837k, "POST");
        C0837k c0837k2 = C0669b.f9592g;
        C0669b c0669b4 = new C0669b(c0837k2, "/");
        C0669b c0669b5 = new C0669b(c0837k2, "/index.html");
        C0837k c0837k3 = C0669b.f9593h;
        C0669b c0669b6 = new C0669b(c0837k3, "http");
        C0669b c0669b7 = new C0669b(c0837k3, "https");
        C0837k c0837k4 = C0669b.f9590e;
        C0669b[] c0669bArr = {c0669b, c0669b2, c0669b3, c0669b4, c0669b5, c0669b6, c0669b7, new C0669b(c0837k4, "200"), new C0669b(c0837k4, "204"), new C0669b(c0837k4, "206"), new C0669b(c0837k4, "304"), new C0669b(c0837k4, "400"), new C0669b(c0837k4, "404"), new C0669b(c0837k4, "500"), new C0669b("accept-charset", ""), new C0669b("accept-encoding", "gzip, deflate"), new C0669b("accept-language", ""), new C0669b("accept-ranges", ""), new C0669b("accept", ""), new C0669b("access-control-allow-origin", ""), new C0669b("age", ""), new C0669b("allow", ""), new C0669b("authorization", ""), new C0669b("cache-control", ""), new C0669b("content-disposition", ""), new C0669b("content-encoding", ""), new C0669b("content-language", ""), new C0669b("content-length", ""), new C0669b("content-location", ""), new C0669b("content-range", ""), new C0669b("content-type", ""), new C0669b("cookie", ""), new C0669b("date", ""), new C0669b("etag", ""), new C0669b("expect", ""), new C0669b("expires", ""), new C0669b("from", ""), new C0669b("host", ""), new C0669b("if-match", ""), new C0669b("if-modified-since", ""), new C0669b("if-none-match", ""), new C0669b("if-range", ""), new C0669b("if-unmodified-since", ""), new C0669b("last-modified", ""), new C0669b("link", ""), new C0669b("location", ""), new C0669b("max-forwards", ""), new C0669b("proxy-authenticate", ""), new C0669b("proxy-authorization", ""), new C0669b("range", ""), new C0669b("referer", ""), new C0669b("refresh", ""), new C0669b("retry-after", ""), new C0669b("server", ""), new C0669b("set-cookie", ""), new C0669b("strict-transport-security", ""), new C0669b("transfer-encoding", ""), new C0669b("user-agent", ""), new C0669b("vary", ""), new C0669b("via", ""), new C0669b("www-authenticate", "")};
        f9614a = c0669bArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i4 = 0; i4 < 61; i4++) {
            if (!linkedHashMap.containsKey(c0669bArr[i4].f9595a)) {
                linkedHashMap.put(c0669bArr[i4].f9595a, Integer.valueOf(i4));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        E2.l.d("unmodifiableMap(result)", mapUnmodifiableMap);
        f9615b = mapUnmodifiableMap;
    }

    public static void a(C0837k c0837k) throws IOException {
        E2.l.e("name", c0837k);
        int iC = c0837k.c();
        for (int i4 = 0; i4 < iC; i4++) {
            byte bH = c0837k.h(i4);
            if (65 <= bH && bH < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c0837k.p()));
            }
        }
    }
}
