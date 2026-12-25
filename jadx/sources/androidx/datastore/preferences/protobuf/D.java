package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class D extends E {
    @Override // androidx.datastore.preferences.protobuf.E
    public final void a(long j4, Object obj) {
        ((AbstractC0383b) ((InterfaceC0402v) r0.f6130c.i(j4, obj))).f6054d = false;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void b(long j4, Object obj, Object obj2) {
        q0 q0Var = r0.f6130c;
        InterfaceC0402v interfaceC0402vB = (InterfaceC0402v) q0Var.i(j4, obj);
        InterfaceC0402v interfaceC0402v = (InterfaceC0402v) q0Var.i(j4, obj2);
        int size = interfaceC0402vB.size();
        int size2 = interfaceC0402v.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0383b) interfaceC0402vB).f6054d) {
                interfaceC0402vB = interfaceC0402vB.b(size2 + size);
            }
            interfaceC0402vB.addAll(interfaceC0402v);
        }
        if (size > 0) {
            interfaceC0402v = interfaceC0402vB;
        }
        r0.s(j4, obj, interfaceC0402v);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final List c(long j4, Object obj) {
        InterfaceC0402v interfaceC0402v = (InterfaceC0402v) r0.f6130c.i(j4, obj);
        if (((AbstractC0383b) interfaceC0402v).f6054d) {
            return interfaceC0402v;
        }
        int size = interfaceC0402v.size();
        InterfaceC0402v interfaceC0402vB = interfaceC0402v.b(size == 0 ? 10 : size * 2);
        r0.s(j4, obj, interfaceC0402vB);
        return interfaceC0402vB;
    }
}
