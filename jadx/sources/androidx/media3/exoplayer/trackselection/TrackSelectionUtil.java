package androidx.media3.exoplayer.trackselection;

import Z1.V;
import Z1.W;
import Z1.Y;
import Z1.z0;
import android.graphics.Point;
import android.os.SystemClock;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class TrackSelectionUtil {

    public interface AdaptiveTrackSelectionFactory {
        ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition);
    }

    private TrackSelectionUtil() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Tracks buildTracks(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelection[] trackSelectionArr) {
        z0 z0VarT;
        List[] listArr = new List[trackSelectionArr.length];
        for (int i4 = 0; i4 < trackSelectionArr.length; i4++) {
            TrackSelection trackSelection = trackSelectionArr[i4];
            if (trackSelection != null) {
                z0VarT = Y.t(trackSelection);
            } else {
                W w3 = Y.f5444e;
                z0VarT = z0.f5540h;
            }
            listArr[i4] = z0VarT;
        }
        return buildTracks(mappedTrackInfo, (List<? extends TrackSelection>[]) listArr);
    }

    public static LoadErrorHandlingPolicy.FallbackOptions createFallbackOptions(ExoTrackSelection exoTrackSelection) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = exoTrackSelection.length();
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (exoTrackSelection.isTrackExcluded(i5, jElapsedRealtime)) {
                i4++;
            }
        }
        return new LoadErrorHandlingPolicy.FallbackOptions(1, 0, length, i4);
    }

    public static ExoTrackSelection[] createTrackSelectionsForDefinitions(ExoTrackSelection.Definition[] definitionArr, AdaptiveTrackSelectionFactory adaptiveTrackSelectionFactory) {
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        boolean z3 = false;
        for (int i4 = 0; i4 < definitionArr.length; i4++) {
            ExoTrackSelection.Definition definition = definitionArr[i4];
            if (definition != null) {
                int[] iArr = definition.tracks;
                if (iArr.length <= 1 || z3) {
                    exoTrackSelectionArr[i4] = new FixedTrackSelection(definition.group, iArr[0], definition.type);
                } else {
                    exoTrackSelectionArr[i4] = adaptiveTrackSelectionFactory.createAdaptiveTrackSelection(definition);
                    z3 = true;
                }
            }
        }
        return exoTrackSelectionArr;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    public static Point getMaxVideoSizeInViewport(boolean z3, int i4, int i5, int i6, int i7) {
        if (z3) {
            if ((i6 > i7) == (i4 > i5)) {
                i5 = i4;
                i4 = i5;
            }
        } else {
            i5 = i4;
            i4 = i5;
        }
        int i8 = i6 * i4;
        int i9 = i7 * i5;
        return i8 >= i9 ? new Point(i5, Util.ceilDivide(i9, i6)) : new Point(Util.ceilDivide(i8, i7), i4);
    }

    @Deprecated
    public static DefaultTrackSelector.Parameters updateParametersWithOverride(DefaultTrackSelector.Parameters parameters, int i4, TrackGroupArray trackGroupArray, boolean z3, DefaultTrackSelector.SelectionOverride selectionOverride) {
        DefaultTrackSelector.Parameters.Builder rendererDisabled = parameters.buildUpon().clearSelectionOverrides(i4).setRendererDisabled(i4, z3);
        if (selectionOverride != null) {
            rendererDisabled.setSelectionOverride(i4, trackGroupArray, selectionOverride);
        }
        return rendererDisabled.build();
    }

    public static Tracks buildTracks(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, List<? extends TrackSelection>[] listArr) {
        boolean z3;
        V v4 = new V(4);
        for (int i4 = 0; i4 < mappedTrackInfo.getRendererCount(); i4++) {
            TrackGroupArray trackGroups = mappedTrackInfo.getTrackGroups(i4);
            List<? extends TrackSelection> list = listArr[i4];
            for (int i5 = 0; i5 < trackGroups.length; i5++) {
                TrackGroup trackGroup = trackGroups.get(i5);
                boolean z4 = mappedTrackInfo.getAdaptiveSupport(i4, i5, false) != 0;
                int i6 = trackGroup.length;
                int[] iArr = new int[i6];
                boolean[] zArr = new boolean[i6];
                for (int i7 = 0; i7 < trackGroup.length; i7++) {
                    iArr[i7] = mappedTrackInfo.getTrackSupport(i4, i5, i7);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= list.size()) {
                            z3 = false;
                            break;
                        }
                        TrackSelection trackSelection = list.get(i8);
                        if (trackSelection.getTrackGroup().equals(trackGroup) && trackSelection.indexOf(i7) != -1) {
                            z3 = true;
                            break;
                        }
                        i8++;
                    }
                    zArr[i7] = z3;
                }
                v4.a(new Tracks.Group(trackGroup, z4, iArr, zArr));
            }
        }
        TrackGroupArray unmappedTrackGroups = mappedTrackInfo.getUnmappedTrackGroups();
        for (int i9 = 0; i9 < unmappedTrackGroups.length; i9++) {
            TrackGroup trackGroup2 = unmappedTrackGroups.get(i9);
            int[] iArr2 = new int[trackGroup2.length];
            Arrays.fill(iArr2, 0);
            v4.a(new Tracks.Group(trackGroup2, false, iArr2, new boolean[trackGroup2.length]));
        }
        return new Tracks(v4.h());
    }
}
