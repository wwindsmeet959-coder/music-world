package com.ar.music.app.data;

import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import c3.a;
import c3.b;
import d3.B;
import d3.C0571f;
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
import p3.d;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class Track$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final Track$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        Track$$serializer track$$serializer = new Track$$serializer();
        INSTANCE = track$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.Track", track$$serializer, 15);
        o4.m(TtmlNode.ATTR_ID, false);
        o4.m("videoId", true);
        o4.m("title", false);
        o4.m("artists", true);
        o4.m("artistLine", true);
        o4.m("albumTitle", true);
        o4.m("durationSec", true);
        o4.m("artworkUrl", true);
        o4.m("plays", true);
        o4.m("explicit", true);
        o4.m("mood", true);
        o4.m("providerId", true);
        o4.m("paletteKey", true);
        o4.m("artStyle", true);
        o4.m("isDemo", true);
        descriptor = o4;
    }

    private Track$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = Track.$childSerializers;
        a0 a0Var = a0.f7609a;
        KSerializer kSerializerE = d.E(a0Var);
        KSerializer kSerializer = kSerializerArr[3];
        KSerializer kSerializerE2 = d.E(a0Var);
        KSerializer kSerializerE3 = d.E(a0Var);
        C0571f c0571f = C0571f.f7622a;
        return new KSerializer[]{a0Var, kSerializerE, a0Var, kSerializer, a0Var, a0Var, B.f7561a, kSerializerE2, kSerializerE3, c0571f, a0Var, a0Var, a0Var, a0Var, c0571f};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final Track deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = Track.$childSerializers;
        String str = null;
        String strH = null;
        String str2 = null;
        String strH2 = null;
        List list = null;
        String strH3 = null;
        String strH4 = null;
        String str3 = null;
        String strH5 = null;
        String strH6 = null;
        String strH7 = null;
        String strH8 = null;
        boolean z3 = true;
        int i4 = 0;
        int iV = 0;
        boolean zE = false;
        boolean zE2 = false;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            switch (iM) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    strH = aVarA.h(serialDescriptor, 0);
                    i4 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarA.q(serialDescriptor, 1, a0.f7609a, str2);
                    i4 |= 2;
                    break;
                case 2:
                    strH2 = aVarA.h(serialDescriptor, 2);
                    i4 |= 4;
                    break;
                case 3:
                    list = (List) aVarA.t(serialDescriptor, 3, kSerializerArr[3], list);
                    i4 |= 8;
                    break;
                case 4:
                    strH3 = aVarA.h(serialDescriptor, 4);
                    i4 |= 16;
                    break;
                case 5:
                    strH4 = aVarA.h(serialDescriptor, 5);
                    i4 |= 32;
                    break;
                case 6:
                    iV = aVarA.v(serialDescriptor, 6);
                    i4 |= 64;
                    break;
                case 7:
                    str3 = (String) aVarA.q(serialDescriptor, 7, a0.f7609a, str3);
                    i4 |= 128;
                    break;
                case 8:
                    str = (String) aVarA.q(serialDescriptor, 8, a0.f7609a, str);
                    i4 |= 256;
                    break;
                case 9:
                    zE = aVarA.e(serialDescriptor, 9);
                    i4 |= 512;
                    break;
                case 10:
                    strH5 = aVarA.h(serialDescriptor, 10);
                    i4 |= 1024;
                    break;
                case 11:
                    strH6 = aVarA.h(serialDescriptor, 11);
                    i4 |= 2048;
                    break;
                case 12:
                    strH7 = aVarA.h(serialDescriptor, 12);
                    i4 |= 4096;
                    break;
                case 13:
                    strH8 = aVarA.h(serialDescriptor, 13);
                    i4 |= 8192;
                    break;
                case 14:
                    zE2 = aVarA.e(serialDescriptor, 14);
                    i4 |= 16384;
                    break;
                default:
                    throw new Z2.d(iM);
            }
        }
        aVarA.b(serialDescriptor);
        return new Track(i4, strH, str2, strH2, list, strH3, strH4, iV, str3, str, zE, strH5, strH6, strH7, strH8, zE2, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Track track) {
        l.e("encoder", encoder);
        l.e("value", track);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        Track.write$Self$app_release(track, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
