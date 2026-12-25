package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class B implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f7561a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7562b = new T("kotlin.Int", b3.d.f7094o);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Integer.valueOf(decoder.u());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7562b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.i(((Number) obj).intValue());
    }
}
