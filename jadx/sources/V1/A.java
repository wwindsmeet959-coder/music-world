package V1;

import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.Settings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f3710e;

    public /* synthetic */ A(S2 s3, int i4) {
        this.f3709d = i4;
        this.f3710e = s3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        String str;
        switch (this.f3709d) {
            case 0:
                this.f3710e.y(((Boolean) obj).booleanValue());
                break;
            case 1:
                U1.c cVar = (U1.c) obj;
                E2.l.e("it", cVar);
                S2 s3 = this.f3710e;
                s3.getClass();
                T2.Q q4 = s3.f4231q;
                q4.getClass();
                q4.i(null, cVar);
                break;
            case 2:
                this.f3710e.S(((Double) obj).doubleValue());
                break;
            case 3:
                this.f3710e.S(((Double) obj).doubleValue());
                break;
            case 4:
                float fFloatValue = ((Float) obj).floatValue();
                S2 s4 = this.f3710e;
                s4.getClass();
                s4.n0(new G1(E1.b.B(fFloatValue, 0.0f, 1.0f), 3));
                break;
            case 5:
                float fFloatValue2 = ((Float) obj).floatValue();
                S2 s5 = this.f3710e;
                s5.getClass();
                s5.n0(new G1(fFloatValue2, 1));
                if (Math.abs(fFloatValue2 - 1.0f) < 0.01f) {
                    str = "Normal playback speed";
                } else {
                    str = "Playback speed " + fFloatValue2 + "×";
                }
                s5.Z(str, "default");
                break;
            case 6:
                String str2 = (String) obj;
                E2.l.e("it", str2);
                this.f3710e.m0("theme", str2);
                break;
            case 7:
                this.f3710e.l0("reducedMotion", ((Boolean) obj).booleanValue());
                break;
            case 8:
                float fFloatValue3 = ((Float) obj).floatValue();
                S2 s6 = this.f3710e;
                s6.getClass();
                s6.n0(new G1(fFloatValue3, 2));
                break;
            case 9:
                this.f3710e.l0("launchAnimation", ((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f3710e.l0("launchSound", ((Boolean) obj).booleanValue());
                break;
            case 11:
                this.f3710e.l0("reducedMotion", ((Boolean) obj).booleanValue());
                break;
            case 12:
                Float f4 = (Float) obj;
                f4.getClass();
                S2.j0(this.f3710e, f4, null, null, null, null, null, null, 254);
                break;
            case 13:
                Float f5 = (Float) obj;
                f5.getClass();
                S2.j0(this.f3710e, null, f5, null, null, null, null, null, 253);
                break;
            case 14:
                Float f6 = (Float) obj;
                f6.getClass();
                S2.j0(this.f3710e, null, null, f6, null, null, null, null, 251);
                break;
            case 15:
                Float f7 = (Float) obj;
                f7.getClass();
                S2.j0(this.f3710e, null, null, null, f7, null, null, null, 247);
                break;
            case 16:
                Float f8 = (Float) obj;
                f8.getClass();
                S2.j0(this.f3710e, null, null, null, null, f8, null, null, 239);
                break;
            case 17:
                Float f9 = (Float) obj;
                f9.getClass();
                S2.j0(this.f3710e, null, null, null, null, null, f9, null, 223);
                break;
            case 18:
                Float f10 = (Float) obj;
                f10.getClass();
                S2.j0(this.f3710e, null, null, null, null, null, null, f10, 191);
                break;
            case 19:
                final int iRound = Math.round(((Float) obj).floatValue() * 12.0f);
                S2 s7 = this.f3710e;
                s7.getClass();
                s7.n0(new D2.c() { // from class: V1.d2
                    @Override // D2.c
                    public final Object invoke(Object obj2) {
                        Settings settings = (Settings) obj2;
                        E2.l.e("it", settings);
                        return settings.copy((7864319 & 1) != 0 ? settings.theme : null, (7864319 & 2) != 0 ? settings.quality : null, (7864319 & 4) != 0 ? settings.glassIntensity : 0.0f, (7864319 & 8) != 0 ? settings.frostIntensity : 0.0f, (7864319 & 16) != 0 ? settings.refractionIntensity : 0.0f, (7864319 & 32) != 0 ? settings.reflectionIntensity : 0.0f, (7864319 & 64) != 0 ? settings.thicknessIntensity : 0.0f, (7864319 & 128) != 0 ? settings.animationSpeed : 0.0f, (7864319 & 256) != 0 ? settings.physicsSensitivity : 0.0f, (7864319 & 512) != 0 ? settings.reducedMotion : false, (7864319 & 1024) != 0 ? settings.artworkTransition : null, (7864319 & 2048) != 0 ? settings.lyricStyle : null, (7864319 & 4096) != 0 ? settings.visualizer : false, (7864319 & 8192) != 0 ? settings.crossfade : E1.b.C(iRound, 0, 12), (7864319 & 16384) != 0 ? settings.gapless : false, (7864319 & 32768) != 0 ? settings.playbackSpeed : 0.0f, (7864319 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? settings.equalizerEnabled : false, (7864319 & 131072) != 0 ? settings.equalizer : null, (7864319 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? settings.volume : 0.0f, (7864319 & 524288) != 0 ? settings.muted : false, (7864319 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? settings.launchAnimation : false, (7864319 & 2097152) != 0 ? settings.launchSound : false, (7864319 & 4194304) != 0 ? settings.launchDuration : 0.0f);
                    }
                });
                break;
            case 20:
                this.f3710e.l0("visualizer", ((Boolean) obj).booleanValue());
                break;
            case 21:
                this.f3710e.l0("gapless", ((Boolean) obj).booleanValue());
                break;
            case 22:
                float fFloatValue4 = ((Float) obj).floatValue();
                S2 s8 = this.f3710e;
                s8.getClass();
                s8.n0(new G1(fFloatValue4, 1));
                break;
            case 23:
                float fFloatValue5 = ((Float) obj).floatValue();
                S2 s9 = this.f3710e;
                s9.getClass();
                s9.n0(new G1(E1.b.B(fFloatValue5, 0.0f, 1.0f), 3));
                break;
            default:
                this.f3710e.l0("equalizerEnabled", ((Boolean) obj).booleanValue());
                break;
        }
        return p064q2.y.f10150a;
    }
}
