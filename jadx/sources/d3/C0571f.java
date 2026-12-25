package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0571f implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0571f f7622a = new C0571f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7623b = new T("kotlin.Boolean", b3.d.f7089j);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Boolean.valueOf(decoder.g());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7623b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.h(((Boolean) obj).booleanValue());
    }
}
