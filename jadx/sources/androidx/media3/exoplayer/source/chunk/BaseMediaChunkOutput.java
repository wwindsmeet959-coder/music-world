package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {
    private static final String TAG = "BaseMediaChunkOutput";
    private final SampleQueue[] sampleQueues;
    private final int[] trackTypes;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] sampleQueueArr) {
        this.trackTypes = iArr;
        this.sampleQueues = sampleQueueArr;
    }

    public int[] getWriteIndices() {
        int[] iArr = new int[this.sampleQueues.length];
        int i4 = 0;
        while (true) {
            SampleQueue[] sampleQueueArr = this.sampleQueues;
            if (i4 >= sampleQueueArr.length) {
                return iArr;
            }
            iArr[i4] = sampleQueueArr[i4].getWriteIndex();
            i4++;
        }
    }

    public void setSampleOffsetUs(long j4) {
        for (SampleQueue sampleQueue : this.sampleQueues) {
            sampleQueue.setSampleOffsetUs(j4);
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.TrackOutputProvider
    public TrackOutput track(int i4, int i5) {
        int i6 = 0;
        while (true) {
            int[] iArr = this.trackTypes;
            if (i6 >= iArr.length) {
                Log.e(TAG, "Unmatched track of type: " + i5);
                return new DiscardingTrackOutput();
            }
            if (i5 == iArr[i6]) {
                return this.sampleQueues[i6];
            }
            i6++;
        }
    }
}
