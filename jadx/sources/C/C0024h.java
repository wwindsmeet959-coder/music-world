package C;

import I0.C0091h;
import p009c0.C0505g;
import p009c0.C0510l;

/* JADX INFO: renamed from: C.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0024h extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D2.a f493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0505g f495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0510l f496h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0024h(D2.a aVar, boolean z3, C0505g c0505g, C0510l c0510l) {
        super(1);
        this.f493e = aVar;
        this.f494f = z3;
        this.f495g = c0505g;
        this.f496h = c0510l;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        p077u0.F f4 = (p077u0.F) obj;
        f4.c();
        if (((Boolean) this.f493e.a()).booleanValue()) {
            boolean z3 = this.f494f;
            C0510l c0510l = this.f496h;
            C0505g c0505g = this.f495g;
            if (z3) {
                p015e0.b bVar = f4.f11158d;
                long jW = bVar.W();
                C0091h c0091h = bVar.f7680e;
                long jO = c0091h.o();
                c0091h.j().n();
                try {
                    ((A.G) c0091h.f1744e).x(-1.0f, 1.0f, jW);
                    p015e0.d.x(f4, c0505g, c0510l);
                } finally {
                    p046m0.a.j(c0091h, jO);
                }
            } else {
                p015e0.d.x(f4, c0505g, c0510l);
            }
        }
        return p064q2.y.f10150a;
    }
}
