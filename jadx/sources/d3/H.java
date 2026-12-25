package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class H implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f7573a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7574b = new T("kotlin.Long", b3.d.f7095p);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Long.valueOf(decoder.d());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7574b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.m(((Number) obj).longValue());
    }
}
