package I2;

import androidx.media3.exoplayer.source.ProgressiveMediaSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f1829d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f1830e;

    static {
        Integer num = A2.a.f157a;
        f1830e = (num == null || num.intValue() >= 34) ? new J2.a() : new c();
    }

    public abstract int a(int i4);

    public int b() {
        return a(31 - Integer.numberOfLeadingZeros(ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES));
    }
}
