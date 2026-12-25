package X2;

import V2.v;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f5290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f5293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f5294f;

    static {
        String property;
        int i4 = v.f5135a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f5289a = property;
        f5290b = V2.a.k("kotlinx.coroutines.scheduler.resolution.ns", SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 1L, Long.MAX_VALUE);
        int i5 = v.f5135a;
        if (i5 < 2) {
            i5 = 2;
        }
        f5291c = V2.a.l("kotlinx.coroutines.scheduler.core.pool.size", i5, 1, 0, 8);
        f5292d = V2.a.l("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f5293e = TimeUnit.SECONDS.toNanos(V2.a.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f5294f = g.f5284a;
    }
}
