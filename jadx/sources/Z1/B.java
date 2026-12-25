package Z1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class B extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D f5376f;

    public B(D d4, int i4) {
        this.f5376f = d4;
        Object obj = D.f5385m;
        this.f5374d = d4.i()[i4];
        this.f5375e = i4;
    }

    public final void a() {
        int i4 = this.f5375e;
        Object obj = this.f5374d;
        D d4 = this.f5376f;
        if (i4 != -1 && i4 < d4.size()) {
            if (p000a.a.f0(obj, d4.i()[this.f5375e])) {
                return;
            }
        }
        Object obj2 = D.f5385m;
        this.f5375e = d4.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f5374d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        D d4 = this.f5376f;
        Map mapB = d4.b();
        if (mapB != null) {
            return mapB.get(this.f5374d);
        }
        a();
        int i4 = this.f5375e;
        if (i4 == -1) {
            return null;
        }
        return d4.j()[i4];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        D d4 = this.f5376f;
        Map mapB = d4.b();
        Object obj2 = this.f5374d;
        if (mapB != null) {
            return mapB.put(obj2, obj);
        }
        a();
        int i4 = this.f5375e;
        if (i4 == -1) {
            d4.put(obj2, obj);
            return null;
        }
        Object obj3 = d4.j()[i4];
        d4.j()[this.f5375e] = obj;
        return obj3;
    }
}
