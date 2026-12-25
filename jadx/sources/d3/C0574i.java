package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0574i implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0574i f7632a = new C0574i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7633b = new T("kotlin.Byte", b3.d.f7090k);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Byte.valueOf(decoder.w());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7633b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.g(((Number) obj).byteValue());
    }
}
