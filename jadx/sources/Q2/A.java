package Q2;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f2910a;

    static {
        String property;
        R2.d dVar;
        int i4 = V2.v.f5135a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            X2.e eVar = F.f2914a;
            R2.d dVar2 = V2.n.f5124a;
            R2.d dVar3 = dVar2.f3039i;
            dVar = !(dVar2 instanceof C) ? RunnableC0181z.f3011m : dVar2;
        } else {
            dVar = RunnableC0181z.f3011m;
        }
        f2910a = dVar;
    }
}
