package kotlinx.serialization.encoding;

import c3.a;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface Decoder {
    float A();

    double E();

    a a(SerialDescriptor serialDescriptor);

    long d();

    Object f(KSerializer kSerializer);

    boolean g();

    boolean i();

    char k();

    Decoder r(SerialDescriptor serialDescriptor);

    int u();

    byte w();

    short y();

    String z();
}
