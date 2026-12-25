package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class K implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f7578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f7579b;

    public K(KSerializer kSerializer) {
        E2.l.e("serializer", kSerializer);
        this.f7578a = kSerializer;
        this.f7579b = new V(kSerializer.getDescriptor());
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        if (decoder.i()) {
            return decoder.f(this.f7578a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && K.class == obj.getClass() && E2.l.a(this.f7578a, ((K) obj).f7578a);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f7579b;
    }

    public final int hashCode() {
        return this.f7578a.hashCode();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        if (obj != null) {
            encoder.k(this.f7578a, obj);
        } else {
            encoder.d();
        }
    }
}
