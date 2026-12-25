package V1;

import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.Settings;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: V1.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0215b2 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4475f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0215b2(String str, boolean z3) {
        this.f4473d = 2;
        this.f4475f = str;
        this.f4474e = z3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        ArrayList arrayListQ;
        ArrayList arrayListQ2;
        ArrayList arrayListQ3;
        switch (this.f4473d) {
            case 0:
                LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
                E2.l.e("lib", librarySnapshot);
                boolean z3 = this.f4474e;
                String str = this.f4475f;
                if (z3) {
                    List<String> likedTrackIds = librarySnapshot.getLikedTrackIds();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : likedTrackIds) {
                        if (!E2.l.a((String) obj2, str)) {
                            arrayList.add(obj2);
                        }
                    }
                    arrayListQ = arrayList;
                } else {
                    arrayListQ = p067r2.l.Q(p016e1.f.l(str), librarySnapshot.getLikedTrackIds());
                }
                return LibrarySnapshot.copy$default(librarySnapshot, arrayListQ, null, null, null, null, 30, null);
            case 1:
                LibrarySnapshot librarySnapshot2 = (LibrarySnapshot) obj;
                E2.l.e("lib", librarySnapshot2);
                String str2 = this.f4475f;
                if (this.f4474e) {
                    List<String> followedArtistIds = librarySnapshot2.getFollowedArtistIds();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : followedArtistIds) {
                        if (!E2.l.a((String) obj3, str2)) {
                            arrayList2.add(obj3);
                        }
                    }
                    arrayListQ2 = arrayList2;
                } else {
                    arrayListQ2 = p067r2.l.Q(p016e1.f.l(str2), librarySnapshot2.getFollowedArtistIds());
                }
                return LibrarySnapshot.copy$default(librarySnapshot2, null, null, arrayListQ2, null, null, 27, null);
            case 2:
                Settings settings = (Settings) obj;
                E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings);
                String str3 = this.f4475f;
                int iHashCode = str3.hashCode();
                boolean z4 = this.f4474e;
                switch (iHashCode) {
                    case -1807082220:
                        return str3.equals("reducedMotion") ? settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : z4, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f) : settings;
                    case -1028262897:
                        return !str3.equals("equalizerEnabled") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : z4, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case -319457058:
                        return !str3.equals("visualizer") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : z4, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case -241300196:
                        return !str3.equals("launchSound") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : z4, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case -192621201:
                        return !str3.equals("gapless") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : z4, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    case 1513459985:
                        return !str3.equals("launchAnimation") ? settings : settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : z4, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    default:
                        return settings;
                }
            default:
                LibrarySnapshot librarySnapshot3 = (LibrarySnapshot) obj;
                E2.l.e("lib", librarySnapshot3);
                String str4 = this.f4475f;
                if (this.f4474e) {
                    List<String> savedAlbumIds = librarySnapshot3.getSavedAlbumIds();
                    arrayListQ3 = new ArrayList();
                    for (Object obj4 : savedAlbumIds) {
                        if (!E2.l.a((String) obj4, str4)) {
                            arrayListQ3.add(obj4);
                        }
                    }
                } else {
                    arrayListQ3 = p067r2.l.Q(p016e1.f.l(str4), librarySnapshot3.getSavedAlbumIds());
                }
                return LibrarySnapshot.copy$default(librarySnapshot3, null, arrayListQ3, null, null, null, 29, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0215b2(boolean z3, String str, int i4) {
        this.f4473d = i4;
        this.f4474e = z3;
        this.f4475f = str;
    }
}
