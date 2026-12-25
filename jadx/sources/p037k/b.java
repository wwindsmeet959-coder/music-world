package p037k;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f8638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f8639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8640f;

    public b(c cVar, c cVar2, int i4) {
        this.f8640f = i4;
        this.f8638d = cVar2;
        this.f8639e = cVar;
    }

    @Override // p037k.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f8638d == cVar && cVar == this.f8639e) {
            this.f8639e = null;
            this.f8638d = null;
        }
        c cVar3 = this.f8638d;
        if (cVar3 == cVar) {
            switch (this.f8640f) {
                case 0:
                    cVar2 = cVar3.f8644g;
                    break;
                default:
                    cVar2 = cVar3.f8643f;
                    break;
            }
            this.f8638d = cVar2;
        }
        c cVar4 = this.f8639e;
        if (cVar4 == cVar) {
            c cVar5 = this.f8638d;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f8639e = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f8640f) {
            case 0:
                return cVar.f8643f;
            default:
                return cVar.f8644g;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8639e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f8639e;
        c cVar2 = this.f8638d;
        this.f8639e = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
