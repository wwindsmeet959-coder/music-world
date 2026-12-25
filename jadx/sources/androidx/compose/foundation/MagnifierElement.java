package androidx.compose.foundation;

import B0.t;
import C.d0;
import E2.l;
import V.p;
import android.view.View;
import p057p.h0;
import p057p.i0;
import p057p.s0;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f5702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D2.c f5703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D2.c f5704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s0 f5711j;

    public MagnifierElement(d0 d0Var, D2.c cVar, D2.c cVar2, float f4, boolean z3, long j4, float f5, float f6, boolean z4, s0 s0Var) {
        this.f5702a = d0Var;
        this.f5703b = cVar;
        this.f5704c = cVar2;
        this.f5705d = f4;
        this.f5706e = z3;
        this.f5707f = j4;
        this.f5708g = f5;
        this.f5709h = f6;
        this.f5710i = z4;
        this.f5711j = s0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.f5702a == magnifierElement.f5702a && this.f5703b == magnifierElement.f5703b && this.f5705d == magnifierElement.f5705d && this.f5706e == magnifierElement.f5706e && this.f5707f == magnifierElement.f5707f && P0.e.a(this.f5708g, magnifierElement.f5708g) && P0.e.a(this.f5709h, magnifierElement.f5709h) && this.f5710i == magnifierElement.f5710i && this.f5704c == magnifierElement.f5704c && this.f5711j.equals(magnifierElement.f5711j);
    }

    @Override // p077u0.S
    public final p f() {
        s0 s0Var = this.f5711j;
        return new h0(this.f5702a, this.f5703b, this.f5704c, this.f5705d, this.f5706e, this.f5707f, this.f5708g, this.f5709h, this.f5710i, s0Var);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        h0 h0Var = (h0) pVar;
        float f4 = h0Var.f9865t;
        long j4 = h0Var.f9867v;
        float f5 = h0Var.f9868w;
        boolean z3 = h0Var.f9866u;
        float f6 = h0Var.f9869x;
        boolean z4 = h0Var.f9870y;
        s0 s0Var = h0Var.f9871z;
        View view = h0Var.f9856A;
        P0.b bVar = h0Var.f9857B;
        h0Var.f9862q = this.f5702a;
        h0Var.f9863r = this.f5703b;
        float f7 = this.f5705d;
        h0Var.f9865t = f7;
        boolean z5 = this.f5706e;
        h0Var.f9866u = z5;
        long j5 = this.f5707f;
        h0Var.f9867v = j5;
        float f8 = this.f5708g;
        h0Var.f9868w = f8;
        float f9 = this.f5709h;
        h0Var.f9869x = f9;
        boolean z6 = this.f5710i;
        h0Var.f9870y = z6;
        h0Var.f9864s = this.f5704c;
        s0 s0Var2 = this.f5711j;
        h0Var.f9871z = s0Var2;
        View viewX = AbstractC0807f.x(h0Var);
        P0.b bVar2 = AbstractC0807f.v(h0Var).f11143t;
        if (h0Var.f9858C != null) {
            t tVar = i0.f9875a;
            if (((!Float.isNaN(f7) || !Float.isNaN(f4)) && f7 != f4 && !s0Var2.a()) || j5 != j4 || !P0.e.a(f8, f5) || !P0.e.a(f9, f6) || z5 != z3 || z6 != z4 || !s0Var2.equals(s0Var) || !viewX.equals(view) || !l.a(bVar2, bVar)) {
                h0Var.J0();
            }
        }
        h0Var.K0();
    }

    public final int hashCode() {
        int iHashCode = this.f5702a.hashCode() * 31;
        D2.c cVar = this.f5703b;
        int iB = p046m0.a.b(p046m0.a.a(this.f5709h, p046m0.a.a(this.f5708g, p046m0.a.c(p046m0.a.b(p046m0.a.a(this.f5705d, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f5706e), this.f5707f, 31), 31), 31), 31, this.f5710i);
        D2.c cVar2 = this.f5704c;
        return this.f5711j.hashCode() + ((iB + (cVar2 != null ? cVar2.hashCode() : 0)) * 31);
    }
}
