package R;

import C.C0017a;
import C.Q;
import D2.g;
import E2.A;
import J.C0127p;
import J.C0133s0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements D2.e, D2.f, g, p064q2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p064q2.e f3015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0133s0 f3016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f3017h;

    public a(int i4, boolean z3, p064q2.e eVar) {
        this.f3013d = i4;
        this.f3014e = z3;
        this.f3015f = eVar;
    }

    @Override // D2.f
    public final /* bridge */ /* synthetic */ Object b(Object obj, Object obj2, Object obj3) {
        return d(obj, (C0127p) obj2, ((Number) obj3).intValue());
    }

    public final Object d(Object obj, C0127p c0127p, int i4) {
        c0127p.X(this.f3013d);
        g(c0127p);
        int iA = c0127p.g(this) ? f.a(2, 1) : f.a(1, 1);
        p064q2.e eVar = this.f3015f;
        A.d(3, eVar);
        Object objB = ((D2.f) eVar).b(obj, c0127p, Integer.valueOf(iA | i4));
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(this, obj, i4);
        }
        return objB;
    }

    public final Object e(Object obj, Object obj2, C0127p c0127p, int i4) {
        c0127p.X(this.f3013d);
        g(c0127p);
        int iA = c0127p.g(this) ? f.a(2, 2) : f.a(1, 2);
        p064q2.e eVar = this.f3015f;
        A.d(4, eVar);
        Object objF = ((g) eVar).f(obj, obj2, c0127p, Integer.valueOf(iA | i4));
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(this, obj, obj2, i4);
        }
        return objF;
    }

    @Override // D2.g
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        return e(obj, obj2, (C0127p) obj3, ((Number) obj4).intValue());
    }

    public final void g(C0127p c0127p) {
        C0133s0 c0133s0Z;
        if (!this.f3014e || (c0133s0Z = c0127p.z()) == null) {
            return;
        }
        c0127p.getClass();
        c0133s0Z.f2098a |= 1;
        if (f.c(this.f3016g, c0133s0Z)) {
            this.f3016g = c0133s0Z;
            return;
        }
        ArrayList arrayList = this.f3017h;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f3017h = arrayList2;
            arrayList2.add(c0133s0Z);
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (f.c((C0133s0) arrayList.get(i4), c0133s0Z)) {
                arrayList.set(i4, c0133s0Z);
                return;
            }
        }
        arrayList.add(c0133s0Z);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        int iIntValue = ((Number) obj2).intValue();
        c0127p.X(this.f3013d);
        g(c0127p);
        int iA = iIntValue | (c0127p.g(this) ? f.a(2, 0) : f.a(1, 0));
        p064q2.e eVar = this.f3015f;
        A.d(2, eVar);
        Object objInvoke = ((D2.e) eVar).invoke(c0127p, Integer.valueOf(iA));
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            A.d(2, this);
            c0133s0U.f2101d = this;
        }
        return objInvoke;
    }
}
