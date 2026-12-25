package p090y;

import D2.e;
import E2.l;
import E2.m;
import J.C0103d;
import J.C0127p;
import J.InterfaceC0124n0;
import V.b;
import V.q;
import androidx.compose.foundation.layout.a;
import p064q2.y;
import p069s0.H;
import p072t.AbstractC0790n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: y.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0911a extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f12381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f12382f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0911a(long j4, q qVar) {
        super(2);
        this.f12381e = j4;
        this.f12382f = qVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            long j4 = this.f12381e;
            if (j4 != 9205357640488583168L) {
                c0127p.V(1828881000);
                q qVarS = a.s(this.f12382f, Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), 0.0f, 0.0f, 12);
                H hE = AbstractC0790n.e(b.f3662e, false);
                int i4 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                q qVarD = V.a.d(c0127p, qVarS);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, hE);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                C0809h c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i4))) {
                    p046m0.a.h(i4, c0127p, i4, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD);
                AbstractC0921f.b(0, 1, c0127p, null);
                c0127p.q(true);
                c0127p.q(false);
            } else {
                c0127p.V(1829217412);
                AbstractC0921f.b(0, 0, c0127p, this.f12382f);
                c0127p.q(false);
            }
        }
        return y.f10150a;
    }
}
