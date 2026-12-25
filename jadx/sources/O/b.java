package O;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2652g;

    public b(g gVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f2651f = gVar;
        this.f2652g = obj2;
    }

    @Override // O.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f2652g;
    }

    @Override // O.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f2652g;
        this.f2652g = obj;
        e eVar = (e) this.f2651f.f2666e;
        R.c cVar = eVar.f2659g;
        Object obj3 = this.f2649d;
        if (cVar.containsKey(obj3)) {
            boolean z3 = eVar.f2658f;
            if (!z3) {
                cVar.put(obj3, obj);
            } else {
                if (!z3) {
                    throw new NoSuchElementException();
                }
                n nVar = eVar.f2656d[eVar.f2657e];
                Object obj4 = nVar.f2677d[nVar.f2679f];
                cVar.put(obj3, obj);
                eVar.c(obj4 != null ? obj4.hashCode() : 0, cVar.f3020e, obj4, 0);
            }
            eVar.f2662j = cVar.f3022g;
        }
        return obj2;
    }
}
