package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Format;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6617d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.trackselection.BaseTrackSelection.<init>(androidx.media3.common.TrackGroup, int[], int):void, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.<clinit>():void, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.selectAudioTrack(androidx.media3.exoplayer.trackselection.MappingTrackSelector$MappedTrackInfo, int[][][], int[], androidx.media3.exoplayer.trackselection.DefaultTrackSelector$Parameters):android.util.Pair<androidx.media3.exoplayer.trackselection.ExoTrackSelection$Definition, java.lang.Integer>, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.selectImageTrack(androidx.media3.exoplayer.trackselection.MappingTrackSelector$MappedTrackInfo, int[][][], androidx.media3.exoplayer.trackselection.DefaultTrackSelector$Parameters):android.util.Pair<androidx.media3.exoplayer.trackselection.ExoTrackSelection$Definition, java.lang.Integer>, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.selectTextTrack(androidx.media3.exoplayer.trackselection.MappingTrackSelector$MappedTrackInfo, int[][][], androidx.media3.exoplayer.trackselection.DefaultTrackSelector$Parameters, java.lang.String):android.util.Pair<androidx.media3.exoplayer.trackselection.ExoTrackSelection$Definition, java.lang.Integer>, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.selectVideoTrack(androidx.media3.exoplayer.trackselection.MappingTrackSelector$MappedTrackInfo, int[][][], int[], androidx.media3.exoplayer.trackselection.DefaultTrackSelector$Parameters):android.util.Pair<androidx.media3.exoplayer.trackselection.ExoTrackSelection$Definition, java.lang.Integer>, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.VideoTrackInfo.compareSelections(java.util.List<androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo>, java.util.List<androidx.media3.exoplayer.trackselection.DefaultTrackSelector$VideoTrackInfo>):int] */
    public /* synthetic */ b(int i4) {
        this.f6617d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.trackselection.BaseTrackSelection.a(androidx.media3.common.Format, androidx.media3.common.Format):int */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.trackselection.DefaultTrackSelector.e(java.lang.Integer, java.lang.Integer):int */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6617d) {
            case 0:
                return DefaultTrackSelector.ImageTrackInfo.compareSelections((List) obj, (List) obj2);
            case 1:
                return DefaultTrackSelector.AudioTrackInfo.compareSelections((List) obj, (List) obj2);
            case 2:
                return DefaultTrackSelector.VideoTrackInfo.compareSelections((List) obj, (List) obj2);
            case 3:
                return DefaultTrackSelector.TextTrackInfo.compareSelections((List) obj, (List) obj2);
            case 4:
                return DefaultTrackSelector.VideoTrackInfo.compareNonQualityPreferences((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
            case 5:
                return DefaultTrackSelector.VideoTrackInfo.compareQualityPreferences((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
            case 6:
                return BaseTrackSelection.lambda$new$0((Format) obj, (Format) obj2);
            default:
                return DefaultTrackSelector.lambda$static$0((Integer) obj, (Integer) obj2);
        }
    }
}
