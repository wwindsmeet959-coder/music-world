package p071s2;

import E2.l;
import F2.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p051n1.c implements Iterator, a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10712h;

    public c(e eVar, int i4) {
        this.f10712h = i4;
        l.e("map", eVar);
        this.f9136g = eVar;
        this.f9134e = -1;
        this.f9135f = eVar.f10723k;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f10712h) {
            case 0:
                b();
                int i4 = this.f9133d;
                e eVar = (e) this.f9136g;
                if (i4 >= eVar.f10721i) {
                    throw new NoSuchElementException();
                }
                this.f9133d = i4 + 1;
                this.f9134e = i4;
                d dVar = new d(eVar, i4);
                c();
                return dVar;
            case 1:
                b();
                int i5 = this.f9133d;
                e eVar2 = (e) this.f9136g;
                if (i5 >= eVar2.f10721i) {
                    throw new NoSuchElementException();
                }
                this.f9133d = i5 + 1;
                this.f9134e = i5;
                Object obj = eVar2.f10716d[i5];
                c();
                return obj;
            default:
                b();
                int i6 = this.f9133d;
                e eVar3 = (e) this.f9136g;
                if (i6 >= eVar3.f10721i) {
                    throw new NoSuchElementException();
                }
                this.f9133d = i6 + 1;
                this.f9134e = i6;
                Object[] objArr = eVar3.f10717e;
                l.b(objArr);
                Object obj2 = objArr[this.f9134e];
                c();
                return obj2;
        }
    }
}
