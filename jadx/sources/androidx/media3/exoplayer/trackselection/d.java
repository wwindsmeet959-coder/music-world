package androidx.media3.exoplayer.trackselection;

import android.os.Bundle;
import androidx.media3.exoplayer.source.TrackGroupArray;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Y1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6622d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.trackselection.DefaultTrackSelector.Parameters.putSelectionOverridesToBundle(android.os.Bundle, android.util.SparseArray<java.util.Map<androidx.media3.exoplayer.source.TrackGroupArray, androidx.media3.exoplayer.trackselection.DefaultTrackSelector$SelectionOverride>>):void, androidx.media3.exoplayer.trackselection.DefaultTrackSelector.Parameters.Builder.setSelectionOverridesFromBundle(android.os.Bundle):void] */
    public /* synthetic */ d(int i4) {
        this.f6622d = i4;
    }

    @Override // Y1.d
    public final Object apply(Object obj) {
        switch (this.f6622d) {
            case 0:
                return ((TrackGroupArray) obj).toBundle();
            case 1:
                return ((DefaultTrackSelector.SelectionOverride) obj).toBundle();
            case 2:
                return TrackGroupArray.fromBundle((Bundle) obj);
            default:
                return DefaultTrackSelector.SelectionOverride.fromBundle((Bundle) obj);
        }
    }
}
