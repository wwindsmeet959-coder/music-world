package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class J implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f7576a = new J();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f7577b = I.f7575a;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        throw new Z2.c("'kotlin.Nothing' does not have instances");
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7577b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        E2.l.e("value", (Void) obj);
        throw new Z2.c("'kotlin.Nothing' cannot be serialized");
    }
}
