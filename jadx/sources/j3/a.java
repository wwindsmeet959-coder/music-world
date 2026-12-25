package j3;

import h3.v;
import h3.w;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final w a(w wVar) {
        if ((wVar != null ? wVar.f8355j : null) == null) {
            return wVar;
        }
        v vVarF = wVar.f();
        vVarF.f8342g = null;
        return vVarF.a();
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
