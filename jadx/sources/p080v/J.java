package p080v;

import B0.a;
import B0.b;
import B0.g;
import B0.h;
import B0.i;
import B0.q;
import B0.s;
import B0.t;
import E2.l;
import L2.c;
import L2.e;
import V.p;
import p065r.T;
import p076u.d;
import p077u0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class J extends p implements m0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f11552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d f11553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public T f11554s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f11555t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11556u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g f11557v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final H f11558w = new H(this, 0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public H f11559x;

    public J(c cVar, d dVar, T t4, boolean z3, boolean z4) {
        this.f11552q = cVar;
        this.f11553r = dVar;
        this.f11554s = t4;
        this.f11555t = z3;
        this.f11556u = z4;
        I0();
    }

    @Override // p077u0.m0
    public final void B(i iVar) {
        e[] eVarArr = s.f344a;
        t tVar = q.f328l;
        e[] eVarArr2 = s.f344a;
        e eVar = eVarArr2[6];
        tVar.a(iVar, Boolean.TRUE);
        iVar.g(q.D, this.f11558w);
        if (this.f11554s == T.f10318d) {
            g gVar = this.f11557v;
            if (gVar == null) {
                l.i("scrollAxisRange");
                throw null;
            }
            t tVar2 = q.f332p;
            e eVar2 = eVarArr2[11];
            tVar2.a(iVar, gVar);
        } else {
            g gVar2 = this.f11557v;
            if (gVar2 == null) {
                l.i("scrollAxisRange");
                throw null;
            }
            t tVar3 = q.f331o;
            e eVar3 = eVarArr2[10];
            tVar3.a(iVar, gVar2);
        }
        H h4 = this.f11559x;
        if (h4 != null) {
            iVar.g(h.f263f, new a(null, h4));
        }
        iVar.g(h.f257A, new a(null, new A.J(3, new G(this, 0))));
        b bVar = this.f11553r.f10974b ? new b(-1, 1) : new b(1, -1);
        t tVar4 = q.f322f;
        e eVar4 = eVarArr2[20];
        tVar4.a(iVar, bVar);
    }

    public final void I0() {
        this.f11557v = new g(new G(this, 1), new G(this, 2), this.f11556u);
        this.f11559x = this.f11555t ? new H(this, 1) : null;
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
