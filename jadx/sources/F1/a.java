package F1;

import D0.p;
import android.content.Context;
import com.ar.music.app.ArMusicApp;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1006a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static l f1007b;

    public static final l a(Context context) {
        l lVar = f1007b;
        if (lVar != null) {
            return lVar;
        }
        synchronized (f1006a) {
            try {
                l lVar2 = f1007b;
                if (lVar2 != null) {
                    return lVar2;
                }
                Object applicationContext = context.getApplicationContext();
                f fVar = applicationContext instanceof f ? (f) applicationContext : null;
                l lVarA = fVar != null ? ((ArMusicApp) fVar).a() : new p(context).g();
                f1007b = lVarA;
                return lVarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
