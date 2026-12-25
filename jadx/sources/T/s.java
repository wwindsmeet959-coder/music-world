package T;

import I0.C0091h;
import java.util.Collection;
import java.util.List;
import p080v.F;
import p080v.P;

/* JADX INFO: loaded from: classes.dex */
public final class s extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3315g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i4, Collection collection) {
        super(1);
        this.f3313e = 0;
        this.f3314f = i4;
        this.f3315g = collection;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3313e) {
            case 0:
                return Boolean.valueOf(((List) obj).addAll(this.f3314f, (Collection) this.f3315g));
            case 1:
                Boolean boolC = p001a0.d.C((p001a0.t) obj, this.f3314f);
                ((E2.w) this.f3315g).f881d = boolC;
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : false);
            default:
                p080v.C c4 = (p080v.C) obj;
                p076u.a aVar = ((p076u.w) this.f3315g).f11088a;
                i iVarC = u.c();
                u.f(iVarC, u.d(iVarC), iVarC != null ? iVarC.f() : null);
                for (int i4 = 0; i4 < aVar.f10956a; i4++) {
                    int i5 = this.f3314f + i4;
                    c4.getClass();
                    long j4 = F.f11543a;
                    p080v.E e4 = c4.f11539b;
                    C0091h c0091h = e4.f11542c;
                    if (c0091h != null) {
                        c4.f11538a.add(new P(c0091h, i5, j4, e4.f11541b));
                    }
                }
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(Object obj, int i4, int i5) {
        super(1);
        this.f3313e = i5;
        this.f3315g = obj;
        this.f3314f = i4;
    }
}
