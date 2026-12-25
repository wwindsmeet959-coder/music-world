package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface CameraMotionListener {
    void onCameraMotion(long j4, float[] fArr);

    void onCameraMotionReset();
}
