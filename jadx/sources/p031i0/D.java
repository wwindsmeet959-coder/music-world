package p031i0;

import A.G;
import D2.c;
import E2.m;
import I0.C0091h;
import p015e0.d;
import p046m0.a;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class D extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ E f8388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(E e4, int i4) {
        super(1);
        this.f8387e = i4;
        this.f8388f = e4;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [D2.a, E2.m] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f8387e) {
            case 0:
                E e4 = this.f8388f;
                e4.f8391d = true;
                e4.f8393f.a();
                return y.f10150a;
            default:
                d dVar = (d) obj;
                E e5 = this.f8388f;
                C0618c c0618c = e5.f8389b;
                float f4 = e5.f8398k;
                float f5 = e5.f8399l;
                C0091h c0091hI = dVar.I();
                long jO = c0091hI.o();
                c0091hI.j().n();
                try {
                    ((G) c0091hI.f1744e).x(f4, f5, 0L);
                    c0618c.a(dVar);
                    return y.f10150a;
                } finally {
                    a.j(c0091hI, jO);
                }
        }
    }
}
