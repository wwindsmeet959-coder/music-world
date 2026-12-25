package p049n;

import D2.c;
import E2.m;
import p053o.S;
import p053o.c0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f9088f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(u uVar, int i4) {
        super(1);
        this.f9087e = i4;
        this.f9088f = uVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        C c4;
        switch (this.f9087e) {
            case 0:
                c0 c0Var = (c0) obj;
                l lVar = l.f9062d;
                l lVar2 = l.f9063e;
                boolean zA = c0Var.a(lVar, lVar2);
                S s3 = null;
                u uVar = this.f9088f;
                if (zA) {
                    v vVar = uVar.f9095u;
                } else if (c0Var.a(lVar2, l.f9064f)) {
                    w wVar = uVar.f9096v;
                } else {
                    s3 = q.f9078c;
                }
                return s3 == null ? q.f9078c : s3;
            default:
                c0 c0Var2 = (c0) obj;
                l lVar3 = l.f9062d;
                l lVar4 = l.f9063e;
                boolean zA2 = c0Var2.a(lVar3, lVar4);
                u uVar2 = this.f9088f;
                if (zA2) {
                    C c5 = uVar2.f9095u.f9102a.f9026b;
                    return c5 != null ? c5.f9023b : q.f9077b;
                }
                if (c0Var2.a(lVar4, l.f9064f) && (c4 = uVar2.f9096v.f9105a.f9026b) != null) {
                    return c4.f9023b;
                }
                return q.f9077b;
        }
    }
}
