package androidx.media3.session;

import Z1.AbstractC0374y;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class QueueTimeline extends Timeline {
    public static final QueueTimeline DEFAULT;
    private static final Object FAKE_WINDOW_UID;
    private final QueuedMediaItem fakeQueuedMediaItem;
    private final Z1.Y queuedMediaItems;

    public static final class QueuedMediaItem {
        public final long durationMs;
        public final MediaItem mediaItem;
        public final long queueId;

        public QueuedMediaItem(MediaItem mediaItem, long j4, long j5) {
            this.mediaItem = mediaItem;
            this.queueId = j4;
            this.durationMs = j5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QueuedMediaItem)) {
                return false;
            }
            QueuedMediaItem queuedMediaItem = (QueuedMediaItem) obj;
            return this.queueId == queuedMediaItem.queueId && this.mediaItem.equals(queuedMediaItem.mediaItem) && this.durationMs == queuedMediaItem.durationMs;
        }

        public int hashCode() {
            long j4 = this.queueId;
            int iHashCode = (this.mediaItem.hashCode() + ((217 + ((int) (j4 ^ (j4 >>> 32)))) * 31)) * 31;
            long j5 = this.durationMs;
            return iHashCode + ((int) ((j5 >>> 32) ^ j5));
        }
    }

    static {
        Z1.W w3 = Z1.Y.f5444e;
        DEFAULT = new QueueTimeline(Z1.z0.f5540h, null);
        FAKE_WINDOW_UID = new Object();
    }

    private QueueTimeline(Z1.Y y3, QueuedMediaItem queuedMediaItem) {
        this.queuedMediaItems = y3;
        this.fakeQueuedMediaItem = queuedMediaItem;
    }

    public static QueueTimeline create(List<MediaSessionCompat.QueueItem> list) {
        AbstractC0374y.b(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        int i5 = 0;
        while (i4 < list.size()) {
            MediaSessionCompat.QueueItem queueItem = list.get(i4);
            QueuedMediaItem queuedMediaItem = new QueuedMediaItem(LegacyConversions.convertToMediaItem(queueItem), queueItem.getQueueId(), androidx.media3.common.C.TIME_UNSET);
            int i6 = i5 + 1;
            int iG = Z1.S.g(objArrCopyOf.length, i6);
            if (iG > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iG);
            }
            objArrCopyOf[i5] = queuedMediaItem;
            i4++;
            i5 = i6;
        }
        return new QueueTimeline(Z1.Y.m(objArrCopyOf, i5), null);
    }

    private QueuedMediaItem getQueuedMediaItem(int i4) {
        QueuedMediaItem queuedMediaItem;
        return (i4 != this.queuedMediaItems.size() || (queuedMediaItem = this.fakeQueuedMediaItem) == null) ? (QueuedMediaItem) this.queuedMediaItems.get(i4) : queuedMediaItem;
    }

    public boolean contains(MediaItem mediaItem) {
        QueuedMediaItem queuedMediaItem = this.fakeQueuedMediaItem;
        if (queuedMediaItem != null && mediaItem.equals(queuedMediaItem.mediaItem)) {
            return true;
        }
        for (int i4 = 0; i4 < this.queuedMediaItems.size(); i4++) {
            if (mediaItem.equals(((QueuedMediaItem) this.queuedMediaItems.get(i4)).mediaItem)) {
                return true;
            }
        }
        return false;
    }

    public QueueTimeline copy() {
        return new QueueTimeline(this.queuedMediaItems, this.fakeQueuedMediaItem);
    }

    public QueueTimeline copyWithClearedFakeMediaItem() {
        return new QueueTimeline(this.queuedMediaItems, null);
    }

    public QueueTimeline copyWithFakeMediaItem(MediaItem mediaItem, long j4) {
        return new QueueTimeline(this.queuedMediaItems, new QueuedMediaItem(mediaItem, -1L, j4));
    }

    public QueueTimeline copyWithMovedMediaItems(int i4, int i5, int i6) {
        ArrayList arrayList = new ArrayList(this.queuedMediaItems);
        Util.moveItems(arrayList, i4, i5, i6);
        return new QueueTimeline(Z1.Y.o(arrayList), this.fakeQueuedMediaItem);
    }

    public QueueTimeline copyWithNewMediaItem(int i4, MediaItem mediaItem, long j4) {
        Assertions.checkArgument(i4 < this.queuedMediaItems.size() || (i4 == this.queuedMediaItems.size() && this.fakeQueuedMediaItem != null));
        if (i4 == this.queuedMediaItems.size()) {
            return new QueueTimeline(this.queuedMediaItems, new QueuedMediaItem(mediaItem, -1L, j4));
        }
        long j5 = ((QueuedMediaItem) this.queuedMediaItems.get(i4)).queueId;
        Z1.V v4 = new Z1.V();
        v4.d(this.queuedMediaItems.subList(0, i4));
        v4.c(new QueuedMediaItem(mediaItem, j5, j4));
        Z1.Y y3 = this.queuedMediaItems;
        v4.d(y3.subList(i4 + 1, y3.size()));
        return new QueueTimeline(v4.h(), this.fakeQueuedMediaItem);
    }

    public QueueTimeline copyWithNewMediaItems(int i4, List<MediaItem> list) {
        Z1.V v4 = new Z1.V(4);
        v4.e(this.queuedMediaItems.subList(0, i4));
        for (int i5 = 0; i5 < list.size(); i5++) {
            v4.a(new QueuedMediaItem(list.get(i5), -1L, androidx.media3.common.C.TIME_UNSET));
        }
        Z1.Y y3 = this.queuedMediaItems;
        v4.e(y3.subList(i4, y3.size()));
        return new QueueTimeline(v4.h(), this.fakeQueuedMediaItem);
    }

    public QueueTimeline copyWithRemovedMediaItems(int i4, int i5) {
        Z1.V v4 = new Z1.V(4);
        v4.e(this.queuedMediaItems.subList(0, i4));
        Z1.Y y3 = this.queuedMediaItems;
        v4.e(y3.subList(i5, y3.size()));
        return new QueueTimeline(v4.h(), this.fakeQueuedMediaItem);
    }

    @Override // androidx.media3.common.Timeline
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueueTimeline)) {
            return false;
        }
        QueueTimeline queueTimeline = (QueueTimeline) obj;
        return p000a.a.f0(this.queuedMediaItems, queueTimeline.queuedMediaItems) && p000a.a.f0(this.fakeQueuedMediaItem, queueTimeline.fakeQueuedMediaItem);
    }

    @Override // androidx.media3.common.Timeline
    public int getIndexOfPeriod(Object obj) {
        throw new UnsupportedOperationException();
    }

    public MediaItem getMediaItemAt(int i4) {
        if (i4 >= getWindowCount()) {
            return null;
        }
        return getQueuedMediaItem(i4).mediaItem;
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Period getPeriod(int i4, Timeline.Period period, boolean z3) {
        QueuedMediaItem queuedMediaItem = getQueuedMediaItem(i4);
        period.set(Long.valueOf(queuedMediaItem.queueId), null, i4, Util.msToUs(queuedMediaItem.durationMs), 0L);
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public int getPeriodCount() {
        return getWindowCount();
    }

    public long getQueueId(int i4) {
        if (i4 < 0 || i4 >= this.queuedMediaItems.size()) {
            return -1L;
        }
        return ((QueuedMediaItem) this.queuedMediaItems.get(i4)).queueId;
    }

    @Override // androidx.media3.common.Timeline
    public Object getUidOfPeriod(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Window getWindow(int i4, Timeline.Window window, long j4) {
        QueuedMediaItem queuedMediaItem = getQueuedMediaItem(i4);
        window.set(FAKE_WINDOW_UID, queuedMediaItem.mediaItem, null, androidx.media3.common.C.TIME_UNSET, androidx.media3.common.C.TIME_UNSET, androidx.media3.common.C.TIME_UNSET, true, false, null, 0L, Util.msToUs(queuedMediaItem.durationMs), i4, i4, 0L);
        return window;
    }

    @Override // androidx.media3.common.Timeline
    public int getWindowCount() {
        return this.queuedMediaItems.size() + (this.fakeQueuedMediaItem == null ? 0 : 1);
    }

    @Override // androidx.media3.common.Timeline
    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.queuedMediaItems, this.fakeQueuedMediaItem});
    }
}
