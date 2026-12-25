package p079u2;

import D2.e;
import E2.l;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f11428f = new b(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f11429g = new b(2, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11430e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, int i5) {
        super(i4);
        this.f11430e = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        c cVar;
        switch (this.f11430e) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                l.e("acc", str);
                l.e("element", gVar);
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                l.e("acc", iVar);
                l.e("element", gVar2);
                i iVarK = iVar.k(gVar2.getKey());
                j jVar = j.f11434d;
                if (iVarK == jVar) {
                    return gVar2;
                }
                e eVar = e.f11433d;
                f fVar = (f) iVarK.f(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarK);
                } else {
                    i iVarK2 = iVarK.k(eVar);
                    if (iVarK2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarK2));
                }
                return cVar;
        }
    }
}
