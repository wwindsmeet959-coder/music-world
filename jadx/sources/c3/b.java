package c3;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void b(SerialDescriptor serialDescriptor);

    boolean o(SerialDescriptor serialDescriptor);

    void q(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj);
}
