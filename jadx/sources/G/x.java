package G;

import J.C0103d;
import J.C0127p;
import J.C0130q0;
import J.C0146z;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class x extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D2.e f1271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f1272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f1273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D2.e f1274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ R.a f1275i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(D2.e eVar, s sVar, boolean z3, D2.e eVar2, R.a aVar) {
        super(2);
        this.f1271e = eVar;
        this.f1272f = sVar;
        this.f1273g = z3;
        this.f1274h = eVar2;
        this.f1275i = aVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.V(1264683960);
            boolean z3 = this.f1273g;
            s sVar = this.f1272f;
            D2.e eVar = this.f1271e;
            if (eVar != null) {
                C0103d.a(AbstractC0074j.f1217a.a(new C0518u(z3 ? sVar.f1245b : sVar.f1248e)), R.f.b(2035552199, new w(eVar, 0), c0127p), c0127p, 56);
            }
            c0127p.q(false);
            C0146z c0146z = AbstractC0074j.f1217a;
            C0130q0 c0130q0A = c0146z.a(new C0518u(z3 ? sVar.f1244a : sVar.f1247d));
            R.a aVar = this.f1275i;
            D2.e eVar2 = this.f1274h;
            C0103d.a(c0130q0A, R.f.b(-1728894036, new u(eVar, eVar2, aVar, 1), c0127p), c0127p, 56);
            if (eVar2 != null) {
                C0103d.a(c0146z.a(new C0518u(z3 ? sVar.f1246c : sVar.f1249f)), R.f.b(580312062, new w(eVar2, 1), c0127p), c0127p, 56);
            }
        }
        return p064q2.y.f10150a;
    }
}
