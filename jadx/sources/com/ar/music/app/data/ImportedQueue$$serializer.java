package com.ar.music.app.data;

import E2.l;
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
public /* synthetic */ class ImportedQueue$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final ImportedQueue$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ImportedQueue$$serializer importedQueue$$serializer = new ImportedQueue$$serializer();
        INSTANCE = importedQueue$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.ImportedQueue", importedQueue$$serializer, 4);
        o4.m("trackIds", true);
        o4.m("index", true);
        o4.m("shuffle", true);
        o4.m("repeat", true);
        descriptor = o4;
    }

    private ImportedQueue$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{d.E(ImportedQueue.$childSerializers[0]), B.f7561a, C0571f.f7622a, a0.f7609a};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final ImportedQueue deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = ImportedQueue.$childSerializers;
        int i4 = 0;
        int iV = 0;
        boolean zE = false;
        List list = null;
        String strH = null;
        boolean z3 = true;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            if (iM == -1) {
                z3 = false;
            } else if (iM == 0) {
                list = (List) aVarA.q(serialDescriptor, 0, kSerializerArr[0], list);
                i4 |= 1;
            } else if (iM == 1) {
                iV = aVarA.v(serialDescriptor, 1);
                i4 |= 2;
            } else if (iM == 2) {
                zE = aVarA.e(serialDescriptor, 2);
                i4 |= 4;
            } else {
                if (iM != 3) {
                    throw new Z2.d(iM);
                }
                strH = aVarA.h(serialDescriptor, 3);
                i4 |= 8;
            }
        }
        aVarA.b(serialDescriptor);
        return new ImportedQueue(i4, list, iV, zE, strH, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ImportedQueue importedQueue) {
        l.e("encoder", encoder);
        l.e("value", importedQueue);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        ImportedQueue.write$Self$app_release(importedQueue, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
