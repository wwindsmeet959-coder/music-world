package androidx.media3.exoplayer.text;

import Y1.d;
import Z1.C0373x;
import Z1.G0;
import Z1.K;
import Z1.V;
import Z1.Y;
import Z1.w0;
import Z1.x0;
import Z1.z0;
import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MergingCuesResolver implements CuesResolver {
    private static final x0 CUES_DISPLAY_PRIORITY_COMPARATOR;
    private final List<CuesWithTiming> cuesWithTimingList = new ArrayList();

    static {
        w0 w0Var = w0.f5525d;
        final int i4 = 0;
        d dVar = new d() { // from class: androidx.media3.exoplayer.text.a
            @Override // Y1.d
            public final Object apply(Object obj) {
                CuesWithTiming cuesWithTiming = (CuesWithTiming) obj;
                switch (i4) {
                    case 0:
                        return MergingCuesResolver.lambda$static$0(cuesWithTiming);
                    default:
                        return MergingCuesResolver.lambda$static$1(cuesWithTiming);
                }
            }
        };
        w0Var.getClass();
        C0373x c0373x = new C0373x(dVar, w0Var);
        G0 g4 = G0.f5419d;
        final int i5 = 1;
        d dVar2 = new d() { // from class: androidx.media3.exoplayer.text.a
            @Override // Y1.d
            public final Object apply(Object obj) {
                CuesWithTiming cuesWithTiming = (CuesWithTiming) obj;
                switch (i5) {
                    case 0:
                        return MergingCuesResolver.lambda$static$0(cuesWithTiming);
                    default:
                        return MergingCuesResolver.lambda$static$1(cuesWithTiming);
                }
            }
        };
        g4.getClass();
        CUES_DISPLAY_PRIORITY_COMPARATOR = new K(c0373x, new C0373x(dVar2, g4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$static$0(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(cuesWithTiming.startTimeUs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$static$1(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(cuesWithTiming.durationUs);
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public boolean addCues(CuesWithTiming cuesWithTiming, long j4) {
        Assertions.checkArgument(cuesWithTiming.startTimeUs != C.TIME_UNSET);
        Assertions.checkArgument(cuesWithTiming.durationUs != C.TIME_UNSET);
        boolean z3 = cuesWithTiming.startTimeUs <= j4 && j4 < cuesWithTiming.endTimeUs;
        for (int size = this.cuesWithTimingList.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.startTimeUs >= this.cuesWithTimingList.get(size).startTimeUs) {
                this.cuesWithTimingList.add(size + 1, cuesWithTiming);
                return z3;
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
        int i4 = 0;
        while (i4 < this.cuesWithTimingList.size()) {
            long j5 = this.cuesWithTimingList.get(i4).startTimeUs;
            if (j4 > j5 && j4 > this.cuesWithTimingList.get(i4).endTimeUs) {
                this.cuesWithTimingList.remove(i4);
                i4--;
            } else if (j4 < j5) {
                return;
            }
            i4++;
        }
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public Y getCuesAtTimeUs(long j4) {
        if (!this.cuesWithTimingList.isEmpty()) {
            if (j4 >= this.cuesWithTimingList.get(0).startTimeUs) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < this.cuesWithTimingList.size(); i4++) {
                    CuesWithTiming cuesWithTiming = this.cuesWithTimingList.get(i4);
                    if (j4 >= cuesWithTiming.startTimeUs && j4 < cuesWithTiming.endTimeUs) {
                        arrayList.add(cuesWithTiming);
                    }
                    if (j4 < cuesWithTiming.startTimeUs) {
                        break;
                    }
                }
                z0 z0VarV = Y.v(CUES_DISPLAY_PRIORITY_COMPARATOR, arrayList);
                V vN = Y.n();
                for (int i5 = 0; i5 < z0VarV.size(); i5++) {
                    vN.d(((CuesWithTiming) z0VarV.get(i5)).cues);
                }
                return vN.h();
            }
        }
        return Y.r();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public long getNextCueChangeTimeUs(long j4) {
        long jMin = -9223372036854775807L;
        for (int i4 = 0; i4 < this.cuesWithTimingList.size(); i4++) {
            long j5 = this.cuesWithTimingList.get(i4).startTimeUs;
            long j6 = this.cuesWithTimingList.get(i4).endTimeUs;
            if (j4 < j5) {
                if (jMin != C.TIME_UNSET) {
                    jMin = Math.min(jMin, j5);
                    break;
                }
                jMin = j5;
                break;
            }
            if (j4 < j6) {
                jMin = jMin == C.TIME_UNSET ? j6 : Math.min(jMin, j6);
            }
        }
        if (jMin != C.TIME_UNSET) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public long getPreviousCueChangeTimeUs(long j4) {
        if (this.cuesWithTimingList.isEmpty()) {
            return C.TIME_UNSET;
        }
        if (j4 < this.cuesWithTimingList.get(0).startTimeUs) {
            return C.TIME_UNSET;
        }
        long jMax = this.cuesWithTimingList.get(0).startTimeUs;
        for (int i4 = 0; i4 < this.cuesWithTimingList.size(); i4++) {
            long j5 = this.cuesWithTimingList.get(i4).startTimeUs;
            long j6 = this.cuesWithTimingList.get(i4).endTimeUs;
            if (j6 > j4) {
                if (j5 > j4) {
                    break;
                }
                jMax = Math.max(jMax, j5);
            } else {
                jMax = Math.max(jMax, j6);
            }
        }
        return jMax;
    }
}
