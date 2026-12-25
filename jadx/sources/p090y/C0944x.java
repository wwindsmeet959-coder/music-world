package p090y;

import C.X;
import C.f0;
import C.r;
import D0.I;
import D0.J;
import D2.e;
import E2.m;
import J.C0119l;
import J.C0127p;
import J0.D;
import J0.w;
import P0.b;
import R.f;
import V.q;
import androidx.compose.foundation.layout.a;
import p046m0.d;
import p057p.K;
import p064q2.y;
import p065r.T;
import p084w.c;

/* JADX INFO: renamed from: y.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0944x extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J f12638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B0 f12641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ w f12642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r f12643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ q f12644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q f12645m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ q f12646n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ q f12647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c f12648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ X f12649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f12650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f12651s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ D2.c f12652t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ J0 f12653u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ b f12654v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0944x(C0914b0 c0914b0, J j4, int i4, int i5, B0 b4, w wVar, r rVar, q qVar, q qVar2, q qVar3, q qVar4, c cVar, X x3, boolean z3, boolean z4, D2.c cVar2, J0 j5, b bVar) {
        super(2);
        this.f12637e = c0914b0;
        this.f12638f = j4;
        this.f12639g = i4;
        this.f12640h = i5;
        this.f12641i = b4;
        this.f12642j = wVar;
        this.f12643k = rVar;
        this.f12644l = qVar;
        this.f12645m = qVar2;
        this.f12646n = qVar3;
        this.f12647o = qVar4;
        this.f12648p = cVar;
        this.f12649q = x3;
        this.f12650r = z3;
        this.f12651s = z4;
        this.f12652t = cVar2;
        this.f12653u = j5;
        this.f12654v = bVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p;
        q qVar;
        q k4;
        C0127p c0127p2 = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            C0914b0 c0914b0 = this.f12637e;
            q qVarK = a.k(((P0.e) c0914b0.f12400g.getValue()).f2761d, Float.NaN);
            int i4 = this.f12639g;
            int i5 = this.f12640h;
            J j4 = this.f12638f;
            q qVarB = V.a.b(qVarK, new Q(i4, i5, j4));
            boolean zI = c0127p2.i(c0914b0);
            Object objL = c0127p2.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new K(15, c0914b0);
                c0127p2.f0(objL);
            }
            D2.a aVar = (D2.a) objL;
            B0 b4 = this.f12641i;
            T t4 = (T) b4.f12265e.getValue();
            w wVar = this.f12642j;
            int i6 = I.f626c;
            long j5 = wVar.f2272b;
            int iE = (int) (j5 >> 32);
            long j6 = b4.f12264d;
            if (iE != ((int) (j6 >> 32))) {
                c0127p = c0127p2;
                qVar = qVarB;
            } else {
                c0127p = c0127p2;
                qVar = qVarB;
                iE = (int) (j5 & 4294967295L);
                if (iE == ((int) (j6 & 4294967295L))) {
                    iE = I.e(j5);
                }
            }
            b4.f12264d = j5;
            D dO = X.o(this.f12643k, wVar.f2271a);
            int iOrdinal = t4.ordinal();
            if (iOrdinal == 0) {
                k4 = new K0(b4, iE, dO, aVar);
            } else {
                if (iOrdinal != 1) {
                    throw new B1.c();
                }
                k4 = new S(b4, iE, dO, aVar);
            }
            q qVarA = androidx.compose.foundation.relocation.a.a(V.a.b(G2.a.o(qVar).c(k4).c(this.f12644l).c(this.f12645m), new f0(5, j4)).c(this.f12646n).c(this.f12647o), this.f12648p);
            J0 j7 = this.f12653u;
            C0943w c0943w = new C0943w(this.f12649q, c0914b0, this.f12650r, this.f12651s, this.f12652t, wVar, j7, this.f12654v, this.f12640h);
            C0127p c0127p3 = c0127p;
            d.o(qVarA, f.b(-363167407, c0943w, c0127p3), c0127p3, 48);
        }
        return y.f10150a;
    }
}
