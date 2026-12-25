package d3;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: renamed from: d3.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0579n extends AbstractC0566a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f7647a;

    public AbstractC0579n(KSerializer kSerializer) {
        this.f7647a = kSerializer;
    }

    @Override // d3.AbstractC0566a
    public void f(c3.a aVar, int i4, Object obj, boolean z3) {
        i(obj, i4, aVar.t(getDescriptor(), i4, this.f7647a, null));
    }

    public abstract void i(Object obj, int i4, Object obj2);

    @Override // kotlinx.serialization.KSerializer
    public void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        c3.b bVarR = ((f3.r) encoder).r(descriptor);
        Iterator itC = c(obj);
        for (int i4 = 0; i4 < iD; i4++) {
            ((f3.r) bVarR).x(getDescriptor(), i4, this.f7647a, itC.next());
        }
        bVarR.b(descriptor);
    }
}
