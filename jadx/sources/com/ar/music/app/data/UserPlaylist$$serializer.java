package com.ar.music.app.data;

import E2.l;
import Z2.d;
import androidx.media3.extractor.text.ttml.TtmlNode;
import c3.a;
import c3.b;
import d3.H;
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
public /* synthetic */ class UserPlaylist$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final UserPlaylist$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        UserPlaylist$$serializer userPlaylist$$serializer = new UserPlaylist$$serializer();
        INSTANCE = userPlaylist$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.UserPlaylist", userPlaylist$$serializer, 7);
        o4.m(TtmlNode.ATTR_ID, false);
        o4.m("name", false);
        o4.m("description", true);
        o4.m("trackIds", true);
        o4.m("paletteKey", true);
        o4.m("artStyle", true);
        o4.m("createdAt", true);
        descriptor = o4;
    }

    private UserPlaylist$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = UserPlaylist.$childSerializers[3];
        a0 a0Var = a0.f7609a;
        return new KSerializer[]{a0Var, a0Var, a0Var, kSerializer, a0Var, a0Var, H.f7573a};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final UserPlaylist deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = UserPlaylist.$childSerializers;
        int i4 = 0;
        String strH = null;
        String strH2 = null;
        String strH3 = null;
        List list = null;
        String strH4 = null;
        String strH5 = null;
        long jO = 0;
        boolean z3 = true;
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
                    strH2 = aVarA.h(serialDescriptor, 1);
                    i4 |= 2;
                    break;
                case 2:
                    strH3 = aVarA.h(serialDescriptor, 2);
                    i4 |= 4;
                    break;
                case 3:
                    list = (List) aVarA.t(serialDescriptor, 3, kSerializerArr[3], list);
                    i4 |= 8;
                    break;
                case 4:
                    strH4 = aVarA.h(serialDescriptor, 4);
                    i4 |= 16;
                    break;
                case 5:
                    strH5 = aVarA.h(serialDescriptor, 5);
                    i4 |= 32;
                    break;
                case 6:
                    jO = aVarA.o(serialDescriptor, 6);
                    i4 |= 64;
                    break;
                default:
                    throw new d(iM);
            }
        }
        aVarA.b(serialDescriptor);
        return new UserPlaylist(i4, strH, strH2, strH3, list, strH4, strH5, jO, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, UserPlaylist userPlaylist) {
        l.e("encoder", encoder);
        l.e("value", userPlaylist);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        UserPlaylist.write$Self$app_release(userPlaylist, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
