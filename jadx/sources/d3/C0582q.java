package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0582q implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0582q f7655a = new C0582q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7656b = new T("kotlin.Double", b3.d.f7092m);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Double.valueOf(decoder.E());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7656b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.e(((Number) obj).doubleValue());
    }
}
