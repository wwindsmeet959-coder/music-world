package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V f6033c = new V();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f6035b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f6034a = new G();

    public final Y a(Class cls) {
        Y yZ;
        P p4;
        Class cls2;
        AbstractC0403w.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.f6035b;
        Y y3 = (Y) concurrentHashMap.get(cls);
        if (y3 != null) {
            return y3;
        }
        G g4 = this.f6034a;
        g4.getClass();
        Class cls3 = Z.f6043a;
        if (!AbstractC0401u.class.isAssignableFrom(cls) && (cls2 = Z.f6043a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        X xA = ((F) g4.f6002a).a(cls);
        if ((xA.f6042d & 2) == 2) {
            boolean zIsAssignableFrom = AbstractC0401u.class.isAssignableFrom(cls);
            AbstractC0401u abstractC0401u = xA.f6039a;
            if (zIsAssignableFrom) {
                p4 = new P(Z.f6046d, AbstractC0396o.f6114a, abstractC0401u);
            } else {
                j0 j0Var = Z.f6044b;
                C0395n c0395n = AbstractC0396o.f6115b;
                if (c0395n == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                p4 = new P(j0Var, c0395n, abstractC0401u);
            }
            yZ = p4;
        } else if (AbstractC0401u.class.isAssignableFrom(cls)) {
            yZ = xA.d() == 1 ? O.z(xA, S.f6032b, E.f5999b, Z.f6046d, AbstractC0396o.f6114a, L.f6010b) : O.z(xA, S.f6032b, E.f5999b, Z.f6046d, null, L.f6010b);
        } else if (xA.d() == 1) {
            Q q4 = S.f6031a;
            C c4 = E.f5998a;
            j0 j0Var2 = Z.f6044b;
            C0395n c0395n2 = AbstractC0396o.f6115b;
            if (c0395n2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            yZ = O.z(xA, q4, c4, j0Var2, c0395n2, L.f6009a);
        } else {
            yZ = O.z(xA, S.f6031a, E.f5998a, Z.f6045c, null, L.f6009a);
        }
        Y y4 = (Y) concurrentHashMap.putIfAbsent(cls, yZ);
        return y4 != null ? y4 : yZ;
    }
}
