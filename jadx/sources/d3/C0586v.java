package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0586v implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0586v f7667a = new C0586v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7668b = new T("kotlin.Float", b3.d.f7093n);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Float.valueOf(decoder.A());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7668b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.l(((Number) obj).floatValue());
    }
}
