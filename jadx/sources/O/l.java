package O;

import java.util.Iterator;
import p067r2.AbstractC0750a;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC0750a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2671d;

    public l(c cVar) {
        this.f2671d = cVar;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        c cVar = this.f2671d;
        cVar.getClass();
        return cVar.f2655e;
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2671d.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c cVar = this.f2671d;
        n[] nVarArr = new n[8];
        for (int i4 = 0; i4 < 8; i4++) {
            nVarArr[i4] = new o(2);
        }
        return new k(cVar.f2654d, nVarArr);
    }
}
