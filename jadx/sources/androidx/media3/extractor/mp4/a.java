package androidx.media3.extractor.mp4;

import Y1.d;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingSeiMessageQueue;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements d, ReorderingSeiMessageQueue.SeiConsumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentedMp4Extractor f6671d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.extractor.mp4.FragmentedMp4Extractor.<init>(androidx.media3.extractor.text.SubtitleParser$Factory, int, androidx.media3.common.util.TimestampAdjuster, androidx.media3.extractor.mp4.Track, java.util.List<androidx.media3.common.Format>, androidx.media3.extractor.TrackOutput):void, androidx.media3.extractor.mp4.FragmentedMp4Extractor.onMoovContainerAtomRead(androidx.media3.container.Mp4Box$ContainerBox):void] */
    public /* synthetic */ a(FragmentedMp4Extractor fragmentedMp4Extractor) {
        this.f6671d = fragmentedMp4Extractor;
    }

    @Override // Y1.d
    public Object apply(Object obj) {
        return this.f6671d.modifyTrack((Track) obj);
    }

    @Override // androidx.media3.container.ReorderingSeiMessageQueue.SeiConsumer
    public void consume(long j4, ParsableByteArray parsableByteArray) {
        this.f6671d.lambda$new$2(j4, parsableByteArray);
    }
}
