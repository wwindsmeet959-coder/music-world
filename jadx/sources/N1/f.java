package N1;

import A.A;
import p041l.p;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A f2605g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i4, A a3) {
        super(i4);
        this.f2605g = a3;
    }

    @Override // p041l.p
    public final void a(Object obj, Object obj2, Object obj3) {
        e eVar = (e) obj2;
        ((j) this.f2605g.f1e).d((b) obj, eVar.f2602a, eVar.f2603b, eVar.f2604c);
    }

    @Override // p041l.p
    public final int e(Object obj, Object obj2) {
        return ((e) obj2).f2604c;
    }
}
