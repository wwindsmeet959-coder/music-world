package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f7635a = new j0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0588x f7636b = M.a("kotlin.ULong", H.f7573a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new p064q2.t(decoder.r(f7636b).d());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7636b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.j(f7636b).m(((p064q2.t) obj).f10145d);
    }
}
