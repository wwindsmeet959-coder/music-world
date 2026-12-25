package com.ar.music.app.data;

import E2.l;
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
import p3.d;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class ImportedPlaylist$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final ImportedPlaylist$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ImportedPlaylist$$serializer importedPlaylist$$serializer = new ImportedPlaylist$$serializer();
        INSTANCE = importedPlaylist$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.ImportedPlaylist", importedPlaylist$$serializer, 5);
        o4.m("name", false);
        o4.m("description", true);
        o4.m("trackIds", true);
        o4.m("artStyle", true);
        o4.m("createdAt", true);
        descriptor = o4;
    }

    private ImportedPlaylist$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = ImportedPlaylist.$childSerializers;
        a0 a0Var = a0.f7609a;
        return new KSerializer[]{a0Var, d.E(a0Var), d.E(kSerializerArr[2]), d.E(a0Var), H.f7573a};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final ImportedPlaylist deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = ImportedPlaylist.$childSerializers;
        int i4 = 0;
        String strH = null;
        String str = null;
        List list = null;
        String str2 = null;
        long jO = 0;
        boolean z3 = true;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            if (iM == -1) {
                z3 = false;
            } else if (iM == 0) {
                strH = aVarA.h(serialDescriptor, 0);
                i4 |= 1;
            } else if (iM == 1) {
                str = (String) aVarA.q(serialDescriptor, 1, a0.f7609a, str);
                i4 |= 2;
            } else if (iM == 2) {
                list = (List) aVarA.q(serialDescriptor, 2, kSerializerArr[2], list);
                i4 |= 4;
            } else if (iM == 3) {
                str2 = (String) aVarA.q(serialDescriptor, 3, a0.f7609a, str2);
                i4 |= 8;
            } else {
                if (iM != 4) {
                    throw new Z2.d(iM);
                }
                jO = aVarA.o(serialDescriptor, 4);
                i4 |= 16;
            }
        }
        aVarA.b(serialDescriptor);
        return new ImportedPlaylist(i4, strH, str, list, str2, jO, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ImportedPlaylist importedPlaylist) {
        l.e("encoder", encoder);
        l.e("value", importedPlaylist);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        ImportedPlaylist.write$Self$app_release(importedPlaylist, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
