package V1;

import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.remote.YtMusicClient;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: V1.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0240g2 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4611e;

    public /* synthetic */ C0240g2(int i4, ArrayList arrayList) {
        this.f4610d = i4;
        this.f4611e = arrayList;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f4610d) {
            case 0:
                LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
                E2.l.e("lib", librarySnapshot);
                return LibrarySnapshot.copy$default(librarySnapshot, p067r2.l.Q(this.f4611e, librarySnapshot.getLikedTrackIds()), null, null, null, null, 30, null);
            case 1:
                Settings settings = (Settings) obj;
                E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings);
                return settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : true, (7864319 & 131072) != 0 ? settings.equalizer : this.f4611e, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
            case 2:
                return YtMusicClient.pickThumb$lambda$12(this.f4611e, (JSONObject) obj);
            case 3:
                return YtMusicClient.extractShelves$lambda$49(this.f4611e, (JSONObject) obj);
            default:
                return YtMusicClient.searchSongs$lambda$22(this.f4611e, (JSONObject) obj);
        }
    }
}
