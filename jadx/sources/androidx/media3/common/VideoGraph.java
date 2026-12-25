package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface VideoGraph {

    @UnstableApi
    public interface Listener {
        default void onEnded(long j4) {
        }

        default void onError(VideoFrameProcessingException videoFrameProcessingException) {
        }

        default void onOutputFrameAvailableForRendering(long j4) {
        }

        default void onOutputSizeChanged(int i4, int i5) {
        }
    }

    VideoFrameProcessor getProcessor(int i4);

    boolean hasProducedFrameWithTimestampZero();

    void initialize();

    void registerInput(int i4);

    void release();

    void setOutputSurfaceInfo(SurfaceInfo surfaceInfo);
}
