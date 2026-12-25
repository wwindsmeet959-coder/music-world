package d3;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public abstract class S extends AbstractC0579n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f7597b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(KSerializer kSerializer) {
        super(kSerializer);
        E2.l.e("primitiveSerializer", kSerializer);
        this.f7597b = new Q(kSerializer.getDescriptor());
    }

    @Override // d3.AbstractC0566a
    public final Object a() {
        return (P) g(j());
    }

    @Override // d3.AbstractC0566a
    public final int b(Object obj) {
        P p4 = (P) obj;
        E2.l.e("<this>", p4);
        return p4.d();
    }

    @Override // d3.AbstractC0566a
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // d3.AbstractC0566a, kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f7597b;
    }

    @Override // d3.AbstractC0566a
    public final Object h(Object obj) {
        P p4 = (P) obj;
        E2.l.e("<this>", p4);
        return p4.a();
    }

    @Override // d3.AbstractC0579n
    public final void i(Object obj, int i4, Object obj2) {
        E2.l.e("<this>", (P) obj);
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(c3.b bVar, Object obj, int i4);

    @Override // d3.AbstractC0579n, kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        Q q4 = this.f7597b;
        c3.b bVarR = ((f3.r) encoder).r(q4);
        k(bVarR, obj, iD);
        bVarR.b(q4);
    }
}
