package Y1;

import androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5323d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.<clinit>():void] */
    public /* synthetic */ l(int i4) {
        this.f5323d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager.a():java.lang.String */
    @Override // Y1.j
    public final Object get() {
        switch (this.f5323d) {
            case 0:
                throw new IllegalStateException();
            default:
                return DefaultPlaybackSessionManager.generateDefaultSessionId();
        }
    }
}
