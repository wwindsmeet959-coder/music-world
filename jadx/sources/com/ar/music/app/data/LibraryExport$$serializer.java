package com.ar.music.app.data;

import E2.l;
import Z2.d;
import c3.a;
import c3.b;
import d3.InterfaceC0587w;
import d3.M;
import d3.O;
import d3.W;
import d3.a0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p064q2.c;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class LibraryExport$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final LibraryExport$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        LibraryExport$$serializer libraryExport$$serializer = new LibraryExport$$serializer();
        INSTANCE = libraryExport$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.LibraryExport", libraryExport$$serializer, 6);
        o4.m("exportedAt", false);
        o4.m("app", true);
        o4.m("profile", true);
        o4.m("settings", false);
        o4.m("library", false);
        o4.m("queue", false);
        descriptor = o4;
    }

    private LibraryExport$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        a0 a0Var = a0.f7609a;
        return new KSerializer[]{a0Var, a0Var, ExportProfile$$serializer.INSTANCE, Settings$$serializer.INSTANCE, ExportLibraryLists$$serializer.INSTANCE, ExportQueue$$serializer.INSTANCE};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final LibraryExport deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        int i4 = 0;
        String strH = null;
        String strH2 = null;
        ExportProfile exportProfile = null;
        Settings settings = null;
        ExportLibraryLists exportLibraryLists = null;
        ExportQueue exportQueue = null;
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
                    exportProfile = (ExportProfile) aVarA.t(serialDescriptor, 2, ExportProfile$$serializer.INSTANCE, exportProfile);
                    i4 |= 4;
                    break;
                case 3:
                    settings = (Settings) aVarA.t(serialDescriptor, 3, Settings$$serializer.INSTANCE, settings);
                    i4 |= 8;
                    break;
                case 4:
                    exportLibraryLists = (ExportLibraryLists) aVarA.t(serialDescriptor, 4, ExportLibraryLists$$serializer.INSTANCE, exportLibraryLists);
                    i4 |= 16;
                    break;
                case 5:
                    exportQueue = (ExportQueue) aVarA.t(serialDescriptor, 5, ExportQueue$$serializer.INSTANCE, exportQueue);
                    i4 |= 32;
                    break;
                default:
                    throw new d(iM);
            }
        }
        aVarA.b(serialDescriptor);
        return new LibraryExport(i4, strH, strH2, exportProfile, settings, exportLibraryLists, exportQueue, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, LibraryExport libraryExport) {
        l.e("encoder", encoder);
        l.e("value", libraryExport);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        LibraryExport.write$Self$app_release(libraryExport, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
