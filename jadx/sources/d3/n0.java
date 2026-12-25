package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements KSerializer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n0 f7648b = new n0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f7649a = new L();

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        this.f7649a.deserialize(decoder);
        return p064q2.y.f10150a;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f7649a.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        p064q2.y yVar = (p064q2.y) obj;
        E2.l.e("value", yVar);
        this.f7649a.serialize(encoder, yVar);
    }
}
