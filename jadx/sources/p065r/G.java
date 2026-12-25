package p065r;

import A.w;
import C.H;
import D2.e;
import E2.v;
import G.C0079o;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import java.util.concurrent.CancellationException;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class G extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0727n0 f10233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C f10234g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H f10235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ w f10236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H f10237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H f10238k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0079o f10239l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(C0727n0 c0727n0, C c4, H h4, w wVar, H h5, H h6, C0079o c0079o, d dVar) {
        super(2, dVar);
        this.f10233f = c0727n0;
        this.f10234g = c4;
        this.f10235h = h4;
        this.f10236i = wVar;
        this.f10237j = h5;
        this.f10238k = h6;
        this.f10239l = c0079o;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        H h4 = this.f10238k;
        C0079o c0079o = this.f10239l;
        G g4 = new G(this.f10233f, this.f10234g, this.f10235h, this.f10236i, this.f10237j, h4, c0079o, dVar);
        g4.f10232e = obj;
        return g4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((G) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0051 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x000b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [Q2.w] */
    /* JADX WARN: Type inference failed for: r2v11, types: [Q2.w] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        ?? r4 = this.f10231d;
        y yVar = y.f10150a;
        C0727n0 c0727n0 = this.f10233f;
        try {
            if (r4 == 0) {
                p064q2.a.e(obj);
                InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f10232e;
                T t4 = c0727n0.f10457s;
                C c4 = this.f10234g;
                H h4 = this.f10235h;
                w wVar = this.f10236i;
                H h5 = this.f10237j;
                H h6 = this.f10238k;
                C0079o c0079o = this.f10239l;
                this.f10232e = interfaceC0178w;
                this.f10231d = 1;
                float f4 = F.f10224a;
                Object objD = b.d(c4, new B(h6, new v(), t4, h4, c0079o, h5, wVar, null), this);
                r4 = objD;
                if (objD != aVar) {
                    r4 = yVar;
                }
                if (r4 == aVar) {
                    return aVar;
                }
            } else {
                if (r4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r4 = (InterfaceC0178w) this.f10232e;
                p064q2.a.e(obj);
            }
        } catch (CancellationException e4) {
            S2.e eVar = c0727n0.f10461w;
            if (eVar != null) {
                eVar.l(r.f10482a);
            }
            if (!AbstractC0180y.n(r4)) {
                throw e4;
            }
        }
        return yVar;
    }
}
