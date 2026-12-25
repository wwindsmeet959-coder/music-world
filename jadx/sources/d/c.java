package d;

import E2.m;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7393e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f7394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f7395g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(D2.a aVar, boolean z3) {
        super(0);
        this.f7394f = z3;
        this.f7395g = (m) aVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [D2.a, E2.j] */
    /* JADX WARN: Type inference failed for: r0v8, types: [D2.a, E2.m] */
    @Override // D2.a
    public final Object a() {
        switch (this.f7393e) {
            case 0:
                e eVar = (e) this.f7395g;
                eVar.f7400a = this.f7394f;
                ?? r0 = eVar.f7402c;
                if (r0 != 0) {
                    r0.a();
                }
                break;
            default:
                if (this.f7394f) {
                    ((m) this.f7395g).a();
                }
                break;
        }
        return y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, boolean z3) {
        super(0);
        this.f7395g = eVar;
        this.f7394f = z3;
    }
}
