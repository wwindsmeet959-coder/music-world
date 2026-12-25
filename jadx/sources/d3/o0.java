package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f7652a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7653b = new T("kotlin.uuid.Uuid", b3.d.f7097r);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        String strZ = decoder.z();
        E2.l.e("uuidString", strZ);
        if (strZ.length() != 36) {
            throw new IllegalArgumentException("Expected a 36-char string in the standard uuid format.");
        }
        long jB = N2.d.b(0, 8, strZ);
        G2.a.g(8, strZ);
        long jB2 = N2.d.b(9, 13, strZ);
        G2.a.g(13, strZ);
        long jB3 = N2.d.b(14, 18, strZ);
        G2.a.g(18, strZ);
        long jB4 = N2.d.b(19, 23, strZ);
        G2.a.g(23, strZ);
        long j4 = (jB << 32) | (jB2 << 16) | jB3;
        long jB5 = N2.d.b(24, 36, strZ) | (jB4 << 48);
        return (j4 == 0 && jB5 == 0) ? P2.a.f2886f : new P2.a(j4, jB5);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7653b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        P2.a aVar = (P2.a) obj;
        E2.l.e("value", aVar);
        encoder.p(aVar.toString());
    }
}
