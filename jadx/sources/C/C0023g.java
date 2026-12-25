package C;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: C.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0023g extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f487e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f491i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0023g(V.q qVar, D2.a aVar, boolean z3, int i4) {
        super(2);
        this.f490h = qVar;
        this.f491i = aVar;
        this.f488f = z3;
        this.f489g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f487e;
        C0127p c0127p = (C0127p) obj;
        ((Number) obj2).intValue();
        switch (i4) {
            case 0:
                int iZ = C0103d.Z(this.f489g | 1);
                p3.d.l((V.q) this.f490h, (D2.a) this.f491i, this.f488f, c0127p, iZ);
                break;
            default:
                int iZ2 = C0103d.Z(this.f489g | 1);
                p3.d.n(this.f488f, (O0.f) this.f490h, (X) this.f491i, c0127p, iZ2);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0023g(boolean z3, O0.f fVar, X x3, int i4) {
        super(2);
        this.f488f = z3;
        this.f490h = fVar;
        this.f491i = x3;
        this.f489g = i4;
    }
}
