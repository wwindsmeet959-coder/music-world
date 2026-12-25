package p054o0;

import D2.c;
import E2.m;
import E2.w;
import java.util.List;
import p064q2.y;
import p069s0.Q;
import p077u0.o0;
import p077u0.p0;
import p080v.E;
import p080v.U;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f9478f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(w wVar, int i4) {
        super(1);
        this.f9477e = i4;
        this.f9478f = wVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9477e) {
            case 0:
                m mVar = (m) obj;
                w wVar = this.f9478f;
                Object obj2 = wVar.f881d;
                if (obj2 == null && mVar.f9481s) {
                    wVar.f881d = mVar;
                } else if (obj2 != null && mVar.f9480r && mVar.f9481s) {
                    wVar.f881d = mVar;
                }
                return Boolean.TRUE;
            case 1:
                m mVar2 = (m) obj;
                o0 o0Var = o0.f11359d;
                if (!mVar2.f9481s) {
                    return o0Var;
                }
                this.f9478f.f881d = mVar2;
                return mVar2.f9480r ? o0.f11360e : o0Var;
            case 2:
                m mVar3 = (m) obj;
                if (mVar3.f9480r && mVar3.f9481s) {
                    this.f9478f.f881d = mVar3;
                }
                return Boolean.TRUE;
            case 3:
                this.f9478f.f881d = (Q) obj;
                return y.f10150a;
            case 4:
                this.f9478f.f881d = (Q) obj;
                return y.f10150a;
            default:
                p0 p0Var = (p0) obj;
                E2.l.c("null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", p0Var);
                E e4 = ((U) p0Var).f11588q;
                w wVar2 = this.f9478f;
                List listV = (List) wVar2.f881d;
                if (listV != null) {
                    listV.add(e4);
                } else {
                    listV = p067r2.m.v(e4);
                }
                wVar2.f881d = listV;
                return o0.f11360e;
        }
    }
}
