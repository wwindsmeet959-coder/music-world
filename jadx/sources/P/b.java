package P;

import O.c;
import java.util.Iterator;
import p067r2.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h implements M.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f2751g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f2754f;

    static {
        Q.b bVar = Q.b.f2890a;
        f2751g = new b(bVar, bVar, c.f2653f);
    }

    public b(Object obj, Object obj2, c cVar) {
        this.f2752d = obj;
        this.f2753e = obj2;
        this.f2754f = cVar;
    }

    @Override // p067r2.AbstractC0750a
    public final int a() {
        c cVar = this.f2754f;
        cVar.getClass();
        return cVar.f2655e;
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2754f.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new M2.h(this.f2752d, this.f2754f);
    }
}
