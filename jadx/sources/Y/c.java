package Y;

import A.G;
import E2.l;
import E2.m;
import E2.s;
import p065r.Y;
import p077u0.o0;
import p077u0.p0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f5303f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(G g4, e eVar, s sVar) {
        super(1);
        this.f5302e = 0;
        this.f5303f = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        boolean z3;
        switch (this.f5302e) {
            case 0:
                if (!((e) obj).f3701p) {
                    return o0.f11360e;
                }
                s sVar = this.f5303f;
                sVar.f877d = sVar.f877d;
                return o0.f11359d;
            case 1:
                if (!((p054o0.m) obj).f9481s) {
                    return o0.f11359d;
                }
                this.f5303f.f877d = false;
                return o0.f11361f;
            default:
                p0 p0Var = (p0) obj;
                s sVar2 = this.f5303f;
                if (sVar2.f877d) {
                    z3 = true;
                } else {
                    l.c("null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode", p0Var);
                    if (((Y) p0Var).f10357q) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                sVar2.f877d = z3;
                return Boolean.valueOf(!z3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(s sVar, int i4) {
        super(1);
        this.f5302e = i4;
        this.f5303f = sVar;
    }
}
