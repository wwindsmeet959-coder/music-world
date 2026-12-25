package e3;

import G1.C0082c;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class s implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f7767a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b3.f f7768b = p046m0.d.v("kotlinx.serialization.json.JsonPrimitive", b3.d.f7097r, new SerialDescriptor[0], new C0082c(17));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        kotlinx.serialization.json.b bVarC0 = x.e(decoder).C0();
        if (bVarC0 instanceof kotlinx.serialization.json.d) {
            return (kotlinx.serialization.json.d) bVarC0;
        }
        throw f3.l.b("Unexpected JSON element, expected JsonPrimitive, had " + E2.x.a(bVarC0.getClass()), bVarC0.toString(), -1);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7768b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.serialization.json.d dVar = (kotlinx.serialization.json.d) obj;
        E2.l.e("value", dVar);
        x.c(encoder);
        if (dVar instanceof JsonNull) {
            encoder.k(p.f7760a, JsonNull.INSTANCE);
        } else {
            encoder.k(n.f7758a, (m) dVar);
        }
    }
}
