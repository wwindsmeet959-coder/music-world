package p076u;

import B.j;
import C.C0028l;
import D2.c;
import I0.C0091h;
import L.d;
import R.a;
import p080v.C0847h;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0028l f10978a = new C0028l();

    public g(c cVar) {
        cVar.invoke(this);
    }

    public final void a(int i4, c cVar, c cVar2, a aVar) {
        C0091h c0091h = new C0091h(cVar, cVar2, aVar, 16);
        C0028l c0028l = this.f10978a;
        c0028l.getClass();
        if (i4 < 0) {
            throw new IllegalArgumentException(j.g(i4, "size should be >=0, but was ").toString());
        }
        if (i4 == 0) {
            return;
        }
        C0847h c0847h = new C0847h(c0028l.f507e, i4, c0091h);
        c0028l.f507e += i4;
        ((d) c0028l.f508f).c(c0847h);
    }
}
