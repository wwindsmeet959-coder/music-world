package e3;

import d3.D;
import d3.a0;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class r implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f7765a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f7766b = q.f7762b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        x.e(decoder);
        a0 a0Var = a0.f7609a;
        j jVar = j.f7752a;
        return new kotlinx.serialization.json.c((Map) new D(a0.f7609a, j.f7752a).e(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7766b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.serialization.json.c cVar = (kotlinx.serialization.json.c) obj;
        E2.l.e("value", cVar);
        x.c(encoder);
        a0 a0Var = a0.f7609a;
        j jVar = j.f7752a;
        new D(a0.f7609a, j.f7752a).serialize(encoder, cVar);
    }
}
