package e3;

import G1.C0082c;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class p implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f7760a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b3.f f7761b = p046m0.d.v("kotlinx.serialization.json.JsonNull", b3.g.f7110k, new SerialDescriptor[0], new C0082c(17));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        x.e(decoder);
        if (decoder.i()) {
            throw new f3.i("Expected 'null' literal");
        }
        return JsonNull.INSTANCE;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7761b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        E2.l.e("value", (JsonNull) obj);
        x.c(encoder);
        encoder.d();
    }
}
