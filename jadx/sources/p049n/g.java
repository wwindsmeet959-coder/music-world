package p049n;

import D2.c;
import E2.m;
import p009c0.C0518u;
import p012d0.d;
import p053o.C0656q;

/* JADX INFO: loaded from: classes.dex */
public final class g extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f9047f = new g(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f9048g = new g(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f9049h = new g(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, int i5) {
        super(i4);
        this.f9050e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9050e) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                long jB = C0518u.b(((C0518u) obj).f7301a, d.f7437t);
                return new C0656q(C0518u.e(jB), C0518u.i(jB), C0518u.h(jB), C0518u.f(jB));
            default:
                return q.f9077b;
        }
    }
}
