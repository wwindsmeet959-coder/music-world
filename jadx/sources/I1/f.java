package I1;

import E2.l;
import E2.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p067r2.q;
import u3.H;
import u3.J;
import u3.n;
import u3.o;
import u3.u;
import u3.v;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class f extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f1803b;

    public f(v vVar) {
        l.e("delegate", vVar);
        this.f1803b = vVar;
    }

    @Override // u3.o
    public final void b(z zVar) throws IOException {
        this.f1803b.b(zVar);
    }

    @Override // u3.o
    public final void c(z zVar) throws IOException {
        l.e("path", zVar);
        this.f1803b.c(zVar);
    }

    @Override // u3.o
    public final List f(z zVar) throws IOException {
        l.e("dir", zVar);
        List listF = this.f1803b.f(zVar);
        ArrayList arrayList = new ArrayList();
        for (z zVar2 : (ArrayList) listF) {
            l.e("path", zVar2);
            arrayList.add(zVar2);
        }
        q.z(arrayList);
        return arrayList;
    }

    @Override // u3.o
    public final n h(z zVar) {
        l.e("path", zVar);
        n nVarH = this.f1803b.h(zVar);
        if (nVarH == null) {
            return null;
        }
        z zVar2 = nVarH.f11502c;
        if (zVar2 == null) {
            return nVarH;
        }
        Map map = nVarH.f11507h;
        l.e("extras", map);
        return new n(nVarH.f11500a, nVarH.f11501b, zVar2, nVarH.f11503d, nVarH.f11504e, nVarH.f11505f, nVarH.f11506g, map);
    }

    @Override // u3.o
    public final u i(z zVar) {
        return this.f1803b.i(zVar);
    }

    @Override // u3.o
    public final H j(z zVar) {
        z zVarC = zVar.c();
        if (zVarC != null) {
            a(zVarC);
        }
        return this.f1803b.j(zVar);
    }

    @Override // u3.o
    public final J k(z zVar) {
        l.e("file", zVar);
        return this.f1803b.k(zVar);
    }

    public final void l(z zVar, z zVar2) throws IOException {
        l.e("source", zVar);
        l.e("target", zVar2);
        this.f1803b.l(zVar, zVar2);
    }

    public final String toString() {
        return x.a(f.class).b() + '(' + this.f1803b + ')';
    }
}
