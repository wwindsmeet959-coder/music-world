package L1;

import E2.l;
import P1.m;
import S1.e;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    @Override // L1.b
    public final String a(Object obj, m mVar) {
        Uri uri = (Uri) obj;
        if (!l.a(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = mVar.f2859a.getResources().getConfiguration();
        Bitmap.Config config = e.f3160a;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
