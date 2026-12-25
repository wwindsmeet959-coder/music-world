package S1;

import android.os.SystemClock;
import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f3174a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static I1.k f3175b;

    @Override // S1.h
    public boolean a() {
        boolean z3;
        synchronized (g.f3164a) {
            try {
                int i4 = g.f3166c;
                g.f3166c = i4 + 1;
                if (i4 >= 30 || SystemClock.uptimeMillis() > g.f3167d + ((long) 30000)) {
                    g.f3166c = 0;
                    g.f3167d = SystemClock.uptimeMillis();
                    String[] list = g.f3165b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    g.f3168e = list.length < 800;
                }
                z3 = g.f3168e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    @Override // S1.h
    public boolean b(Q1.g gVar) {
        android.support.v4.media.session.b bVar = gVar.f2908a;
        boolean z3 = bVar instanceof Q1.a;
        int i4 = Log.LOG_LEVEL_OFF;
        if ((z3 ? ((Q1.a) bVar).f2896i : Integer.MAX_VALUE) > 100) {
            android.support.v4.media.session.b bVar2 = gVar.f2909b;
            if (bVar2 instanceof Q1.a) {
                i4 = ((Q1.a) bVar2).f2896i;
            }
            if (i4 > 100) {
                return true;
            }
        }
        return false;
    }
}
