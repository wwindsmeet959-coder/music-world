package S1;

import N2.o;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.media3.common.util.Log;
import java.io.Closeable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config f3160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h3.m f3161b;

    static {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
        f3160a = Bitmap.Config.HARDWARE;
        f3161b = new h3.m((String[]) new ArrayList(20).toArray(new String[0]));
    }

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e4) {
            throw e4;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || o.G0(str)) {
            return null;
        }
        String strZ0 = o.Z0(o.Z0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(o.X0(o.X0(strZ0, '/', strZ0), '.', ""));
    }

    public static final boolean c(Uri uri) {
        return E2.l.a(uri.getScheme(), "file") && E2.l.a((String) p067r2.l.I(uri.getPathSegments()), "android_asset");
    }

    public static final int d(android.support.v4.media.session.b bVar, Q1.f fVar) {
        if (bVar instanceof Q1.a) {
            return ((Q1.a) bVar).f2896i;
        }
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Log.LOG_LEVEL_OFF;
        }
        throw new B1.c();
    }
}
