package p053o;

import D2.c;
import E1.b;
import E2.l;
import J.C0103d;
import J.C0116j0;
import J.W;
import p064q2.y;
import p079u2.d;
import p083v2.a;

/* JADX INFO: renamed from: o.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0643d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f9296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0652m f9298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0116j0 f9299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f9300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final P f9301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f9302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f9303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f9304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f9305j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0643d(Object obj, n0 n0Var, Object obj2) {
        this.f9296a = n0Var;
        this.f9297b = obj2;
        C0652m c0652m = new C0652m(n0Var, obj, null, 60);
        this.f9298c = c0652m;
        Boolean bool = Boolean.FALSE;
        W w3 = W.f1975i;
        this.f9299d = C0103d.N(bool, w3);
        this.f9300e = C0103d.N(obj, w3);
        this.f9301f = new P();
        new S(obj2);
        r rVar = c0652m.f9375f;
        boolean z3 = rVar instanceof C0653n;
        r rVar2 = z3 ? AbstractC0644e.f9323e : rVar instanceof C0654o ? AbstractC0644e.f9324f : rVar instanceof C0655p ? AbstractC0644e.f9325g : AbstractC0644e.f9326h;
        this.f9302g = rVar2;
        r rVar3 = z3 ? AbstractC0644e.f9319a : rVar instanceof C0654o ? AbstractC0644e.f9320b : rVar instanceof C0655p ? AbstractC0644e.f9321c : AbstractC0644e.f9322d;
        this.f9303h = rVar3;
        this.f9304i = rVar2;
        this.f9305j = rVar3;
    }

    public static final Object a(C0643d c0643d, Object obj) {
        r rVar = c0643d.f9302g;
        r rVar2 = c0643d.f9304i;
        boolean zA = l.a(rVar2, rVar);
        r rVar3 = c0643d.f9305j;
        if (zA && l.a(rVar3, c0643d.f9303h)) {
            return obj;
        }
        n0 n0Var = c0643d.f9296a;
        r rVar4 = (r) n0Var.f9383a.invoke(obj);
        int iB = rVar4.b();
        boolean z3 = false;
        for (int i4 = 0; i4 < iB; i4++) {
            if (rVar4.a(i4) < rVar2.a(i4) || rVar4.a(i4) > rVar3.a(i4)) {
                rVar4.e(b.B(rVar4.a(i4), rVar2.a(i4), rVar3.a(i4)), i4);
                z3 = true;
            }
        }
        return z3 ? n0Var.f9384b.invoke(rVar4) : obj;
    }

    public static final void b(C0643d c0643d) {
        C0652m c0652m = c0643d.f9298c;
        c0652m.f9375f.d();
        c0652m.f9376g = Long.MIN_VALUE;
        c0643d.f9299d.setValue(Boolean.FALSE);
    }

    public static Object c(C0643d c0643d, Object obj, InterfaceC0651l interfaceC0651l, c cVar, d dVar, int i4) {
        Object objInvoke = c0643d.f9296a.f9384b.invoke(c0643d.f9298c.f9375f);
        c cVar2 = (i4 & 8) != 0 ? null : cVar;
        Object objD = c0643d.d();
        n0 n0Var = c0643d.f9296a;
        return P.a(c0643d.f9301f, new C0641b(c0643d, objInvoke, new Z(interfaceC0651l, n0Var, objD, obj, (r) n0Var.f9383a.invoke(objInvoke)), c0643d.f9298c.f9376g, cVar2, null), dVar);
    }

    public final Object d() {
        return this.f9298c.f9374e.getValue();
    }

    public final Object e(Object obj, d dVar) {
        Object objA = P.a(this.f9301f, new C0642c(this, obj, null), dVar);
        return objA == a.f12117d ? objA : y.f10150a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 java.lang.Object)
      (r2v0 o.n0)
      (wrap java.lang.Object:?: TERNARY null = ((wrap int:0x0000: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Object) : (r3v0 java.lang.Object))
     A[MD:(java.lang.Object, o.n0, java.lang.Object):void (m)] (LINE:26) call: o.d.<init>(java.lang.Object, o.n0, java.lang.Object):void type: THIS */
    public /* synthetic */ C0643d(Object obj, n0 n0Var, Object obj2, int i4) {
        this(obj, n0Var, (i4 & 4) != 0 ? null : obj2);
    }
}
