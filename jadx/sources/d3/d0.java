package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f7617a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0588x f7618b = M.a("kotlin.UByte", C0574i.f7632a);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new p064q2.p(decoder.r(f7618b).w());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7618b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.j(f7618b).g(((p064q2.p) obj).f10141d);
    }
}
