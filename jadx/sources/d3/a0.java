package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f7609a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7610b = new T("kotlin.String", b3.d.f7097r);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return decoder.z();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7610b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        String str = (String) obj;
        E2.l.e("value", str);
        encoder.p(str);
    }
}
