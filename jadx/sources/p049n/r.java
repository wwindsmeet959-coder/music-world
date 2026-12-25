package p049n;

import D2.c;
import E2.m;
import S.h;
import android.support.v4.media.session.b;
import p009c0.AbstractC0514p;
import p015e0.d;
import p064q2.y;
import p069s0.P;
import p069s0.Q;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public final class r extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f9080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f9081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f9082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f9083i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Object obj, Object obj2, int i4, long j4, long j5) {
        super(1);
        this.f9079e = i4;
        this.f9082h = obj;
        this.f9080f = j4;
        this.f9081g = j5;
        this.f9083i = obj2;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9079e) {
            case 0:
                P p4 = (P) obj;
                long j4 = this.f9080f;
                long j5 = this.f9081g;
                h hVar = (h) this.f9083i;
                Q q4 = (Q) this.f9082h;
                p4.getClass();
                long jD = b.d(((int) (j4 >> 32)) + ((int) (j5 >> 32)), ((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L)));
                P.a(p4, q4);
                q4.q0(P0.h.c(jD, q4.f10628h), 0.0f, hVar);
                break;
            default:
                F f4 = (F) obj;
                f4.c();
                d.b0(f4, (AbstractC0514p) this.f9082h, this.f9080f, this.f9081g, 0.0f, (p015e0.c) this.f9083i, 104);
                break;
        }
        return y.f10150a;
    }
}
