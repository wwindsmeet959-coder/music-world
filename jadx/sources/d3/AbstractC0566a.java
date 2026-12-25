package d3;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: renamed from: d3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0566a implements KSerializer {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // kotlinx.serialization.KSerializer
    public Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    public final Object e(Decoder decoder) {
        Object objA = a();
        int iB = b(objA);
        c3.a aVarA = decoder.a(getDescriptor());
        while (true) {
            int iM = aVarA.m(getDescriptor());
            if (iM == -1) {
                aVarA.b(getDescriptor());
                return h(objA);
            }
            f(aVarA, iM + iB, objA, true);
        }
    }

    public abstract void f(c3.a aVar, int i4, Object obj, boolean z3);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
