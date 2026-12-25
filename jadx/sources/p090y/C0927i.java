package p090y;

import B0.i;
import B0.q;
import B0.s;
import C.T;
import D0.I;
import D2.c;
import E2.l;
import E2.m;
import J0.g;
import L2.e;
import androidx.room.v;
import java.util.List;
import p053o.L;
import p064q2.y;

/* JADX INFO: renamed from: y.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0927i extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0927i f12446f = new C0927i(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0927i f12447g = new C0927i(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0927i f12448h = new C0927i(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0927i f12449i = new C0927i(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0927i f12450j = new C0927i(1, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0927i f12451k = new C0927i(1, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0927i f12452l = new C0927i(1, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0927i f12453m = new C0927i(1, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0927i f12454n = new C0927i(1, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0927i f12455o = new C0927i(1, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0927i f12456p = new C0927i(1, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0927i f12457q = new C0927i(1, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0927i f12458r = new C0927i(1, 12);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12459e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0927i(int i4, int i5) {
        super(i4);
        this.f12459e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        y yVar = y.f10150a;
        switch (this.f12459e) {
            case 0:
                return yVar;
            case 1:
                return yVar;
            case 2:
                return yVar;
            case 3:
                return yVar;
            case 4:
                L l4 = (L) obj;
                l4.getClass();
                l4.a(Float.valueOf(1.0f), 0);
                l4.a(Float.valueOf(1.0f), 499);
                l4.a(Float.valueOf(0.0f), 500);
                l4.a(Float.valueOf(0.0f), v.MAX_BIND_PARAMETER_CNT);
                return yVar;
            case 5:
                T t4 = (T) obj;
                long j4 = t4.f411f;
                int i4 = I.f626c;
                return new g(((int) (j4 & 4294967295L)) - X.s((int) (4294967295L & j4), t4.f412g.f655a), 0);
            case 6:
                T t5 = (T) obj;
                String str = t5.f412g.f655a;
                long j5 = t5.f411f;
                int i5 = I.f626c;
                int iP = X.p((int) (j5 & 4294967295L), str);
                if (iP != -1) {
                    return new g(0, iP - ((int) (4294967295L & t5.f411f)));
                }
                return null;
            case 7:
                T t6 = (T) obj;
                Integer numE = t6.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j6 = t6.f411f;
                int i6 = I.f626c;
                return new g(((int) (4294967295L & j6)) - iIntValue, 0);
            case 8:
                T t7 = (T) obj;
                Integer numD = t7.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j7 = t7.f411f;
                int i7 = I.f626c;
                return new g(0, iIntValue2 - ((int) (4294967295L & j7)));
            case 9:
                T t8 = (T) obj;
                Integer numC = t8.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j8 = t8.f411f;
                int i8 = I.f626c;
                return new g(((int) (4294967295L & j8)) - iIntValue3, 0);
            case 10:
                T t9 = (T) obj;
                Integer numB = t9.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j9 = t9.f411f;
                int i9 = I.f626c;
                return new g(0, iIntValue4 - ((int) (4294967295L & j9)));
            case 11:
                List list = (List) obj;
                Object obj2 = list.get(1);
                l.c("null cannot be cast to non-null type kotlin.Boolean", obj2);
                p065r.T t10 = ((Boolean) obj2).booleanValue() ? p065r.T.f10318d : p065r.T.f10319e;
                Object obj3 = list.get(0);
                l.c("null cannot be cast to non-null type kotlin.Float", obj3);
                return new B0(t10, ((Float) obj3).floatValue());
            default:
                e[] eVarArr = s.f344a;
                ((i) obj).g(q.f329m, yVar);
                return yVar;
        }
    }
}
