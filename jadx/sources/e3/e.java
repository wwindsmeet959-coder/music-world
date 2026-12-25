package e3;

import d3.C0567b;
import d3.C0568c;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class e implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f7716a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f7717b = d.f7713b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        x.e(decoder);
        return new kotlinx.serialization.json.a((List) new C0568c(j.f7752a).e(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7717b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        kotlinx.serialization.json.a aVar = (kotlinx.serialization.json.a) obj;
        E2.l.e("value", aVar);
        x.c(encoder);
        j jVar = j.f7752a;
        SerialDescriptor descriptor = jVar.getDescriptor();
        E2.l.e("elementDesc", descriptor);
        C0567b c0567b = new C0567b(descriptor);
        int size = aVar.size();
        c3.b bVarR = ((f3.r) encoder).r(c0567b);
        Iterator<kotlinx.serialization.json.b> it = aVar.iterator();
        for (int i4 = 0; i4 < size; i4++) {
            ((f3.r) bVarR).x(c0567b, i4, jVar, it.next());
        }
        bVarR.b(c0567b);
    }
}
