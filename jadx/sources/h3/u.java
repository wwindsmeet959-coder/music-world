package h3;

import java.util.LinkedHashMap;
import java.util.Map;
import p013d1.AbstractC0551d;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f8330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f8332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F0.f f8333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f8334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f8335f;

    public u(o oVar, String str, m mVar, F0.f fVar, Map map) {
        E2.l.e("url", oVar);
        E2.l.e("method", str);
        this.f8330a = oVar;
        this.f8331b = str;
        this.f8332c = mVar;
        this.f8333d = fVar;
        this.f8334e = map;
    }

    public final c a() {
        c cVar = this.f8335f;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = c.f8183n;
        c cVarM = AbstractC0551d.m(this.f8332c);
        this.f8335f = cVarM;
        return cVarM;
    }

    public final D0.p b() {
        D0.p pVar = new D0.p();
        pVar.f687d = new LinkedHashMap();
        pVar.f688e = this.f8330a;
        pVar.f689f = this.f8331b;
        pVar.f691h = this.f8333d;
        Map map = this.f8334e;
        pVar.f687d = map.isEmpty() ? new LinkedHashMap() : p067r2.x.t(map);
        pVar.f690g = this.f8332c.h();
        return pVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.f8331b);
        sb.append(", url=");
        sb.append(this.f8330a);
        m mVar = this.f8332c;
        if (mVar.size() != 0) {
            sb.append(", headers=[");
            int i4 = 0;
            for (Object obj : mVar) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    p067r2.m.x();
                    throw null;
                }
                p064q2.i iVar = (p064q2.i) obj;
                String str = (String) iVar.f10128d;
                String str2 = (String) iVar.f10129e;
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i4 = i5;
            }
            sb.append(']');
        }
        Map map = this.f8334e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        String string = sb.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string);
        return string;
    }
}
