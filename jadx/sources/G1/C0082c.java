package G1;

import J.J;
import Q2.AbstractC0174s;
import V1.G;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: G1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0082c implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1339d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [G2.a.b(boolean, boolean, float, int, D2.a, J.p, int):void, Q2.s.<clinit>():void, V1.S2.v():void, V1.t2.onPlayerError(androidx.media3.common.PlaybackException):void, android.support.v4.media.session.b.p(V1.j4, V1.S2, J.p, int):void, e3.j.<clinit>():void, e3.p.<clinit>():void, e3.s.<clinit>():void, kotlinx.serialization.json.c.toString():java.lang.String] */
    public /* synthetic */ C0082c(int i4) {
        this.f1339d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.LibrarySnapshot.copy$default(com.ar.music.app.data.LibrarySnapshot, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, int, java.lang.Object):com.ar.music.app.data.LibrarySnapshot */
    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.Settings.copy$default(com.ar.music.app.data.Settings, java.lang.String, java.lang.String, float, float, float, float, float, float, float, boolean, java.lang.String, java.lang.String, boolean, int, boolean, float, boolean, java.util.List, float, boolean, boolean, boolean, float, int, java.lang.Object):com.ar.music.app.data.Settings */
    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f1339d) {
            case 0:
                return p064q2.y.f10150a;
            case 1:
                return (i) obj;
            case 2:
                p079u2.g gVar = (p079u2.g) obj;
                if (gVar instanceof AbstractC0174s) {
                    return (AbstractC0174s) gVar;
                }
                return null;
            case 3:
                return String.valueOf(((Integer) obj).intValue());
            case 4:
                ((Boolean) obj).getClass();
                return p064q2.y.f10150a;
            case 5:
                Track track = (Track) obj;
                E2.l.e("it", track);
                return track.getId();
            case 6:
                E2.l.e("$this$DisposableEffect", (J) obj);
                return new G(1);
            case 7:
                Long l4 = (Long) obj;
                l4.longValue();
                return l4;
            case 8:
                Settings settings = (Settings) obj;
                E2.l.e("it", settings);
                return settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.62f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.38f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.6f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.62f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.58f, (7864319 & 128) != 0 ? settings.animationSpeed : 1.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.7f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
            case 9:
                Settings settings2 = (Settings) obj;
                E2.l.e(CmcdData.Factory.STREAMING_FORMAT_SS, settings2);
                return new Settings((String) null, (String) null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, settings2.getReducedMotion(), (String) null, (String) null, false, 0, false, 0.0f, false, (List) null, settings2.getVolume(), settings2.getMuted(), false, false, 0.0f, 7601663, (E2.g) null);
            case 10:
                LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
                E2.l.e("it", librarySnapshot);
                return LibrarySnapshot.copy$default(librarySnapshot, null, null, null, null, p067r2.t.f10570d, 15, null);
            case 11:
                Throwable th = (Throwable) obj;
                E2.l.e("it", th);
                return th.getCause();
            case 12:
                Throwable th2 = (Throwable) obj;
                E2.l.e("it", th2);
                return th2.getMessage();
            case 13:
                Settings settings3 = (Settings) obj;
                E2.l.e("it", settings3);
                return settings3.copy((7864319 & 1) != 0 ? settings3.theme : null, (7864319 & 2) != 0 ? settings3.quality : null, (7864319 & 4) != 0 ? settings3.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings3.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings3.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings3.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings3.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings3.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings3.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings3.reducedMotion : false, (7864319 & 1024) != 0 ? settings3.artworkTransition : null, (7864319 & 2048) != 0 ? settings3.lyricStyle : null, (7864319 & 4096) != 0 ? settings3.visualizer : false, (7864319 & 8192) != 0 ? settings3.crossfade : 0, (7864319 & 16384) != 0 ? settings3.gapless : false, (7864319 & 32768) != 0 ? settings3.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings3.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings3.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings3.volume : 0.0f, (7864319 & 524288) != 0 ? settings3.muted : !settings3.getMuted(), (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings3.launchAnimation : false, (7864319 & 2097152) != 0 ? settings3.launchSound : false, (7864319 & 4194304) != 0 ? settings3.launchDuration : 0.0f);
            case 14:
                Track track2 = (Track) obj;
                E2.l.e("it", track2);
                return track2.getId();
            case 15:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 16:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 17:
                E2.l.e("<this>", (b3.a) obj);
                return p064q2.y.f10150a;
            case 18:
                b3.a aVar = (b3.a) obj;
                E2.l.e("$this$buildSerialDescriptor", aVar);
                b3.a.a(aVar, "JsonPrimitive", new e3.k(new F1.e(10)));
                b3.a.a(aVar, "JsonNull", new e3.k(new F1.e(11)));
                b3.a.a(aVar, "JsonLiteral", new e3.k(new F1.e(12)));
                b3.a.a(aVar, "JsonObject", new e3.k(new F1.e(13)));
                b3.a.a(aVar, "JsonArray", new e3.k(new F1.e(14)));
                return p064q2.y.f10150a;
            default:
                Map.Entry entry = (Map.Entry) obj;
                E2.l.e("<destruct>", entry);
                String str = (String) entry.getKey();
                kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) entry.getValue();
                StringBuilder sb = new StringBuilder();
                f3.v.a(sb, str);
                sb.append(':');
                sb.append(bVar);
                String string = sb.toString();
                E2.l.d("toString(...)", string);
                return string;
        }
    }
}
