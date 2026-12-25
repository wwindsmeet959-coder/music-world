package S2;

import androidx.media3.common.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f3228a = new k();

    public static e a(int i4, int i5, a aVar) {
        e pVar;
        if ((i5 & 1) != 0) {
            i4 = 0;
        }
        int i6 = i5 & 2;
        a aVar2 = a.f3183d;
        if (i6 != 0) {
            aVar = aVar2;
        }
        if (i4 != -2) {
            if (i4 == -1) {
                if (aVar == aVar2) {
                    return new p(1, a.f3184e, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i4 == 0) {
                pVar = aVar == aVar2 ? new e(0, null) : new p(1, aVar, null);
            } else {
                if (i4 != Integer.MAX_VALUE) {
                    return aVar == aVar2 ? new e(i4, null) : new p(i4, aVar, null);
                }
                pVar = new e(Log.LOG_LEVEL_OFF, null);
            }
        } else if (aVar == aVar2) {
            i.f3226b.getClass();
            pVar = new e(h.f3225b, null);
        } else {
            pVar = new p(1, aVar, null);
        }
        return pVar;
    }
}
