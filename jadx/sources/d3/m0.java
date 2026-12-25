package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f7645a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0588x f7646b = M.a("kotlin.UShort", Z.f7607a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new p064q2.w(decoder.r(f7646b).y());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7646b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.j(f7646b).f(((p064q2.w) obj).f10148d);
    }
}
