package p090y;

import D0.C0048g;
import D0.F;
import D0.G;
import D2.a;
import E2.l;
import E2.m;

/* JADX INFO: renamed from: y.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0936o extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ G0 f12547f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0936o(G0 g4, int i4) {
        super(0);
        this.f12546e = i4;
        this.f12547f = g4;
    }

    @Override // D2.a
    public final Object a() {
        F f4;
        switch (this.f12546e) {
            case 0:
                G0 g4 = this.f12547f;
                return Boolean.valueOf(g4 != null ? ((Boolean) new C0936o(g4, 2).a()).booleanValue() : false);
            case 1:
                G0 g5 = this.f12547f;
                return Boolean.valueOf(g5 != null ? ((Boolean) new C0936o(g5, 2).a()).booleanValue() : false);
            default:
                G0 g6 = this.f12547f;
                C0048g c0048g = g6.f12316c;
                G g7 = (G) g6.f12315b.getValue();
                return Boolean.valueOf(l.a(c0048g, (g7 == null || (f4 = g7.f615a) == null) ? null : f4.f605a));
        }
    }
}
