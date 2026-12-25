package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0578m implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0578m f7643a = new C0578m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f7644b = new T("kotlin.Char", b3.d.f7091l);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Character.valueOf(decoder.k());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f7644b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.n(((Character) obj).charValue());
    }
}
