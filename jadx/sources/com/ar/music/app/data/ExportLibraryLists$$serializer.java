package com.ar.music.app.data;

import E2.l;
import Z2.d;
import c3.a;
import c3.b;
import d3.InterfaceC0587w;
import d3.M;
import d3.O;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p064q2.c;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class ExportLibraryLists$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final ExportLibraryLists$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ExportLibraryLists$$serializer exportLibraryLists$$serializer = new ExportLibraryLists$$serializer();
        INSTANCE = exportLibraryLists$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.ExportLibraryLists", exportLibraryLists$$serializer, 7);
        o4.m("likedTrackIds", false);
        o4.m("savedAlbumIds", false);
        o4.m("followedArtistIds", false);
        o4.m("downloadedTrackIds", false);
        o4.m("userPlaylists", false);
        o4.m("recentlyPlayedIds", false);
        o4.m("recentSearches", false);
        descriptor = o4;
    }

    private ExportLibraryLists$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = ExportLibraryLists.$childSerializers;
        return new KSerializer[]{kSerializerArr[0], kSerializerArr[1], kSerializerArr[2], kSerializerArr[3], kSerializerArr[4], kSerializerArr[5], kSerializerArr[6]};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final ExportLibraryLists deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = ExportLibraryLists.$childSerializers;
        int i4 = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        boolean z3 = true;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            switch (iM) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    list = (List) aVarA.t(serialDescriptor, 0, kSerializerArr[0], list);
                    i4 |= 1;
                    break;
                case 1:
                    list2 = (List) aVarA.t(serialDescriptor, 1, kSerializerArr[1], list2);
                    i4 |= 2;
                    break;
                case 2:
                    list3 = (List) aVarA.t(serialDescriptor, 2, kSerializerArr[2], list3);
                    i4 |= 4;
                    break;
                case 3:
                    list4 = (List) aVarA.t(serialDescriptor, 3, kSerializerArr[3], list4);
                    i4 |= 8;
                    break;
                case 4:
                    list5 = (List) aVarA.t(serialDescriptor, 4, kSerializerArr[4], list5);
                    i4 |= 16;
                    break;
                case 5:
                    list6 = (List) aVarA.t(serialDescriptor, 5, kSerializerArr[5], list6);
                    i4 |= 32;
                    break;
                case 6:
                    list7 = (List) aVarA.t(serialDescriptor, 6, kSerializerArr[6], list7);
                    i4 |= 64;
                    break;
                default:
                    throw new d(iM);
            }
        }
        aVarA.b(serialDescriptor);
        return new ExportLibraryLists(i4, list, list2, list3, list4, list5, list6, list7, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ExportLibraryLists exportLibraryLists) {
        l.e("encoder", encoder);
        l.e("value", exportLibraryLists);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        ExportLibraryLists.write$Self$app_release(exportLibraryLists, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
