package e3;

import G1.C0082c;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class j implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f7752a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b3.f f7753b = p046m0.d.v("kotlinx.serialization.json.JsonElement", b3.c.f7088j, new SerialDescriptor[0], new C0082c(18));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return x.e(decoder).C0();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7753b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) obj;
        E2.l.e("value", bVar);
        x.c(encoder);
        if (bVar instanceof kotlinx.serialization.json.d) {
            encoder.k(s.f7767a, bVar);
        } else if (bVar instanceof kotlinx.serialization.json.c) {
            encoder.k(r.f7765a, bVar);
        } else {
            if (!(bVar instanceof kotlinx.serialization.json.a)) {
                throw new B1.c();
            }
            encoder.k(e.f7716a, bVar);
        }
    }
}
