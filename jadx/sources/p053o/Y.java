package p053o;

import D2.a;
import D2.c;
import E2.m;
import P0.e;
import P0.f;
import P0.h;
import P0.j;
import android.support.v4.media.session.b;
import p064q2.y;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Y f9242f = new Y(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Y f9243g = new Y(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y f9244h = new Y(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Y f9245i = new Y(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Y f9246j = new Y(1, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Y f9247k = new Y(1, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Y f9248l = new Y(1, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Y f9249m = new Y(1, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Y f9250n = new Y(1, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Y f9251o = new Y(1, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Y f9252p = new Y(1, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Y f9253q = new Y(1, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Y f9254r = new Y(1, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Y f9255s = new Y(1, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Y f9256t = new Y(1, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Y f9257u = new Y(1, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Y f9258v = new Y(1, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Y f9259w = new Y(1, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Y f9260x = new Y(1, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Y f9261y = new Y(1, 19);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(int i4, int i5) {
        super(i4);
        this.f9262e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f9262e) {
            case 0:
                return y.f10150a;
            case 1:
                ((a) obj).a();
                return y.f10150a;
            case 2:
                long j4 = ((f) obj).f2762a;
                return new C0654o(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)));
            case 3:
                C0654o c0654o = (C0654o) obj;
                return new f((((long) Float.floatToRawIntBits(c0654o.f9385a)) << 32) | (((long) Float.floatToRawIntBits(c0654o.f9386b)) & 4294967295L));
            case 4:
                return new C0653n(((e) obj).f2761d);
            case 5:
                return new e(((C0653n) obj).f9382a);
            case 6:
                return new C0653n(((Number) obj).floatValue());
            case 7:
                return Float.valueOf(((C0653n) obj).f9382a);
            case 8:
                long j5 = ((h) obj).f2764a;
                return new C0654o((int) (j5 >> 32), (int) (j5 & 4294967295L));
            case 9:
                C0654o c0654o2 = (C0654o) obj;
                return new h(b.d(Math.round(c0654o2.f9385a), Math.round(c0654o2.f9386b)));
            case 10:
                long j6 = ((j) obj).f2770a;
                return new C0654o((int) (j6 >> 32), (int) (j6 & 4294967295L));
            case 11:
                C0654o c0654o3 = (C0654o) obj;
                int iRound = Math.round(c0654o3.f9385a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c0654o3.f9386b);
                return new j(d.f(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 12:
                return new C0653n(((Number) obj).intValue());
            case 13:
                return Integer.valueOf((int) ((C0653n) obj).f9382a);
            case 14:
                long j7 = ((p005b0.c) obj).f7060a;
                return new C0654o(p005b0.c.d(j7), p005b0.c.e(j7));
            case 15:
                C0654o c0654o4 = (C0654o) obj;
                return new p005b0.c(p000a.a.P(c0654o4.f9385a, c0654o4.f9386b));
            case 16:
                p005b0.d dVar = (p005b0.d) obj;
                return new C0656q(dVar.f7062a, dVar.f7063b, dVar.f7064c, dVar.f7065d);
            case 17:
                C0656q c0656q = (C0656q) obj;
                return new p005b0.d(c0656q.f9399a, c0656q.f9400b, c0656q.f9401c, c0656q.f9402d);
            case 18:
                long j8 = ((p005b0.f) obj).f7074a;
                return new C0654o(p005b0.f.e(j8), p005b0.f.b(j8));
            default:
                C0654o c0654o5 = (C0654o) obj;
                return new p005b0.f(d.m(c0654o5.f9385a, c0654o5.f9386b));
        }
    }
}
