package J;

import p065r.C0708e;

/* JADX INFO: loaded from: classes.dex */
public final class A implements a1 {
    @Override // J.a1
    public final Object a(InterfaceC0124n0 interfaceC0124n0) {
        return C0708e.f10378f.invoke(interfaceC0124n0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        Object obj2 = C0708e.f10378f;
        ((A) obj).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C0708e.f10378f.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + C0708e.f10378f + ')';
    }
}
