package p057p;

import B0.g;
import B0.i;
import B0.q;
import B0.s;
import B0.t;
import L2.e;
import V.p;
import p077u0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends p implements m0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0 f9987q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9988r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9989s;

    @Override // p077u0.m0
    public final void B(i iVar) {
        e[] eVarArr = s.f344a;
        t tVar = q.f328l;
        e[] eVarArr2 = s.f344a;
        e eVar = eVarArr2[6];
        tVar.a(iVar, Boolean.TRUE);
        g gVar = new g(new y0(this, 0), new y0(this, 1), this.f9988r);
        if (this.f9989s) {
            t tVar2 = q.f332p;
            e eVar2 = eVarArr2[11];
            tVar2.a(iVar, gVar);
        } else {
            t tVar3 = q.f331o;
            e eVar3 = eVarArr2[10];
            tVar3.a(iVar, gVar);
        }
    }
}
