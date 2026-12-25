package T;

import Z1.V;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import androidx.media3.exoplayer.source.preload.PreloadException;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.RandomTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.extractor.ts.SeiReader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements ListenerSet.Event, DefaultTrackSelector.TrackInfo.Factory, TrackSelectionUtil.AdaptiveTrackSelectionFactory, BinarySearchSeeker.SeekTimestampConverter, Consumer, ReorderingSeiMessageQueue.SeiConsumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3274e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(int i4, Object obj) {
        this.f3273d = i4;
        this.f3274e = obj;
    }

    public void a() {
        E2.m mVar = (E2.m) this.f3274e;
        synchronized (p.f3300b) {
            p.f3305g = p067r2.l.P((List) p.f3305g, mVar);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.text.SubtitleExtractor.a(androidx.media3.extractor.text.SubtitleExtractor, androidx.media3.extractor.text.CuesWithTiming):void */
    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f3273d) {
            case 6:
                ((SubtitleExtractor) this.f3274e).lambda$parseAndWriteToOutput$0((CuesWithTiming) obj);
                break;
            default:
                ((V) this.f3274e).a((CuesWithTiming) obj);
                break;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.ts.SeiReader.a(androidx.media3.extractor.ts.SeiReader, long, androidx.media3.common.util.ParsableByteArray):void */
    @Override // androidx.media3.container.ReorderingSeiMessageQueue.SeiConsumer
    public void consume(long j4, ParsableByteArray parsableByteArray) {
        ((SeiReader) this.f3274e).lambda$new$0(j4, parsableByteArray);
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i4, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectImageTrack$4((DefaultTrackSelector.Parameters) this.f3274e, i4, trackGroup, iArr);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.trackselection.RandomTrackSelection.Factory.a(androidx.media3.exoplayer.trackselection.RandomTrackSelection$Factory, androidx.media3.exoplayer.trackselection.ExoTrackSelection$Definition):androidx.media3.exoplayer.trackselection.ExoTrackSelection */
    @Override // androidx.media3.exoplayer.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.f3274e).lambda$createTrackSelections$0(definition);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f3273d) {
            case 1:
                BasePreloadManager.lambda$onPreloadCompleted$1((MediaSource) this.f3274e, (BasePreloadManager.Listener) obj);
                break;
            default:
                ((BasePreloadManager.Listener) obj).onError((PreloadException) this.f3274e);
                break;
        }
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long j4) {
        return ((FlacStreamMetadata) this.f3274e).getSampleNumber(j4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h(D2.e eVar) {
        this.f3273d = 0;
        this.f3274e = (E2.m) eVar;
    }
}
