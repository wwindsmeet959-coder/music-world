package androidx.media3.extractor.jpeg;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class MotionPhotoDescription {
    public final List<ContainerItem> items;
    public final long photoPresentationTimestampUs;

    public static final class ContainerItem {
        public final long length;
        public final String mime;
        public final long padding;
        public final String semantic;

        public ContainerItem(String str, String str2, long j4, long j5) {
            this.mime = str;
            this.semantic = str2;
            this.length = j4;
            this.padding = j5;
        }
    }

    public MotionPhotoDescription(long j4, List<ContainerItem> list) {
        this.photoPresentationTimestampUs = j4;
        this.items = list;
    }

    public MotionPhotoMetadata getMotionPhotoMetadata(long j4) {
        long j5;
        if (this.items.size() < 2) {
            return null;
        }
        long j6 = j4;
        long j7 = -1;
        long j8 = -1;
        long j9 = -1;
        long j10 = -1;
        boolean z3 = false;
        for (int size = this.items.size() - 1; size >= 0; size--) {
            ContainerItem containerItem = this.items.get(size);
            boolean zEquals = MimeTypes.VIDEO_MP4.equals(containerItem.mime) | z3;
            if (size == 0) {
                j6 -= containerItem.padding;
                j5 = 0;
            } else {
                j5 = j6 - containerItem.length;
            }
            long j11 = j6;
            j6 = j5;
            if (!zEquals || j6 == j11) {
                z3 = zEquals;
            } else {
                j10 = j11 - j6;
                j9 = j6;
                z3 = false;
            }
            if (size == 0) {
                j7 = j6;
                j8 = j11;
            }
        }
        if (j9 == -1 || j10 == -1 || j7 == -1 || j8 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j7, j8, this.photoPresentationTimestampUs, j9, j10);
    }
}
