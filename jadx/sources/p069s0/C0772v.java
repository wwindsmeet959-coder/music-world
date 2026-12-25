package p069s0;

import D2.c;
import D2.e;
import L.a;
import L.d;
import P0.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067r2.t;
import p077u0.D;
import p077u0.J;

/* JADX INFO: renamed from: s0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0772v implements a0, J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0774x f10678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f10679e;

    public C0772v(D d4) {
        this.f10679e = d4;
        this.f10678d = d4.f10604k;
    }

    @Override // P0.b
    public final long A(float f4) {
        return this.f10678d.A(f4);
    }

    @Override // P0.b
    public final long D(long j4) {
        return this.f10678d.D(j4);
    }

    @Override // P0.b
    public final float E(float f4) {
        return this.f10678d.a() * f4;
    }

    @Override // P0.b
    public final float L(long j4) {
        return this.f10678d.L(j4);
    }

    @Override // p069s0.J
    public final I R(int i4, int i5, Map map, c cVar) {
        return this.f10678d.o(i4, i5, map, cVar);
    }

    @Override // P0.b
    public final int S(float f4) {
        return this.f10678d.S(f4);
    }

    @Override // P0.b
    public final long Z(long j4) {
        return this.f10678d.Z(j4);
    }

    @Override // P0.b
    public final float a() {
        return this.f10678d.f10687e;
    }

    @Override // P0.b
    public final float c0(long j4) {
        return this.f10678d.c0(j4);
    }

    @Override // p069s0.InterfaceC0766o
    public final k getLayoutDirection() {
        return this.f10678d.f10686d;
    }

    @Override // P0.b
    public final long l0(float f4) {
        return this.f10678d.l0(f4);
    }

    @Override // p069s0.a0
    public final List m(Object obj, e eVar) {
        D d4 = this.f10679e;
        D d5 = (D) d4.f10603j.get(obj);
        List listM = d5 != null ? d5.m() : null;
        if (listM != null) {
            return listM;
        }
        d dVar = d4.f10609p;
        int i4 = dVar.f2478f;
        int i5 = d4.f10601h;
        if (i4 < i5) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i4 == i5) {
            dVar.c(obj);
        } else {
            Object[] objArr = dVar.f2476d;
            Object obj2 = objArr[i5];
            objArr[i5] = obj;
        }
        d4.f10601h++;
        HashMap map = d4.f10606m;
        if (!map.containsKey(obj)) {
            d4.f10608o.put(obj, d4.g(obj, eVar));
            D d6 = d4.f10597d;
            if (d6.f11149z.f11208c == 3) {
                d6.O(true);
            } else {
                D.P(d6, true, 6);
            }
        }
        D d7 = (D) map.get(obj);
        if (d7 == null) {
            return t.f10570d;
        }
        List listX0 = d7.f11149z.f11223r.x0();
        a aVar = (a) listX0;
        int i6 = aVar.f2470d.f2478f;
        for (int i7 = 0; i7 < i6; i7++) {
            ((J) aVar.get(i7)).f11187H.f11207b = true;
        }
        return listX0;
    }

    @Override // p069s0.J
    public final I o(int i4, int i5, Map map, c cVar) {
        return this.f10678d.o(i4, i5, map, cVar);
    }

    @Override // P0.b
    public final float p() {
        return this.f10678d.f10688f;
    }

    @Override // P0.b
    public final float r0(int i4) {
        return this.f10678d.r0(i4);
    }

    @Override // P0.b
    public final float s0(float f4) {
        return f4 / this.f10678d.a();
    }

    @Override // p069s0.InterfaceC0766o
    public final boolean w() {
        return this.f10678d.w();
    }
}
