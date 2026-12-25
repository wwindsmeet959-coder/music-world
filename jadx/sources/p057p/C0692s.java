package p057p;

import A.G;
import D2.c;
import E2.m;
import I0.C0091h;
import p005b0.a;
import p005b0.f;
import p009c0.AbstractC0514p;
import p013d1.S;
import p015e0.b;
import p015e0.d;
import p015e0.g;
import p064q2.y;
import p077u0.F;

/* JADX INFO: renamed from: p.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0692s extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC0514p f9953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f9954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f9955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f9956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f9957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f9958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f9959l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0692s(boolean z3, AbstractC0514p abstractC0514p, long j4, float f4, float f5, long j5, long j6, g gVar) {
        super(1);
        this.f9952e = z3;
        this.f9953f = abstractC0514p;
        this.f9954g = j4;
        this.f9955h = f4;
        this.f9956i = f5;
        this.f9957j = j5;
        this.f9958k = j6;
        this.f9959l = gVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) throws Throwable {
        long j4;
        F f4 = (F) obj;
        f4.c();
        if (this.f9952e) {
            d.T(f4, this.f9953f, 0L, 0L, this.f9954g, 0.0f, null, 246);
        } else {
            long j5 = this.f9954g;
            float fB = a.b(j5);
            float f5 = this.f9955h;
            if (fB < f5) {
                float f6 = this.f9956i;
                b bVar = f4.f11158d;
                float fE = f.e(bVar.b());
                float f7 = this.f9956i;
                float f8 = fE - f7;
                float fB2 = f.b(bVar.b()) - f7;
                AbstractC0514p abstractC0514p = this.f9953f;
                long j6 = this.f9954g;
                C0091h c0091h = bVar.f7680e;
                long jO = c0091h.o();
                c0091h.j().n();
                try {
                    ((C0091h) ((G) c0091h.f1744e).f30e).j().i(f6, f6, f8, fB2, 0);
                    try {
                        d.T(f4, abstractC0514p, 0L, 0L, j6, 0.0f, null, 246);
                        p046m0.a.j(c0091h, jO);
                    } catch (Throwable th) {
                        th = th;
                        j4 = jO;
                        p046m0.a.j(c0091h, j4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j4 = jO;
                }
            } else {
                d.T(f4, this.f9953f, this.f9957j, this.f9958k, S.s(f5, j5), 0.0f, this.f9959l, 208);
            }
        }
        return y.f10150a;
    }
}
