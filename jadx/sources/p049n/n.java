package p049n;

import D2.c;
import E2.m;
import p053o.InterfaceC0664z;
import p053o.c0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f9071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f9072g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(v vVar, w wVar, int i4) {
        super(1);
        this.f9070e = i4;
        this.f9071f = vVar;
        this.f9072g = wVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        InterfaceC0664z interfaceC0664z;
        InterfaceC0664z interfaceC0664z2;
        switch (this.f9070e) {
            case 0:
                c0 c0Var = (c0) obj;
                l lVar = l.f9062d;
                l lVar2 = l.f9063e;
                if (c0Var.a(lVar, lVar2)) {
                    x xVar = this.f9071f.f9102a.f9025a;
                    return (xVar == null || (interfaceC0664z2 = xVar.f9107b) == null) ? q.f9076a : interfaceC0664z2;
                }
                if (!c0Var.a(lVar2, l.f9064f)) {
                    return q.f9076a;
                }
                x xVar2 = this.f9072g.f9105a.f9025a;
                return (xVar2 == null || (interfaceC0664z = xVar2.f9107b) == null) ? q.f9076a : interfaceC0664z;
            default:
                int iOrdinal = ((l) obj).ordinal();
                float f4 = 1.0f;
                if (iOrdinal == 0) {
                    x xVar3 = this.f9071f.f9102a.f9025a;
                    if (xVar3 != null) {
                        f4 = xVar3.f9106a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new B1.c();
                    }
                    x xVar4 = this.f9072g.f9105a.f9025a;
                    if (xVar4 != null) {
                        f4 = xVar4.f9106a;
                    }
                }
                return Float.valueOf(f4);
        }
    }
}
