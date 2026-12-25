package com.ar.music.app.data;

import E2.l;
import Z2.d;
import androidx.media3.common.C;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.session.MediaUtils;
import c3.a;
import c3.b;
import d3.B;
import d3.C0571f;
import d3.C0586v;
import d3.InterfaceC0587w;
import d3.M;
import d3.O;
import d3.W;
import d3.a0;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p064q2.c;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class Settings$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final Settings$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        Settings$$serializer settings$$serializer = new Settings$$serializer();
        INSTANCE = settings$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.Settings", settings$$serializer, 23);
        o4.m("theme", true);
        o4.m("quality", true);
        o4.m("glassIntensity", true);
        o4.m("frostIntensity", true);
        o4.m("refractionIntensity", true);
        o4.m("reflectionIntensity", true);
        o4.m("thicknessIntensity", true);
        o4.m("animationSpeed", true);
        o4.m("physicsSensitivity", true);
        o4.m("reducedMotion", true);
        o4.m("artworkTransition", true);
        o4.m("lyricStyle", true);
        o4.m("visualizer", true);
        o4.m("crossfade", true);
        o4.m("gapless", true);
        o4.m("playbackSpeed", true);
        o4.m("equalizerEnabled", true);
        o4.m("equalizer", true);
        o4.m("volume", true);
        o4.m("muted", true);
        o4.m("launchAnimation", true);
        o4.m("launchSound", true);
        o4.m("launchDuration", true);
        descriptor = o4;
    }

    private Settings$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = Settings.$childSerializers[17];
        a0 a0Var = a0.f7609a;
        C0586v c0586v = C0586v.f7667a;
        C0571f c0571f = C0571f.f7622a;
        return new KSerializer[]{a0Var, a0Var, c0586v, c0586v, c0586v, c0586v, c0586v, c0586v, c0586v, c0571f, a0Var, a0Var, c0571f, B.f7561a, c0571f, c0586v, c0571f, kSerializer, c0586v, c0571f, c0571f, c0571f, c0586v};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final Settings deserialize(Decoder decoder) {
        int i4;
        int i5;
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = Settings.$childSerializers;
        List list = null;
        String strH = null;
        String strH2 = null;
        String strH3 = null;
        String strH4 = null;
        float fC = 0.0f;
        float fC2 = 0.0f;
        float fC3 = 0.0f;
        float fC4 = 0.0f;
        float fC5 = 0.0f;
        float fC6 = 0.0f;
        float fC7 = 0.0f;
        float fC8 = 0.0f;
        float fC9 = 0.0f;
        float fC10 = 0.0f;
        int i6 = 0;
        boolean zE = false;
        boolean zE2 = false;
        int iV = 0;
        boolean zE3 = false;
        boolean zE4 = false;
        boolean zE5 = false;
        boolean zE6 = false;
        boolean zE7 = false;
        boolean z3 = true;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            switch (iM) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    strH = aVarA.h(serialDescriptor, 0);
                    i6 |= 1;
                    break;
                case 1:
                    strH2 = aVarA.h(serialDescriptor, 1);
                    i6 |= 2;
                    break;
                case 2:
                    fC = aVarA.C(serialDescriptor, 2);
                    i6 |= 4;
                    break;
                case 3:
                    fC2 = aVarA.C(serialDescriptor, 3);
                    i6 |= 8;
                    break;
                case 4:
                    fC3 = aVarA.C(serialDescriptor, 4);
                    i6 |= 16;
                    break;
                case 5:
                    fC4 = aVarA.C(serialDescriptor, 5);
                    i6 |= 32;
                    break;
                case 6:
                    fC5 = aVarA.C(serialDescriptor, 6);
                    i6 |= 64;
                    break;
                case 7:
                    fC6 = aVarA.C(serialDescriptor, 7);
                    i6 |= 128;
                    break;
                case 8:
                    fC7 = aVarA.C(serialDescriptor, 8);
                    i6 |= 256;
                    break;
                case 9:
                    zE = aVarA.e(serialDescriptor, 9);
                    i6 |= 512;
                    break;
                case 10:
                    strH3 = aVarA.h(serialDescriptor, 10);
                    i6 |= 1024;
                    break;
                case 11:
                    strH4 = aVarA.h(serialDescriptor, 11);
                    i6 |= 2048;
                    break;
                case 12:
                    zE2 = aVarA.e(serialDescriptor, 12);
                    i6 |= 4096;
                    break;
                case 13:
                    iV = aVarA.v(serialDescriptor, 13);
                    i6 |= 8192;
                    break;
                case 14:
                    zE3 = aVarA.e(serialDescriptor, 14);
                    i6 |= 16384;
                    break;
                case 15:
                    fC8 = aVarA.C(serialDescriptor, 15);
                    i5 = 32768;
                    i6 |= i5;
                    break;
                case 16:
                    zE4 = aVarA.e(serialDescriptor, 16);
                    i5 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i6 |= i5;
                    break;
                case 17:
                    list = (List) aVarA.t(serialDescriptor, 17, kSerializerArr[17], list);
                    i5 = 131072;
                    i6 |= i5;
                    break;
                case 18:
                    fC9 = aVarA.C(serialDescriptor, 18);
                    i4 = MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES;
                    i6 |= i4;
                    break;
                case 19:
                    zE5 = aVarA.e(serialDescriptor, 19);
                    i4 = 524288;
                    i6 |= i4;
                    break;
                case 20:
                    zE6 = aVarA.e(serialDescriptor, 20);
                    i4 = ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    i6 |= i4;
                    break;
                case 21:
                    zE7 = aVarA.e(serialDescriptor, 21);
                    i4 = 2097152;
                    i6 |= i4;
                    break;
                case 22:
                    fC10 = aVarA.C(serialDescriptor, 22);
                    i4 = 4194304;
                    i6 |= i4;
                    break;
                default:
                    throw new d(iM);
            }
        }
        aVarA.b(serialDescriptor);
        return new Settings(i6, strH, strH2, fC, fC2, fC3, fC4, fC5, fC6, fC7, zE, strH3, strH4, zE2, iV, zE3, fC8, zE4, list, fC9, zE5, zE6, zE7, fC10, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Settings settings) {
        l.e("encoder", encoder);
        l.e("value", settings);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        Settings.write$Self$app_release(settings, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
