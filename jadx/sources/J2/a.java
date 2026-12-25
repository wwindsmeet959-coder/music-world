package J2;

import E2.l;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes.dex */
public final class a extends I2.a {
    @Override // I2.e
    public final int b() {
        return ThreadLocalRandom.current().nextInt(0, ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
    }

    @Override // I2.a
    public final Random c() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        l.d("current(...)", threadLocalRandomCurrent);
        return threadLocalRandomCurrent;
    }
}
