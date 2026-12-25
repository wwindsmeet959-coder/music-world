package V2;

import Q2.AbstractC0157a;
import Q2.AbstractC0180y;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public class r extends AbstractC0157a implements w2.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p079u2.d f5129g;

    public r(p079u2.d dVar, p079u2.i iVar) {
        super(iVar, true);
        this.f5129g = dVar;
    }

    @Override // Q2.f0
    public final boolean P() {
        return true;
    }

    @Override // w2.d
    public final w2.d getCallerFrame() {
        p079u2.d dVar = this.f5129g;
        if (dVar instanceof w2.d) {
            return (w2.d) dVar;
        }
        return null;
    }

    @Override // Q2.f0
    public void o(Object obj) {
        a.j(AbstractC0180y.s(obj), S.m(this.f5129g));
    }

    @Override // Q2.f0
    public void p(Object obj) {
        this.f5129g.resumeWith(AbstractC0180y.s(obj));
    }
}
