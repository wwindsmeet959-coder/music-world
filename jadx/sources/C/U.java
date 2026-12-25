package C;

import J.C0116j0;
import p090y.C0914b0;
import p090y.D0;
import p090y.J0;
import p090y.m0;

/* JADX INFO: loaded from: classes.dex */
public final class U implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f416b;

    public /* synthetic */ U(X x3, int i4) {
        this.f415a = i4;
        this.f416b = x3;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void j() {
    }

    @Override // p090y.m0
    public final void a() {
        switch (this.f415a) {
            case 0:
                X x3 = this.f416b;
                x3.f435o.setValue(null);
                x3.f436p.setValue(null);
                break;
            default:
                i();
                break;
        }
    }

    @Override // p090y.m0
    public final void b() {
        switch (this.f415a) {
            case 0:
                X x3 = this.f416b;
                x3.f435o.setValue(null);
                x3.f436p.setValue(null);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [D2.c, E2.m] */
    @Override // p090y.m0
    public final void c(long j4) {
        D0 d0D;
        D0 d0D2;
        D0 d0D3;
        switch (this.f415a) {
            case 0:
                X x3 = this.f416b;
                long jI = x3.i(true);
                float f4 = E.f365a;
                long jP = p000a.a.P(p005b0.c.d(jI), p005b0.c.e(jI) - 1.0f);
                C0914b0 c0914b0 = x3.f424d;
                if (c0914b0 != null && (d0D = c0914b0.d()) != null) {
                    long jE = d0D.e(jP);
                    x3.f432l = jE;
                    x3.f436p.setValue(new p005b0.c(jE));
                    x3.f434n = 0L;
                    x3.f435o.setValue(p090y.O.f12350d);
                    x3.p(false);
                    break;
                }
                break;
            default:
                X x4 = this.f416b;
                if (x4.h()) {
                    C0116j0 c0116j0 = x4.f435o;
                    if (((p090y.O) c0116j0.getValue()) == null) {
                        c0116j0.setValue(p090y.O.f12352f);
                        x4.f437q = -1;
                        x4.k();
                        C0914b0 c0914b1 = x4.f424d;
                        if (c0914b1 == null || (d0D3 = c0914b1.d()) == null || !d0D3.c(j4)) {
                            C0914b0 c0914b2 = x4.f424d;
                            if (c0914b2 != null && (d0D2 = c0914b2.d()) != null) {
                                int iB = d0D2.b(j4, true);
                                x4.f422b.b(iB);
                                J0.w wVarC = X.c(x4.j().f2271a, p046m0.d.p(iB, iB));
                                x4.f(false);
                                p038k0.a aVar = x4.f428h;
                                if (aVar != null) {
                                    ((p038k0.b) aVar).a();
                                }
                                x4.f423c.invoke(wVarC);
                            }
                        } else if (x4.j().f2271a.f655a.length() != 0) {
                            x4.f(false);
                            x4.f433m = Integer.valueOf((int) (X.a(x4, J0.w.a(x4.j(), null, D0.I.f625b, 5), j4, true, false, C0034s.f528e, true) >> 32));
                        }
                        x4.n(p090y.P.f12354d);
                        x4.f432l = j4;
                        x4.f436p.setValue(new p005b0.c(j4));
                        x4.f434n = 0L;
                        break;
                    }
                }
                break;
        }
    }

    @Override // p090y.m0
    public final void d() {
        int i4 = this.f415a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Type inference failed for: r0v6, types: [D2.c, E2.m] */
    @Override // p090y.m0
    public final void e(long j4) {
        D0 d0D;
        p038k0.a aVar;
        D0 d0D2;
        Integer num;
        int iB;
        switch (this.f415a) {
            case 0:
                X x3 = this.f416b;
                x3.f434n = p005b0.c.h(x3.f434n, j4);
                C0914b0 c0914b0 = x3.f424d;
                if (c0914b0 != null && (d0D = c0914b0.d()) != null) {
                    x3.f436p.setValue(new p005b0.c(p005b0.c.h(x3.f432l, x3.f434n)));
                    J0 j5 = x3.f422b;
                    p005b0.c cVarG = x3.g();
                    E2.l.b(cVarG);
                    int iB2 = d0D.b(cVarG.f7060a, true);
                    j5.b(iB2);
                    long jP = p046m0.d.p(iB2, iB2);
                    if (!D0.I.a(jP, x3.j().f2272b)) {
                        C0914b0 c0914b1 = x3.f424d;
                        if ((c0914b1 == null || ((Boolean) c0914b1.f12410q.getValue()).booleanValue()) && (aVar = x3.f428h) != null) {
                            ((p038k0.b) aVar).a();
                        }
                        x3.f423c.invoke(X.c(x3.j().f2271a, jP));
                        break;
                    }
                }
                break;
            default:
                X x4 = this.f416b;
                if (x4.h() && x4.j().f2271a.f655a.length() != 0) {
                    x4.f434n = p005b0.c.h(x4.f434n, j4);
                    C0914b0 c0914b2 = x4.f424d;
                    if (c0914b2 != null && (d0D2 = c0914b2.d()) != null) {
                        x4.f436p.setValue(new p005b0.c(p005b0.c.h(x4.f432l, x4.f434n)));
                        Integer num2 = x4.f433m;
                        r rVar = C0034s.f528e;
                        if (num2 == null) {
                            p005b0.c cVarG2 = x4.g();
                            E2.l.b(cVarG2);
                            if (d0D2.c(cVarG2.f7060a)) {
                                num = x4.f433m;
                                if (num != null) {
                                    iB = num.intValue();
                                } else {
                                    iB = d0D2.b(x4.f432l, false);
                                }
                                p005b0.c cVarG3 = x4.g();
                                E2.l.b(cVarG3);
                                int iB3 = d0D2.b(cVarG3.f7060a, false);
                                if (x4.f433m == null || iB != iB3) {
                                    J0.w wVarJ = x4.j();
                                    p005b0.c cVarG4 = x4.g();
                                    E2.l.b(cVarG4);
                                    X.a(x4, wVarJ, cVarG4.f7060a, false, false, rVar, true);
                                }
                            } else {
                                J0 j6 = x4.f422b;
                                int iB4 = d0D2.b(x4.f432l, true);
                                j6.b(iB4);
                                J0 j7 = x4.f422b;
                                p005b0.c cVarG5 = x4.g();
                                E2.l.b(cVarG5);
                                int iB5 = d0D2.b(cVarG5.f7060a, true);
                                j7.b(iB5);
                                if (iB4 == iB5) {
                                    rVar = C0034s.f527d;
                                }
                                J0.w wVarJ2 = x4.j();
                                p005b0.c cVarG6 = x4.g();
                                E2.l.b(cVarG6);
                                X.a(x4, wVarJ2, cVarG6.f7060a, false, false, rVar, true);
                            }
                        } else {
                            num = x4.f433m;
                            if (num != null) {
                                iB = num.intValue();
                            } else {
                                iB = d0D2.b(x4.f432l, false);
                            }
                            p005b0.c cVarG7 = x4.g();
                            E2.l.b(cVarG7);
                            int iB6 = d0D2.b(cVarG7.f7060a, false);
                            if (x4.f433m == null) {
                            }
                            J0.w wVarJ3 = x4.j();
                            p005b0.c cVarG8 = x4.g();
                            E2.l.b(cVarG8);
                            X.a(x4, wVarJ3, cVarG8.f7060a, false, false, rVar, true);
                        }
                        int i4 = D0.I.f626c;
                    }
                    x4.p(false);
                    break;
                }
                break;
        }
    }

    public void i() {
        X x3 = this.f416b;
        x3.f435o.setValue(null);
        x3.f436p.setValue(null);
        x3.p(true);
        x3.f433m = null;
        boolean zB = D0.I.b(x3.j().f2272b);
        x3.n(zB ? p090y.P.f12356f : p090y.P.f12355e);
        C0914b0 c0914b0 = x3.f424d;
        if (c0914b0 != null) {
            c0914b0.f12406m.setValue(Boolean.valueOf(!zB && p3.d.I(x3, true)));
        }
        C0914b0 c0914b1 = x3.f424d;
        if (c0914b1 != null) {
            c0914b1.f12407n.setValue(Boolean.valueOf(!zB && p3.d.I(x3, false)));
        }
        C0914b0 c0914b2 = x3.f424d;
        if (c0914b2 == null) {
            return;
        }
        c0914b2.f12408o.setValue(Boolean.valueOf(zB && p3.d.I(x3, true)));
    }

    @Override // p090y.m0
    public final void onCancel() {
        switch (this.f415a) {
            case 0:
                break;
            default:
                i();
                break;
        }
    }
}
