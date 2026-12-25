package androidx.media3.exoplayer.offline;

import androidx.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements TrackSelector.InvalidationListener {
    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    public final void onTrackSelectionsInvalidated() {
        DownloadHelper.lambda$new$2();
    }
}
