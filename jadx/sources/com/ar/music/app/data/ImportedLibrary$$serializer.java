package com.ar.music.app.data;

import E2.l;
import c3.a;
import c3.b;
import d3.InterfaceC0587w;
import d3.M;
import d3.O;
import d3.W;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p064q2.c;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class ImportedLibrary$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final ImportedLibrary$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ImportedLibrary$$serializer importedLibrary$$serializer = new ImportedLibrary$$serializer();
        INSTANCE = importedLibrary$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.ImportedLibrary", importedLibrary$$serializer, 6);
        o4.m("likedTrackIds", true);
        o4.m("savedAlbumIds", true);
        o4.m("followedArtistIds", true);
        o4.m("recentlyPlayedIds", true);
        o4.m("recentSearches", true);
        o4.m("userPlaylists", true);
        descriptor = o4;
    }

    private ImportedLibrary$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = ImportedLibrary.$childSerializers;
        return new KSerializer[]{d.E(kSerializerArr[0]), d.E(kSerializerArr[1]), d.E(kSerializerArr[2]), d.E(kSerializerArr[3]), d.E(kSerializerArr[4]), d.E(kSerializerArr[5])};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final ImportedLibrary deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = ImportedLibrary.$childSerializers;
        int i4 = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        boolean z3 = true;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            switch (iM) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    list = (List) aVarA.q(serialDescriptor, 0, kSerializerArr[0], list);
                    i4 |= 1;
                    break;
                case 1:
                    list2 = (List) aVarA.q(serialDescriptor, 1, kSerializerArr[1], list2);
                    i4 |= 2;
                    break;
                case 2:
                    list3 = (List) aVarA.q(serialDescriptor, 2, kSerializerArr[2], list3);
                    i4 |= 4;
                    break;
                case 3:
                    list4 = (List) aVarA.q(serialDescriptor, 3, kSerializerArr[3], list4);
                    i4 |= 8;
                    break;
                case 4:
                    list5 = (List) aVarA.q(serialDescriptor, 4, kSerializerArr[4], list5);
                    i4 |= 16;
                    break;
                case 5:
                    list6 = (List) aVarA.q(serialDescriptor, 5, kSerializerArr[5], list6);
                    i4 |= 32;
                    break;
                default:
                    throw new Z2.d(iM);
            }
        }
        aVarA.b(serialDescriptor);
        return new ImportedLibrary(i4, list, list2, list3, list4, list5, list6, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ImportedLibrary importedLibrary) {
        l.e("encoder", encoder);
        l.e("value", importedLibrary);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        ImportedLibrary.write$Self$app_release(importedLibrary, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
