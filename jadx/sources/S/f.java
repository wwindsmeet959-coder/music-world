package S;

import A.J;
import J.Y0;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3061b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f3062c;

    public f(i iVar, Object obj) {
        this.f3060a = obj;
        Map map = (Map) iVar.f3072a.get(obj);
        J j4 = new J(8, iVar);
        Y0 y3 = m.f3081a;
        this.f3062c = new l(map, j4);
    }
}
