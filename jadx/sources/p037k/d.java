package p037k;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f8645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8646e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f8647f;

    public d(f fVar) {
        this.f8647f = fVar;
    }

    @Override // p037k.e
    public final void a(c cVar) {
        c cVar2 = this.f8645d;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f8644g;
            this.f8645d = cVar3;
            this.f8646e = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f8646e) {
            return this.f8647f.f8648d != null;
        }
        c cVar = this.f8645d;
        return (cVar == null || cVar.f8643f == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f8646e) {
            this.f8646e = false;
            this.f8645d = this.f8647f.f8648d;
        } else {
            c cVar = this.f8645d;
            this.f8645d = cVar != null ? cVar.f8643f : null;
        }
        return this.f8645d;
    }
}
