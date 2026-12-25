package androidx.media3.extractor.text;

import Z1.C0373x;
import Z1.Y;
import Z1.w0;
import Z1.x0;
import Z1.z0;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class CuesWithTimingSubtitle implements Subtitle {
    private static final x0 CUES_BY_START_TIME_ASCENDING;
    private static final String TAG = "CuesWithTimingSubtitle";
    private final Y eventCues;
    private final long[] eventTimesUs;

    static {
        w0 w0Var = w0.f5525d;
        androidx.media3.extractor.metadata.id3.a aVar = new androidx.media3.extractor.metadata.id3.a(4);
        w0Var.getClass();
        CUES_BY_START_TIME_ASCENDING = new C0373x(aVar, w0Var);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f7  */
    public CuesWithTimingSubtitle(List<CuesWithTiming> list) {
        int i4 = 0;
        if (list.size() == 1) {
            Iterator<T> it = list.iterator();
            Object next = it.next();
            if (!it.hasNext()) {
                CuesWithTiming cuesWithTiming = (CuesWithTiming) next;
                long jNormalizeUnsetStartTimeToZero = normalizeUnsetStartTimeToZero(cuesWithTiming.startTimeUs);
                if (cuesWithTiming.durationUs == C.TIME_UNSET) {
                    this.eventCues = Y.t(cuesWithTiming.cues);
                    this.eventTimesUs = new long[]{jNormalizeUnsetStartTimeToZero};
                    return;
                } else {
                    this.eventCues = Y.u(cuesWithTiming.cues, Y.r());
                    this.eventTimesUs = new long[]{jNormalizeUnsetStartTimeToZero, cuesWithTiming.durationUs + jNormalizeUnsetStartTimeToZero};
                    return;
                }
            }
            StringBuilder sb = new StringBuilder("expected one element but was: <");
            sb.append(next);
            while (i4 < 4 && it.hasNext()) {
                sb.append(", ");
                sb.append(it.next());
                i4++;
            }
            if (it.hasNext()) {
                sb.append(", ...");
            }
            sb.append('>');
            throw new IllegalArgumentException(sb.toString());
        }
        long[] jArr = new long[list.size() * 2];
        this.eventTimesUs = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        z0 z0VarV = Y.v(CUES_BY_START_TIME_ASCENDING, list);
        int i5 = 0;
        while (i4 < z0VarV.size()) {
            CuesWithTiming cuesWithTiming2 = (CuesWithTiming) z0VarV.get(i4);
            long jNormalizeUnsetStartTimeToZero2 = normalizeUnsetStartTimeToZero(cuesWithTiming2.startTimeUs);
            long j4 = cuesWithTiming2.durationUs + jNormalizeUnsetStartTimeToZero2;
            if (i5 != 0) {
                int i6 = i5 - 1;
                long j5 = this.eventTimesUs[i6];
                if (j5 < jNormalizeUnsetStartTimeToZero2) {
                    this.eventTimesUs[i5] = jNormalizeUnsetStartTimeToZero2;
                    arrayList.add(cuesWithTiming2.cues);
                    i5++;
                } else if (j5 == jNormalizeUnsetStartTimeToZero2 && ((Y) arrayList.get(i6)).isEmpty()) {
                    arrayList.set(i6, cuesWithTiming2.cues);
                } else {
                    Log.w(TAG, "Truncating unsupported overlapping cues.");
                    this.eventTimesUs[i6] = jNormalizeUnsetStartTimeToZero2;
                    arrayList.set(i6, cuesWithTiming2.cues);
                }
            } else {
                this.eventTimesUs[i5] = jNormalizeUnsetStartTimeToZero2;
                arrayList.add(cuesWithTiming2.cues);
                i5++;
            }
            if (cuesWithTiming2.durationUs != C.TIME_UNSET) {
                this.eventTimesUs[i5] = j4;
                arrayList.add(Y.r());
                i5++;
            }
            i4++;
        }
        this.eventCues = Y.o(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable lambda$static$0(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(normalizeUnsetStartTimeToZero(cuesWithTiming.startTimeUs));
    }

    private static long normalizeUnsetStartTimeToZero(long j4) {
        if (j4 == C.TIME_UNSET) {
            return 0L;
        }
        return j4;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i4) {
        Assertions.checkArgument(i4 < this.eventCues.size());
        return this.eventTimesUs[i4];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return this.eventCues.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j4) {
        int iBinarySearchCeil = Util.binarySearchCeil(this.eventTimesUs, j4, false, false);
        if (iBinarySearchCeil < this.eventCues.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getCues(J)Ljava/util/List; */
    @Override // androidx.media3.extractor.text.Subtitle
    public Y getCues(long j4) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.eventTimesUs, j4, true, false);
        return iBinarySearchFloor == -1 ? Y.r() : (Y) this.eventCues.get(iBinarySearchFloor);
    }
}
