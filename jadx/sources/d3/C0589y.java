package d3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0589y implements InterfaceC0587w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KSerializer f7670a;

    public C0589y(KSerializer kSerializer) {
        this.f7670a = kSerializer;
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{this.f7670a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        throw new IllegalStateException("unsupported");
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        throw new IllegalStateException("unsupported");
    }

    @Override // d3.InterfaceC0587w
    public final KSerializer[] typeParametersSerializers() {
        return M.f7582b;
    }
}
