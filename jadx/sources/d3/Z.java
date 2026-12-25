package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z f7607a = new Z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7608b = new T("kotlin.Short", b3.d.f7096q);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Short.valueOf(decoder.y());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7608b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.f(((Number) obj).shortValue());
    }
}
