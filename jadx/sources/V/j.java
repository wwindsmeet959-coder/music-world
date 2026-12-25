package V;

/* JADX INFO: loaded from: classes.dex */
public final class j extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f3683e = new j(2);

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        o oVar = (o) obj2;
        if (str.length() == 0) {
            return oVar.toString();
        }
        return str + ", " + oVar;
    }
}
