package c3;

import I0.E;
import d3.Q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    char B(Q q4, int i4);

    float C(SerialDescriptor serialDescriptor, int i4);

    void b(SerialDescriptor serialDescriptor);

    E c();

    boolean e(SerialDescriptor serialDescriptor, int i4);

    String h(SerialDescriptor serialDescriptor, int i4);

    double j(Q q4, int i4);

    Decoder l(Q q4, int i4);

    int m(SerialDescriptor serialDescriptor);

    long o(SerialDescriptor serialDescriptor, int i4);

    Object q(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj);

    short s(Q q4, int i4);

    Object t(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj);

    int v(SerialDescriptor serialDescriptor, int i4);

    byte x(Q q4, int i4);
}
