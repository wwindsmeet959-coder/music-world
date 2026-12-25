package androidx.media3.common;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class FrameInfo {
    public final ColorInfo colorInfo;
    public final int height;
    public final long offsetToAddUs;
    public final float pixelWidthHeightRatio;
    public final int width;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private FrameInfo(ColorInfo colorInfo, int i4, int i5, float f4, long j4) {
        Assertions.checkArgument(i4 > 0, "width must be positive, but is: " + i4);
        Assertions.checkArgument(i5 > 0, "height must be positive, but is: " + i5);
        this.colorInfo = colorInfo;
        this.width = i4;
        this.height = i5;
        this.pixelWidthHeightRatio = f4;
        this.offsetToAddUs = j4;
    }

    public static final class Builder {
        private ColorInfo colorInfo;
        private int height;
        private long offsetToAddUs;
        private float pixelWidthHeightRatio;
        private int width;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Builder(ColorInfo colorInfo, int i4, int i5) {
            this.colorInfo = colorInfo;
            this.width = i4;
            this.height = i5;
            this.pixelWidthHeightRatio = 1.0f;
        }

        public FrameInfo build() {
            return new FrameInfo(this.colorInfo, this.width, this.height, this.pixelWidthHeightRatio, this.offsetToAddUs);
        }

        @CanIgnoreReturnValue
        public Builder setColorInfo(ColorInfo colorInfo) {
            this.colorInfo = colorInfo;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setHeight(int i4) {
            this.height = i4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setOffsetToAddUs(long j4) {
            this.offsetToAddUs = j4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPixelWidthHeightRatio(float f4) {
            this.pixelWidthHeightRatio = f4;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setWidth(int i4) {
            this.width = i4;
            return this;
        }

        public Builder(FrameInfo frameInfo) {
            this.colorInfo = frameInfo.colorInfo;
            this.width = frameInfo.width;
            this.height = frameInfo.height;
            this.pixelWidthHeightRatio = frameInfo.pixelWidthHeightRatio;
            this.offsetToAddUs = frameInfo.offsetToAddUs;
        }
    }
}
