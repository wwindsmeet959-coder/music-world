package p090y;

import D0.G;
import D2.c;
import E2.m;
import T.t;
import p053o.J;
import p064q2.y;

/* JADX INFO: renamed from: y.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0935n extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ G0 f12542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f12543g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0935n(G0 g4, c cVar, int i4) {
        super(1);
        this.f12541e = i4;
        this.f12542f = g4;
        this.f12543g = cVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f12541e) {
            case 0:
                G g4 = (G) obj;
                G0 g5 = this.f12542f;
                if (g5 != null) {
                    g5.f12315b.setValue(g4);
                }
                c cVar = this.f12543g;
                if (cVar != null) {
                    cVar.invoke(g4);
                }
                return y.f10150a;
            default:
                G0 g6 = this.f12542f;
                t tVar = g6.f12317d;
                c cVar2 = this.f12543g;
                tVar.add(cVar2);
                return new J(g6, cVar2, 9);
        }
    }
}
