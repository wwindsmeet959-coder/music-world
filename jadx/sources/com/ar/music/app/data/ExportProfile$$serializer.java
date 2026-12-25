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
public /* synthetic */ class ExportProfile$$serializer implements InterfaceC0587w {
    public static final int $stable;
    public static final ExportProfile$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ExportProfile$$serializer exportProfile$$serializer = new ExportProfile$$serializer();
        INSTANCE = exportProfile$$serializer;
        $stable = 8;
        O o4 = new O("com.ar.music.app.data.ExportProfile", exportProfile$$serializer, 2);
        o4.m("name", true);
        o4.m("plan", true);
        descriptor = o4;
    }

    private ExportProfile$$serializer() {
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        a0 a0Var = a0.f7609a;
        return new KSerializer[]{a0Var, a0Var};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object; */
    @Override // kotlinx.serialization.KSerializer
    public final ExportProfile deserialize(Decoder decoder) {
        l.e("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        a aVarA = decoder.a(serialDescriptor);
        boolean z3 = true;
        int i4 = 0;
        String strH = null;
        String strH2 = null;
        while (z3) {
            int iM = aVarA.m(serialDescriptor);
            if (iM == -1) {
                z3 = false;
            } else if (iM == 0) {
                strH = aVarA.h(serialDescriptor, 0);
                i4 |= 1;
            } else {
                if (iM != 1) {
                    throw new d(iM);
                }
                strH2 = aVarA.h(serialDescriptor, 1);
                i4 |= 2;
            }
        }
        aVarA.b(serialDescriptor);
        return new ExportProfile(i4, strH, strH2, (W) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V */
    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, ExportProfile exportProfile) {
        l.e("encoder", encoder);
        l.e("value", exportProfile);
        SerialDescriptor serialDescriptor = descriptor;
        b bVarA = encoder.a(serialDescriptor);
        ExportProfile.write$Self$app_release(exportProfile, bVarA, serialDescriptor);
        bVarA.b(serialDescriptor);
    }

    @Override // d3.InterfaceC0587w
    public KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
