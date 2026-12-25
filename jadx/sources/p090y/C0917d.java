package p090y;

import B0.i;
import C.D;
import C.E;
import D2.c;
import E2.m;
import Z.d;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0510l;
import p009c0.C0511m;
import p064q2.y;
import p065r.X0;

/* JADX INFO: renamed from: y.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0917d extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f12424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0917d(long j4, int i4) {
        super(1);
        this.f12423e = i4;
        this.f12424f = j4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f12423e) {
            case 0:
                d dVar = (d) obj;
                float fE = f.e(dVar.f5356d.b()) / 2.0f;
                C0505g c0505gU = p3.d.u(dVar, fE);
                int i4 = Build.VERSION.SDK_INT;
                long j4 = this.f12424f;
                return dVar.c(new X0(fE, c0505gU, new C0510l(j4, 5, i4 >= 29 ? C0511m.f7281a.a(j4, 5) : new PorterDuffColorFilter(AbstractC0514p.F(j4), AbstractC0514p.I(5))), 2));
            default:
                ((i) obj).g(E.f367c, new D(O.f12350d, this.f12424f, 2, true));
                return y.f10150a;
        }
    }
}
