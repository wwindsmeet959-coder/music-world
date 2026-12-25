package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f7627a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0588x f7628b = M.a("kotlin.UInt", B.f7561a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new p064q2.r(decoder.r(f7628b).u());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7628b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.j(f7628b).i(((p064q2.r) obj).f10143d);
    }
}
