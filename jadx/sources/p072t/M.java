package p072t;

import D2.f;
import E2.m;
import J.C0119l;
import J.C0127p;
import J.W;
import java.util.WeakHashMap;
import p069s0.G;

/* JADX INFO: loaded from: classes.dex */
public final class M extends m implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f10781f = new M(3, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M f10782g = new M(3, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final M f10783h = new M(3, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(int i4, int i5) {
        super(i4);
        this.f10784e = i5;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        W w3 = C0119l.f2024a;
        switch (this.f10784e) {
            case 0:
                ((Number) obj2).intValue();
                return Integer.valueOf(((G) obj).i0(((Number) obj3).intValue()));
            case 1:
                ((Number) obj2).intValue();
                return Integer.valueOf(((G) obj).j0(((Number) obj3).intValue()));
            case 2:
                ((Number) obj2).intValue();
                return Integer.valueOf(((G) obj).f0(((Number) obj3).intValue()));
            case 3:
                C0127p c0127p = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p.V(359872873);
                WeakHashMap weakHashMap = m0.f10883u;
                m0 m0VarF = g0.f(c0127p);
                boolean zG = c0127p.g(m0VarF);
                Object objL = c0127p.L();
                if (zG || objL == w3) {
                    objL = new T(m0VarF.f10886c);
                    c0127p.f0(objL);
                }
                T t4 = (T) objL;
                c0127p.q(false);
                return t4;
            case 4:
                C0127p c0127p2 = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p2.V(359872873);
                WeakHashMap weakHashMap2 = m0.f10883u;
                m0 m0VarF2 = g0.f(c0127p2);
                boolean zG2 = c0127p2.g(m0VarF2);
                Object objL2 = c0127p2.L();
                if (zG2 || objL2 == w3) {
                    objL2 = new T(m0VarF2.f10888e);
                    c0127p2.f0(objL2);
                }
                T t5 = (T) objL2;
                c0127p2.q(false);
                return t5;
            default:
                C0127p c0127p3 = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p3.V(359872873);
                WeakHashMap weakHashMap3 = m0.f10883u;
                m0 m0VarF3 = g0.f(c0127p3);
                boolean zG3 = c0127p3.g(m0VarF3);
                Object objL3 = c0127p3.L();
                if (zG3 || objL3 == w3) {
                    objL3 = new T(m0VarF3.f10889f);
                    c0127p3.f0(objL3);
                }
                T t6 = (T) objL3;
                c0127p3.q(false);
                return t6;
        }
    }
}
