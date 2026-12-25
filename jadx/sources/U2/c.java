package U2;

import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p079u2.d[] f3606a = new p079u2.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2.u f3607b = new V2.u("NULL", 0);

    public static final Object a(p079u2.i iVar, Object obj, Object obj2, D2.e eVar, p079u2.d dVar) {
        Object objInvoke;
        Object objN = V2.a.n(iVar, obj2);
        try {
            y yVar = new y(dVar, iVar);
            if (eVar instanceof w2.a) {
                E2.A.d(2, eVar);
                objInvoke = eVar.invoke(obj, yVar);
            } else {
                objInvoke = S.t(eVar, obj, yVar);
            }
            V2.a.i(iVar, objN);
            if (objInvoke == p083v2.a.f12117d) {
                E2.l.e("frame", dVar);
            }
            return objInvoke;
        } catch (Throwable th) {
            V2.a.i(iVar, objN);
            throw th;
        }
    }
}
