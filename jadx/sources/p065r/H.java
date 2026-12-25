package p065r;

import D2.a;
import E2.m;
import J.Y0;
import P0.b;
import S2.e;
import k3.d;
import p053o.C0661w;
import p057p.q0;
import p064q2.y;
import p077u0.AbstractC0807f;
import p081v0.AbstractC0871f0;

/* JADX INFO: loaded from: classes.dex */
public final class H extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(C0727n0 c0727n0, int i4) {
        super(0);
        this.f10241e = i4;
        this.f10242f = c0727n0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    @Override // D2.a
    public final Object a() {
        boolean z3;
        switch (this.f10241e) {
            case 0:
                e eVar = this.f10242f.f10461w;
                if (eVar != null) {
                    eVar.l(r.f10482a);
                }
                return y.f10150a;
            case 1:
                C0744w0 c0744w0 = this.f10242f.f10451F;
                if (!c0744w0.f10509a.c()) {
                    q0 q0Var = c0744w0.f10510b;
                    z3 = q0Var != null ? q0Var.a() : false;
                }
                return Boolean.valueOf(!z3);
            default:
                Y0 y3 = AbstractC0871f0.f11906f;
                C0727n0 c0727n0 = this.f10242f;
                c0727n0.E.f10439a = new C0661w(new d((b) AbstractC0807f.i(c0727n0, y3)));
                return y.f10150a;
        }
    }
}
