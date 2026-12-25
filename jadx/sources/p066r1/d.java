package p066r1;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    public d(c cVar) {
        l.e("initialExtras", cVar);
        this.f10550a.putAll(cVar.f10550a);
    }

    @Override // p066r1.c
    public final Object a(b bVar) {
        l.e("key", bVar);
        return this.f10550a.get(bVar);
    }
}
