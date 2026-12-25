package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class L implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7580a = p064q2.a.c(p064q2.g.f10125d, new G1.j(4, this));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        c3.a aVarA = decoder.a(descriptor);
        int iM = aVarA.m(getDescriptor());
        if (iM != -1) {
            throw new Z2.c(B.j.g(iM, "Unexpected index "));
        }
        aVarA.b(descriptor);
        return p064q2.y.f10150a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q2.f] */
    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.f7580a.getValue();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        E2.l.e("value", obj);
        encoder.a(getDescriptor()).b(getDescriptor());
    }
}
