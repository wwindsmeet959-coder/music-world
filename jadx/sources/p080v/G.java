package p080v;

import D2.a;
import E2.m;
import J.C0110g0;
import p065r.T;
import p069s0.I;
import p076u.w;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class G extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J f11546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(J j4, int i4) {
        super(0);
        this.f11545e = i4;
        this.f11546f = j4;
    }

    @Override // D2.a
    public final Object a() {
        long jF;
        switch (this.f11545e) {
            case 0:
                J j4 = this.f11546f;
                w wVar = j4.f11553r.f10973a;
                if (wVar.g().f11050n == T.f10318d) {
                    I i4 = wVar.g().f11053q;
                    jF = d.f(i4.k(), i4.d()) & 4294967295L;
                } else {
                    I i5 = wVar.g().f11053q;
                    jF = d.f(i5.k(), i5.d()) >> 32;
                }
                int i6 = (int) jF;
                w wVar2 = j4.f11553r.f10973a;
                return Float.valueOf(i6 - ((-wVar2.g().f11047k) + wVar2.g().f11051o));
            case 1:
                w wVar3 = this.f11546f.f11553r.f10973a;
                return Float.valueOf((((C0110g0) wVar3.f11091d.f897b).f() * 500) + ((C0110g0) wVar3.f11091d.f898c).f());
            default:
                w wVar4 = this.f11546f.f11553r.f10973a;
                int iF = ((C0110g0) wVar4.f11091d.f897b).f();
                int iF2 = ((C0110g0) wVar4.f11091d.f898c).f();
                return Float.valueOf(wVar4.d() ? (iF * 500) + iF2 + 100 : (iF * 500) + iF2);
        }
    }
}
