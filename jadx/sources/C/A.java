package C;

import p090y.m0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f354f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A(m0 m0Var, int i4) {
        super(1);
        this.f353e = i4;
        this.f354f = m0Var;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f353e) {
            case 0:
                p054o0.s sVar = (p054o0.s) obj;
                this.f354f.e(p054o0.q.i(sVar, false));
                sVar.a();
                break;
            default:
                this.f354f.c(((p005b0.c) obj).f7060a);
                break;
        }
        return p064q2.y.f10150a;
    }
}
