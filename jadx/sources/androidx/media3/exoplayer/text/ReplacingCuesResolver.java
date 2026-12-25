package androidx.media3.exoplayer.text;

import Z1.AbstractC0374y;
import Z1.W;
import Z1.Y;
import Z1.z0;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class ReplacingCuesResolver implements CuesResolver {
    private final ArrayList<CuesWithTiming> cuesWithTimingList = new ArrayList<>();

    private int getIndexOfCuesStartingAfter(long j4) {
        for (int i4 = 0; i4 < this.cuesWithTimingList.size(); i4++) {
            if (j4 < this.cuesWithTimingList.get(i4).startTimeUs) {
                return i4;
            }
        }
        return this.cuesWithTimingList.size();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // androidx.media3.exoplayer.text.CuesResolver
    public boolean addCues(CuesWithTiming cuesWithTiming, long j4) {
        boolean z3;
        Assertions.checkArgument(cuesWithTiming.startTimeUs != C.TIME_UNSET);
        if (cuesWithTiming.startTimeUs <= j4) {
            long j5 = cuesWithTiming.endTimeUs;
            if (j5 == C.TIME_UNSET || j4 < j5) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        for (int size = this.cuesWithTimingList.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.startTimeUs >= this.cuesWithTimingList.get(size).startTimeUs) {
                this.cuesWithTimingList.add(size + 1, cuesWithTiming);
                return z3;
            }
            if (this.cuesWithTimingList.get(size).startTimeUs <= j4) {
                z3 = false;
            }
        }
        this.cuesWithTimingList.add(0, cuesWithTiming);
        return z3;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public void clear() {
        this.cuesWithTimingList.clear();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public void discardCuesBeforeTimeUs(long j4) {
        int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j4);
        if (indexOfCuesStartingAfter == 0) {
            return;
        }
        long j5 = this.cuesWithTimingList.get(indexOfCuesStartingAfter - 1).endTimeUs;
        if (j5 == C.TIME_UNSET || j5 >= j4) {
            indexOfCuesStartingAfter--;
        }
        this.cuesWithTimingList.subList(0, indexOfCuesStartingAfter).clear();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public Y getCuesAtTimeUs(long j4) {
        int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j4);
        if (indexOfCuesStartingAfter == 0) {
            W w3 = Y.f5444e;
            return z0.f5540h;
        }
        CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(indexOfCuesStartingAfter - 1);
        long j5 = cuesWithTiming.endTimeUs;
        if (j5 == C.TIME_UNSET || j4 < j5) {
            return cuesWithTiming.cues;
        }
        W w4 = Y.f5444e;
        return z0.f5540h;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public long getNextCueChangeTimeUs(long j4) {
        if (this.cuesWithTimingList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j4 < this.cuesWithTimingList.get(0).startTimeUs) {
            return this.cuesWithTimingList.get(0).startTimeUs;
        }
        for (int i4 = 1; i4 < this.cuesWithTimingList.size(); i4++) {
            CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(i4);
            if (j4 < cuesWithTiming.startTimeUs) {
                long j5 = this.cuesWithTimingList.get(i4 - 1).endTimeUs;
                return (j5 == C.TIME_UNSET || j5 <= j4 || j5 >= cuesWithTiming.startTimeUs) ? cuesWithTiming.startTimeUs : j5;
            }
        }
        long j6 = ((CuesWithTiming) AbstractC0374y.h(this.cuesWithTimingList)).endTimeUs;
        if (j6 == C.TIME_UNSET || j4 >= j6) {
            return Long.MIN_VALUE;
        }
        return j6;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public long getPreviousCueChangeTimeUs(long j4) {
        if (this.cuesWithTimingList.isEmpty() || j4 < this.cuesWithTimingList.get(0).startTimeUs) {
            return C.TIME_UNSET;
        }
        for (int i4 = 1; i4 < this.cuesWithTimingList.size(); i4++) {
            long j5 = this.cuesWithTimingList.get(i4).startTimeUs;
            if (j4 == j5) {
                return j5;
            }
            if (j4 < j5) {
                CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(i4 - 1);
                long j6 = cuesWithTiming.endTimeUs;
                return (j6 == C.TIME_UNSET || j6 > j4) ? cuesWithTiming.startTimeUs : j6;
            }
        }
        CuesWithTiming cuesWithTiming2 = (CuesWithTiming) AbstractC0374y.h(this.cuesWithTimingList);
        long j7 = cuesWithTiming2.endTimeUs;
        return (j7 == C.TIME_UNSET || j4 < j7) ? cuesWithTiming2.startTimeUs : j7;
    }
}
