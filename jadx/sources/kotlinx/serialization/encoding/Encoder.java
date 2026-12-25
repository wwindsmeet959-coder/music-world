package kotlinx.serialization.encoding;

import I0.E;
import c3.b;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public interface Encoder {
    b a(SerialDescriptor serialDescriptor);

    E c();

    void d();

    void e(double d4);

    void f(short s3);

    void g(byte b4);

    void h(boolean z3);

    void i(int i4);

    Encoder j(SerialDescriptor serialDescriptor);

    void k(KSerializer kSerializer, Object obj);

    void l(float f4);

    void m(long j4);

    void n(char c4);

    void p(String str);
}
