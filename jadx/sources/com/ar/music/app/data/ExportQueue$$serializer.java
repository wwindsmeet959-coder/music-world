package com.ar.music.app.data;

import E2.l;
import Z2.d;
import c3.a;
import c3.b;
import d3.B;
import d3.C0571f;
import d3.InterfaceC0587w;
import d3.M;
import d3.O;
import d3.a0;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p064q2.c;

/* JADX INFO: loaded from: classes.dex */
@c
public /* synthetic */ class ExportQueue$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final ExportQueue$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ExportQueue$$serializer exportQueue$$serializer = new ExportQueue$$serializer();
        INSTANCE = exportQueue$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.ExportQueue", exportQueue$$serializer, 4);
        o4.m("trackIds", false);
        o4.m("index", false);
        o4.m("shuffle", false);
        o4.m("repeat", false);
        descriptor = o4;
    }

    private ExportQueue$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{ExportQueue.$childSerializers[0], B.f7561a, C0571f.f7622a, a0.f7609a};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final ExportQueue deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = ExportQueue.$childSerializers;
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
                list = (List) aVarA.t(serialDescriptor, 0, kSerializerArr[0], list);
                i4 |= 1;
            } else if (iM == 1) {
                iV = aVarA.v(serialDescriptor, 1);
                i4 |= 2;
            } else if (iM == 2) {
                zE = aVarA.e(serialDescriptor, 2);
                i4 |= 4;
            } else {
                if (iM != 3) {
                    throw new d(iM);
                }
                strH = aVarA.h(serialDescriptor, 3);
                i4 |= 8;
            }
        }
        aVarA.b(serialDescriptor);
        return new ExportQueue(i4, list, iV, zE, strH, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ExportQueue exportQueue) {
        l.e("encoder", encoder);
        l.e("value", exportQueue);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        ExportQueue.write$Self$app_release(exportQueue, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
