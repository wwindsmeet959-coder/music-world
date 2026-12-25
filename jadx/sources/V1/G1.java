package V1;

import I0.C0091h;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.Settings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G1 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f3872e;

    public /* synthetic */ G1(float f4, int i4) {
        this.f3871d = i4;
        this.f3872e = f4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3871d) {
            case 0:
                p077u0.F f4 = (p077u0.F) obj;
                E2.l.e("$this$drawWithContent", f4);
                p015e0.b bVar = f4.f11158d;
                float fE = p005b0.f.e(bVar.b()) * this.f3872e;
                float fB = p005b0.f.b(bVar.b());
                C0091h c0091h = bVar.f7680e;
                long jO = c0091h.o();
                c0091h.j().n();
                try {
                    ((C0091h) ((A.G) c0091h.f1744e).f30e).j().i(0.0f, 0.0f, fE, fB, 1);
                    f4.c();
                    return p064q2.y.f10150a;
                } finally {
                    p046m0.a.j(c0091h, jO);
                }
            case 1:
                Settings settings = (Settings) obj;
                E2.l.e("it", settings);
                return settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : 0, (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : this.f3872e, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
            case 2:
                Settings settings2 = (Settings) obj;
                E2.l.e("it", settings2);
                return settings2.copy((7864319 & 1) != 0 ? settings2.theme : null, (7864319 & 2) != 0 ? settings2.quality : null, (7864319 & 4) != 0 ? settings2.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings2.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings2.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings2.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings2.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings2.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings2.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings2.reducedMotion : false, (7864319 & 1024) != 0 ? settings2.artworkTransition : null, (7864319 & 2048) != 0 ? settings2.lyricStyle : null, (7864319 & 4096) != 0 ? settings2.visualizer : false, (7864319 & 8192) != 0 ? settings2.crossfade : 0, (7864319 & 16384) != 0 ? settings2.gapless : false, (7864319 & 32768) != 0 ? settings2.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings2.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings2.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings2.volume : 0.0f, (7864319 & 524288) != 0 ? settings2.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings2.launchAnimation : false, (7864319 & 2097152) != 0 ? settings2.launchSound : false, (7864319 & 4194304) != 0 ? settings2.launchDuration : E1.b.B(this.f3872e, 1.5f, 4.0f));
            case 3:
                Settings settings3 = (Settings) obj;
                E2.l.e("it", settings3);
                float f5 = this.f3872e;
                return settings3.copy((7864319 & 1) != 0 ? settings3.theme : null, (7864319 & 2) != 0 ? settings3.quality : null, (7864319 & 4) != 0 ? settings3.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings3.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings3.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings3.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings3.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings3.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings3.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings3.reducedMotion : false, (7864319 & 1024) != 0 ? settings3.artworkTransition : null, (7864319 & 2048) != 0 ? settings3.lyricStyle : null, (7864319 & 4096) != 0 ? settings3.visualizer : false, (7864319 & 8192) != 0 ? settings3.crossfade : 0, (7864319 & 16384) != 0 ? settings3.gapless : false, (7864319 & 32768) != 0 ? settings3.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings3.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings3.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings3.volume : f5, (7864319 & 524288) != 0 ? settings3.muted : f5 > 0.0f ? false : settings3.getMuted(), (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings3.launchAnimation : false, (7864319 & 2097152) != 0 ? settings3.launchSound : false, (7864319 & 4194304) != 0 ? settings3.launchDuration : 0.0f);
            case 4:
                p009c0.M m4 = (p009c0.M) obj;
                E2.l.e("$this$graphicsLayer", m4);
                float f6 = this.f3872e;
                float fSin = (float) Math.sin(((double) f6) * 3.141592653589793d);
                m4.j(1.0f - (0.45f * fSin));
                m4.k(1.0f - (fSin * 0.22f));
                m4.i((-16.0f) * f6);
                m4.c(E1.b.B(1.0f - (f6 * f6), 0.0f, 1.0f));
                return p064q2.y.f10150a;
            case 5:
                p009c0.M m5 = (p009c0.M) obj;
                E2.l.e("$this$graphicsLayer", m5);
                float f7 = this.f3872e;
                m5.c(E1.b.B(1.0f - f7, 0.0f, 1.0f));
                float f8 = (f7 * 0.06f) + 1.0f;
                m5.j(f8);
                m5.k(f8);
                return p064q2.y.f10150a;
            default:
                p009c0.M m6 = (p009c0.M) obj;
                E2.l.e("$this$graphicsLayer", m6);
                float f9 = this.f3872e;
                m6.c(E1.b.B(1.0f - f9, 0.0f, 1.0f));
                float f10 = 1.14f - (0.14f * f9);
                m6.j(f10);
                m6.k(f10);
                m6.i(f9 * 8.0f);
                return p064q2.y.f10150a;
        }
    }
}
