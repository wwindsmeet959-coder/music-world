package androidx.media3.extractor.mp3;

import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes.dex */
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataEndPosition;
    private final long firstFramePosition;
    private final int frameSize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConstantBitrateSeeker(long j4, long j5, MpegAudioUtil.Header header, boolean z3) {
        this(j4, j5, header.bitrate, header.frameSize, z3);
    }

    public ConstantBitrateSeeker copyWithNewDataEndPosition(long j4) {
        return new ConstantBitrateSeeker(j4, this.firstFramePosition, this.bitrate, this.frameSize, this.allowSeeksIfLengthUnknown);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public int getAverageBitrate() {
        return this.bitrate;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j4) {
        return getTimeUsAtPosition(j4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ConstantBitrateSeeker(long j4, long j5, int i4, int i5, boolean z3) {
        super(j4, j5, i4, i5, z3);
        this.firstFramePosition = j5;
        this.bitrate = i4;
        this.frameSize = i5;
        this.allowSeeksIfLengthUnknown = z3;
        this.dataEndPosition = j4 == -1 ? -1L : j4;
    }
}
