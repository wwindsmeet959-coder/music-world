package d3;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7596b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(SerialDescriptor serialDescriptor) {
        super(serialDescriptor);
        E2.l.e("primitive", serialDescriptor);
        this.f7596b = serialDescriptor.b() + "Array";
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.f7596b;
    }
}
