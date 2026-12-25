package p080v;

import androidx.media3.exoplayer.DefaultLoadControl;
import p067r2.l;
import p076u.e;
import p076u.p;

/* JADX INFO: renamed from: v.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0851l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f11635a = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f11636b = 1500;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f11637c = 50;

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    public static final boolean a(e eVar, int i4) {
        int iB = eVar.b();
        p pVar = (p) l.O(eVar.f10975a.g().f11046j);
        return i4 <= (pVar != null ? pVar.f11054a : 0) && iB <= i4;
    }
}
