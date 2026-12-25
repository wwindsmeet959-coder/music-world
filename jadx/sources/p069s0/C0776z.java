package p069s0;

import D2.e;
import P0.a;
import P0.k;
import java.util.List;
import p077u0.B;

/* JADX INFO: renamed from: s0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0776z extends B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f10695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f10696c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0776z(D d4, e eVar, String str) {
        super(str);
        this.f10695b = d4;
        this.f10696c = eVar;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        D d4 = this.f10695b;
        k layoutDirection = j4.getLayoutDirection();
        C0774x c0774x = d4.f10604k;
        c0774x.f10686d = layoutDirection;
        c0774x.f10687e = j4.a();
        c0774x.f10688f = j4.p();
        boolean zW = j4.w();
        e eVar = this.f10696c;
        if (zW || d4.f10597d.f11129f == null) {
            d4.f10600g = 0;
            I i4 = (I) eVar.invoke(c0774x, new a(j5));
            return new C0775y(i4, d4, d4.f10600g, i4, 1);
        }
        d4.f10601h = 0;
        I i5 = (I) eVar.invoke(d4.f10605l, new a(j5));
        return new C0775y(i5, d4, d4.f10601h, i5, 0);
    }
}
