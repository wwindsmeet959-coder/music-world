package p028h1;

import D2.e;
import E2.l;
import p018f.b;
import p079u2.g;
import p079u2.h;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f8099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f8100e;

    public e0(e0 e0Var, P p4) {
        l.e("instance", p4);
        this.f8099d = e0Var;
        this.f8100e = p4;
    }

    @Override // p079u2.i
    public final Object A(Object obj, e eVar) {
        return eVar.invoke(obj, this);
    }

    public final void a(P p4) {
        if (this.f8100e == p4) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        e0 e0Var = this.f8099d;
        if (e0Var != null) {
            e0Var.a(p4);
        }
    }

    @Override // p079u2.i
    public final g f(h hVar) {
        return b.i(this, hVar);
    }

    @Override // p079u2.g
    public final h getKey() {
        return d0.f8094d;
    }

    @Override // p079u2.i
    public final i k(h hVar) {
        return b.k(this, hVar);
    }

    @Override // p079u2.i
    public final i z(i iVar) {
        return b.n(this, iVar);
    }
}
