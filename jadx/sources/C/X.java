package C;

import D0.C0043b;
import D0.C0045d;
import D0.C0046e;
import D0.C0048g;
import I0.AbstractC0095l;
import J.C0103d;
import J.C0116j0;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import android.view.ActionMode;
import java.util.ArrayList;
import java.util.List;
import p009c0.C0518u;
import p081v0.C0874h;
import p081v0.InterfaceC0865c0;
import p081v0.K0;
import p081v0.L0;
import p090y.C0914b0;
import p090y.D0;
import p090y.I0;
import p090y.J0;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J0 f422b = p090y.X.f12370c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E2.m f423c = F.f370h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0914b0 f424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0116j0 f425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0865c0 f426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K0 f427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p038k0.a f428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p001a0.p f429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0116j0 f430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0116j0 f431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0116j0 f435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0116j0 f436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f437q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J0.w f438r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public S f439s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final U f440t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final A.G f441u;

    public X(I0 i1) {
        this.f421a = i1;
        J0.w wVar = new J0.w((String) null, 7, 0L);
        J.W w3 = J.W.f1975i;
        this.f425e = C0103d.N(wVar, w3);
        Boolean bool = Boolean.TRUE;
        this.f430j = C0103d.N(bool, w3);
        this.f431k = C0103d.N(bool, w3);
        this.f432l = 0L;
        this.f434n = 0L;
        this.f435o = C0103d.N(null, w3);
        this.f436p = C0103d.N(null, w3);
        this.f437q = -1;
        this.f438r = new J0.w((String) null, 7, 0L);
        int i4 = 1;
        this.f440t = new U(this, i4);
        this.f441u = new A.G(i4, this);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0130  */
    /* JADX WARN: Code duplicated, block: B:67:0x0137  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:70:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0145  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x016b  */
    /* JADX WARN: Type inference failed for: r4v5, types: [D2.c, E2.m] */
    public static final long a(X x3, J0.w wVar, long j4, boolean z3, boolean z4, r rVar, boolean z5) {
        D0 d0D;
        C0033q c0033q;
        C0033q c0033q2;
        boolean z6;
        boolean z7;
        p038k0.a aVar;
        C0032p c0032pQ;
        C0032p c0032p;
        S s3;
        C0033q c0033q3;
        C0032p c0032p2;
        C0032p c0032p3;
        C0031o c0031o;
        boolean z8;
        C0032p c0032p4;
        C0032p c0032p5;
        C0033q c0033q4;
        C0033q c0033qA;
        int i4;
        C0914b0 c0914b0 = x3.f424d;
        if (c0914b0 == null || (d0D = c0914b0.d()) == null) {
            return D0.I.f625b;
        }
        J0 j5 = x3.f422b;
        long j6 = wVar.f2272b;
        int i5 = D0.I.f626c;
        int i6 = (int) (j6 >> 32);
        j5.a(i6);
        J0 j7 = x3.f422b;
        long j8 = wVar.f2272b;
        int i7 = (int) (j8 & 4294967295L);
        j7.a(i7);
        long jP = p046m0.d.p(i6, i7);
        int iB = d0D.b(j4, false);
        int i8 = (z4 || z3) ? iB : (int) (jP >> 32);
        int i9 = (!z4 || z3) ? iB : (int) (jP & 4294967295L);
        S s4 = x3.f439s;
        int i10 = -1;
        if (!z3 && s4 != null && (i4 = x3.f437q) != -1) {
            i10 = i4;
        }
        D0.G g4 = d0D.f12288a;
        if (z3) {
            c0033q = null;
        } else {
            int i11 = (int) (jP >> 32);
            int i12 = (int) (jP & 4294967295L);
            c0033q = new C0033q(new C0032p(p000a.a.o0(g4, i11), i11, 1L), new C0032p(p000a.a.o0(g4, i12), i12, 1L), D0.I.f(jP));
        }
        int i13 = i8;
        S s5 = new S(z4, c0033q, new C0031o(i13, i9, i10, g4));
        Object obj = s5.f404c;
        Object obj2 = s5.f405d;
        if (c0033q != null && s4 != 0 && z4 == s4.f403b) {
            C0031o c0031o2 = (C0031o) s4.f405d;
            if (i13 == c0031o2.f514b && i9 == c0031o2.f515c) {
                return j8;
            }
        }
        x3.f439s = s5;
        x3.f437q = iB;
        switch (rVar.f524d) {
            case 0:
                C0031o c0031o3 = (C0031o) obj2;
                c0033q2 = new C0033q(c0031o3.a(c0031o3.f514b), c0031o3.a(c0031o3.f515c), s5.c() == 1);
                break;
            case 1:
                c0033q2 = E1.b.n(s5, C0034s.f526c);
                break;
            case 2:
                c0033q2 = E1.b.n(s5, C0034s.f525b);
                break;
            default:
                C0033q c0033q5 = (C0033q) obj;
                if (c0033q5 != null) {
                    C0031o c0031o4 = (C0031o) obj2;
                    boolean z9 = s5.f403b;
                    C0032p c0032p6 = c0033q5.f522b;
                    C0032p c0032p7 = c0033q5.f521a;
                    if (z9) {
                        c0032pQ = E1.b.q(s5, c0031o4, c0032p7);
                        c0032p = c0032p6;
                        c0032p6 = c0032p7;
                        c0032p7 = c0032pQ;
                    } else {
                        c0032pQ = E1.b.q(s5, c0031o4, c0032p6);
                        c0032p = c0032pQ;
                    }
                    if (!E2.l.a(c0032pQ, c0032p6)) {
                        if (s5.c() != 1) {
                            s3 = s5;
                            boolean z10 = s3.c() == 3 && c0032p7.f519b > c0032p.f519b;
                            c0033q3 = new C0033q(c0032p7, c0032p, z10);
                            c0032p2 = c0033q3.f522b;
                            c0032p3 = c0033q3.f521a;
                            c0031o = (C0031o) obj2;
                            if (c0032p3.f520c == c0032p2.f520c) {
                                z8 = c0033q3.f523c;
                                if (z8) {
                                    c0032p4 = c0032p3;
                                } else {
                                    c0032p4 = c0032p2;
                                }
                                if (c0032p4.f519b == 0) {
                                    if (z8) {
                                        c0032p5 = c0032p2;
                                    } else {
                                        c0032p5 = c0032p3;
                                    }
                                    if (((D0.G) c0031o.f517e).f615a.f605a.f655a.length() != c0032p5.f519b) {
                                        String str = ((D0.G) c0031o.f517e).f615a.f605a.f655a;
                                        c0033q4 = (C0033q) obj;
                                        if (c0033q4 == null) {
                                        }
                                    }
                                }
                            } else if (c0032p3.f519b == c0032p2.f519b) {
                                String str2 = ((D0.G) c0031o.f517e).f615a.f605a.f655a;
                                c0033q4 = (C0033q) obj;
                                if (c0033q4 == null && str2.length() != 0) {
                                    String str3 = ((D0.G) c0031o.f517e).f615a.f605a.f655a;
                                    int length = str3.length();
                                    boolean z11 = s3.f403b;
                                    int i14 = c0031o.f514b;
                                    if (i14 == 0) {
                                        int iP = p090y.X.p(0, str3);
                                        c0033qA = z11 ? C0033q.a(c0033q3, E1.b.v(c0032p3, c0031o, iP), null, true, 2) : C0033q.a(c0033q3, null, E1.b.v(c0032p2, c0031o, iP), false, 1);
                                    } else if (i14 == length) {
                                        int iS = p090y.X.s(length, str3);
                                        c0033qA = z11 ? C0033q.a(c0033q3, E1.b.v(c0032p3, c0031o, iS), null, false, 2) : C0033q.a(c0033q3, null, E1.b.v(c0032p2, c0031o, iS), true, 1);
                                    } else {
                                        boolean z12 = c0033q4.f523c;
                                        int iS2 = z11 ^ z12 ? p090y.X.s(i14, str3) : p090y.X.p(i14, str3);
                                        c0033qA = z11 ? C0033q.a(c0033q3, E1.b.v(c0032p3, c0031o, iS2), null, z12, 2) : C0033q.a(c0033q3, null, E1.b.v(c0032p2, c0031o, iS2), z12, 1);
                                    }
                                    c0033q5 = c0033qA;
                                }
                            }
                            c0033q5 = c0033q3;
                        } else {
                            s3 = s5;
                        }
                        c0033q3 = new C0033q(c0032p7, c0032p, z10);
                        c0032p2 = c0033q3.f522b;
                        c0032p3 = c0033q3.f521a;
                        c0031o = (C0031o) obj2;
                        if (c0032p3.f520c == c0032p2.f520c) {
                            z8 = c0033q3.f523c;
                            if (z8) {
                                c0032p4 = c0032p3;
                            } else {
                                c0032p4 = c0032p2;
                            }
                            if (c0032p4.f519b == 0) {
                                if (z8) {
                                    c0032p5 = c0032p2;
                                } else {
                                    c0032p5 = c0032p3;
                                }
                                if (((D0.G) c0031o.f517e).f615a.f605a.f655a.length() != c0032p5.f519b) {
                                    String str4 = ((D0.G) c0031o.f517e).f615a.f605a.f655a;
                                    c0033q4 = (C0033q) obj;
                                    if (c0033q4 == null) {
                                    }
                                }
                            }
                        } else if (c0032p3.f519b == c0032p2.f519b) {
                            String str5 = ((D0.G) c0031o.f517e).f615a.f605a.f655a;
                            c0033q4 = (C0033q) obj;
                            if (c0033q4 == null) {
                            }
                        }
                        c0033q5 = c0033q3;
                    }
                    c0033q2 = c0033q5;
                } else {
                    c0033q2 = E1.b.n(s5, C0034s.f526c);
                }
                break;
        }
        J0 j9 = x3.f422b;
        int i15 = c0033q2.f521a.f519b;
        j9.b(i15);
        J0 j10 = x3.f422b;
        int i16 = c0033q2.f522b.f519b;
        j10.b(i16);
        long jP2 = p046m0.d.p(i15, i16);
        if (D0.I.a(jP2, j8)) {
            return j8;
        }
        boolean z13 = D0.I.f(jP2) != D0.I.f(j8) && D0.I.a(p046m0.d.p((int) (4294967295L & jP2), (int) (jP2 >> 32)), j8);
        boolean z14 = D0.I.b(jP2) && D0.I.b(j8);
        C0048g c0048g = wVar.f2271a;
        if (z5 && c0048g.f655a.length() > 0 && !z13 && !z14 && (aVar = x3.f428h) != null) {
            ((p038k0.b) aVar).a();
        }
        x3.f423c.invoke(c(c0048g, jP2));
        if (!z5) {
            x3.p(!D0.I.b(jP2));
        }
        C0914b0 c0914b1 = x3.f424d;
        if (c0914b1 != null) {
            c0914b1.f12410q.setValue(Boolean.valueOf(z5));
        }
        C0914b0 c0914b2 = x3.f424d;
        if (c0914b2 != null) {
            c0914b2.f12406m.setValue(Boolean.valueOf(!D0.I.b(jP2) && p3.d.I(x3, true)));
        }
        C0914b0 c0914b3 = x3.f424d;
        if (c0914b3 == null) {
            z6 = false;
        } else {
            if (D0.I.b(jP2)) {
                z6 = false;
            } else {
                z6 = false;
                if (p3.d.I(x3, false)) {
                    z7 = true;
                }
                c0914b3.f12407n.setValue(Boolean.valueOf(z7));
            }
            z7 = z6;
            c0914b3.f12407n.setValue(Boolean.valueOf(z7));
        }
        C0914b0 c0914b4 = x3.f424d;
        if (c0914b4 != null) {
            if (D0.I.b(jP2) && p3.d.I(x3, true)) {
                z6 = true;
            }
            c0914b4.f12408o.setValue(Boolean.valueOf(z6));
        }
        return jP2;
    }

    public static J0.w c(C0048g c0048g, long j4) {
        return new J0.w(c0048g, j4, (D0.I) null);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [D2.c, E2.m] */
    public final void b(boolean z3) {
        if (D0.I.b(j().f2272b)) {
            return;
        }
        InterfaceC0865c0 interfaceC0865c0 = this.f426f;
        if (interfaceC0865c0 != null) {
            ((C0874h) interfaceC0865c0).a(G2.a.B(j()));
        }
        if (z3) {
            int iD = D0.I.d(j().f2272b);
            this.f423c.invoke(c(j().f2271a, p046m0.d.p(iD, iD)));
            n(p090y.P.f12354d);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [D2.c, E2.m] */
    public final void d() {
        if (D0.I.b(j().f2272b)) {
            return;
        }
        InterfaceC0865c0 interfaceC0865c0 = this.f426f;
        if (interfaceC0865c0 != null) {
            ((C0874h) interfaceC0865c0).a(G2.a.B(j()));
        }
        C0048g c0048gD = G2.a.D(j(), j().f2271a.f655a.length());
        C0048g c0048gC = G2.a.C(j(), j().f2271a.f655a.length());
        C0045d c0045d = new C0045d(c0048gD);
        c0045d.b(c0048gC);
        C0048g c0048gC2 = c0045d.c();
        int iE = D0.I.e(j().f2272b);
        this.f423c.invoke(c(c0048gC2, p046m0.d.p(iE, iE)));
        n(p090y.P.f12354d);
        this.f421a.f12328f = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [D2.c, E2.m] */
    public final void e(p005b0.c cVar) {
        int iD;
        if (!D0.I.b(j().f2272b)) {
            C0914b0 c0914b0 = this.f424d;
            D0 d0D = c0914b0 != null ? c0914b0.d() : null;
            if (cVar == null || d0D == null) {
                iD = D0.I.d(j().f2272b);
            } else {
                J0 j4 = this.f422b;
                iD = d0D.b(cVar.f7060a, true);
                j4.b(iD);
            }
            this.f423c.invoke(J0.w.a(j(), null, p046m0.d.p(iD, iD), 5));
        }
        n((cVar == null || j().f2271a.f655a.length() <= 0) ? p090y.P.f12354d : p090y.P.f12356f);
        p(false);
    }

    public final void f(boolean z3) {
        p001a0.p pVar;
        C0914b0 c0914b0 = this.f424d;
        if (c0914b0 != null && !c0914b0.b() && (pVar = this.f429i) != null) {
            pVar.b();
        }
        this.f438r = j();
        p(z3);
        n(p090y.P.f12355e);
    }

    public final p005b0.c g() {
        return (p005b0.c) this.f436p.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.f431k.getValue()).booleanValue();
    }

    public final long i(boolean z3) {
        D0 d0D;
        long j4;
        C0914b0 c0914b0 = this.f424d;
        if (c0914b0 == null || (d0D = c0914b0.d()) == null) {
            return 9205357640488583168L;
        }
        D0.G g4 = d0D.f12288a;
        C0914b0 c0914b1 = this.f424d;
        C0048g c0048g = c0914b1 != null ? c0914b1.f12394a.f12519a : null;
        if (c0048g == null) {
            return 9205357640488583168L;
        }
        if (!E2.l.a(c0048g.f655a, g4.f615a.f605a.f655a)) {
            return 9205357640488583168L;
        }
        J0.w wVarJ = j();
        if (z3) {
            long j5 = wVarJ.f2272b;
            int i4 = D0.I.f626c;
            j4 = j5 >> 32;
        } else {
            long j6 = wVarJ.f2272b;
            int i5 = D0.I.f626c;
            j4 = j6 & 4294967295L;
        }
        int i6 = (int) j4;
        this.f422b.a(i6);
        boolean zF = D0.I.f(j().f2272b);
        int iE = g4.e(i6);
        D0.n nVar = g4.f616b;
        if (iE >= nVar.f682f) {
            return 9205357640488583168L;
        }
        boolean z4 = g4.a(((!z3 || zF) && (z3 || !zF)) ? Math.max(i6 + (-1), 0) : i6) == g4.i(i6);
        nVar.j(i6);
        int length = ((C0048g) nVar.f677a.f688e).f655a.length();
        ArrayList arrayList = nVar.f684h;
        D0.q qVar = (D0.q) arrayList.get(i6 == length ? p067r2.m.t(arrayList) : p000a.a.h0(i6, arrayList));
        C0043b c0043b = qVar.f692a;
        int iB = qVar.b(i6);
        E0.A a3 = c0043b.f639d;
        float fH = z4 ? a3.h(iB, false) : a3.i(iB, false);
        long j7 = g4.f617c;
        return p000a.a.P(E1.b.B(fH, 0.0f, (int) (j7 >> 32)), E1.b.B(nVar.b(iE), 0.0f, (int) (j7 & 4294967295L)));
    }

    public final J0.w j() {
        return (J0.w) this.f425e.getValue();
    }

    public final void k() {
        K0 k4 = this.f427g;
        if ((k4 != null ? ((p081v0.S) k4).f11824d : 0) != 1 || k4 == null) {
            return;
        }
        p081v0.S s3 = (p081v0.S) k4;
        s3.f11824d = 2;
        ActionMode actionMode = s3.f11822b;
        if (actionMode != null) {
            actionMode.finish();
        }
        s3.f11822b = null;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Type inference failed for: r2v12, types: [D2.c, E2.m] */
    public final void l() {
        int i4;
        byte b4 = 2;
        byte b5 = 1;
        InterfaceC0865c0 interfaceC0865c0 = this.f426f;
        if (interfaceC0865c0 != null) {
            ClipData primaryClip = ((C0874h) interfaceC0865c0).f11925a.getPrimaryClip();
            C0048g c0048g = null;
            if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                c0048g = null;
            } else {
                int i5 = 0;
                ClipData.Item itemAt = primaryClip.getItemAt(0);
                CharSequence text = itemAt != null ? itemAt.getText() : null;
                if (text != null) {
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
                        ArrayList arrayList = new ArrayList();
                        E2.l.e("<this>", annotationArr);
                        int length = annotationArr.length - 1;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                Annotation annotation = annotationArr[i6];
                                if (E2.l.a(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                    int spanStart = spanned.getSpanStart(annotation);
                                    int spanEnd = spanned.getSpanEnd(annotation);
                                    String value = annotation.getValue();
                                    Parcel parcelObtain = Parcel.obtain();
                                    byte[] bArrDecode = Base64.decode(value, i5);
                                    parcelObtain.unmarshall(bArrDecode, i5, bArrDecode.length);
                                    parcelObtain.setDataPosition(i5);
                                    long j4 = C0518u.f7299h;
                                    long j5 = j4;
                                    long jW = P0.m.f2776c;
                                    long jW2 = jW;
                                    I0.y yVar = null;
                                    I0.s sVar = null;
                                    I0.t tVar = null;
                                    String string = null;
                                    O0.a aVar = null;
                                    O0.m mVar = null;
                                    O0.h hVar = null;
                                    p009c0.O o4 = null;
                                    while (true) {
                                        if (parcelObtain.dataAvail() > b5) {
                                            byte b6 = parcelObtain.readByte();
                                            if (b6 != b5) {
                                                spanned = spanned;
                                                if (b6 != b4) {
                                                    int i7 = 3;
                                                    if (b6 != 3) {
                                                        if (b6 == 4) {
                                                            b5 = 1;
                                                            if (parcelObtain.dataAvail() >= 1) {
                                                                byte b7 = parcelObtain.readByte();
                                                                sVar = new I0.s((b7 != 0 && b7 == 1) ? 1 : 0);
                                                                b4 = 2;
                                                                i5 = 0;
                                                            }
                                                        } else if (b6 != 5) {
                                                            if (b6 == 6) {
                                                                string = parcelObtain.readString();
                                                            } else if (b6 == 7) {
                                                                if (parcelObtain.dataAvail() >= 5) {
                                                                    byte b8 = parcelObtain.readByte();
                                                                    long j6 = b8 == 1 ? 4294967296L : b8 == 2 ? 8589934592L : 0L;
                                                                    jW2 = P0.n.a(j6, 0L) ? P0.m.f2776c : p3.l.W(parcelObtain.readFloat(), j6);
                                                                }
                                                            } else if (b6 == 8) {
                                                                if (parcelObtain.dataAvail() >= 4) {
                                                                    aVar = new O0.a(parcelObtain.readFloat());
                                                                }
                                                            } else if (b6 == 9) {
                                                                if (parcelObtain.dataAvail() >= 8) {
                                                                    mVar = new O0.m(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                                }
                                                            } else if (b6 != 10) {
                                                                if (b6 != 11) {
                                                                    i4 = 0;
                                                                    if (b6 == 12) {
                                                                        if (parcelObtain.dataAvail() < 20) {
                                                                            break;
                                                                        }
                                                                        long j7 = parcelObtain.readLong();
                                                                        int i8 = C0518u.f7300i;
                                                                        o4 = new p009c0.O(j7, p000a.a.P(parcelObtain.readFloat(), parcelObtain.readFloat()), parcelObtain.readFloat());
                                                                    }
                                                                } else if (parcelObtain.dataAvail() >= 4) {
                                                                    int i9 = parcelObtain.readInt();
                                                                    boolean z3 = (i9 & 2) != 0;
                                                                    boolean z4 = (i9 & 1) != 0;
                                                                    O0.h hVar2 = O0.h.f2698d;
                                                                    O0.h hVar3 = O0.h.f2697c;
                                                                    if (z3 && z4) {
                                                                        List listU = p067r2.m.u(hVar2, hVar3);
                                                                        i4 = 0;
                                                                        Integer numValueOf = 0;
                                                                        int size = listU.size();
                                                                        for (int i10 = 0; i10 < size; i10++) {
                                                                            numValueOf = Integer.valueOf(((O0.h) listU.get(i10)).f2699a | numValueOf.intValue());
                                                                        }
                                                                        hVar = new O0.h(numValueOf.intValue());
                                                                    } else {
                                                                        i4 = 0;
                                                                        hVar = z3 ? hVar2 : z4 ? hVar3 : O0.h.f2696b;
                                                                    }
                                                                }
                                                                i5 = i4;
                                                                spanned = spanned;
                                                                b4 = 2;
                                                                b5 = 1;
                                                            } else if (parcelObtain.dataAvail() >= 8) {
                                                                j5 = parcelObtain.readLong();
                                                                int i11 = C0518u.f7300i;
                                                            }
                                                            b4 = 2;
                                                            b5 = 1;
                                                            i5 = 0;
                                                        } else if (parcelObtain.dataAvail() >= 1) {
                                                            byte b9 = parcelObtain.readByte();
                                                            if (b9 == 0) {
                                                                i7 = 0;
                                                            } else if (b9 == 1) {
                                                                i7 = 1;
                                                            } else if (b9 != 3) {
                                                                if (b9 == 2) {
                                                                    i7 = 2;
                                                                } else {
                                                                    i7 = 0;
                                                                }
                                                            }
                                                            tVar = new I0.t(i7);
                                                            b4 = 2;
                                                            b5 = 1;
                                                            i5 = 0;
                                                        }
                                                        i4 = 0;
                                                        break;
                                                    }
                                                    if (parcelObtain.dataAvail() < 4) {
                                                        i4 = 0;
                                                        break;
                                                    }
                                                    yVar = new I0.y(parcelObtain.readInt());
                                                    b4 = 2;
                                                    b5 = 1;
                                                    i5 = 0;
                                                } else {
                                                    if (parcelObtain.dataAvail() < 5) {
                                                        i4 = 0;
                                                        break;
                                                    }
                                                    byte b10 = parcelObtain.readByte();
                                                    long j8 = b10 == b5 ? 4294967296L : b10 == b4 ? 8589934592L : 0L;
                                                    jW = P0.n.a(j8, 0L) ? P0.m.f2776c : p3.l.W(parcelObtain.readFloat(), j8);
                                                    b4 = 2;
                                                    b5 = 1;
                                                    i5 = 0;
                                                }
                                            } else if (parcelObtain.dataAvail() >= 8) {
                                                j4 = parcelObtain.readLong();
                                                int i12 = C0518u.f7300i;
                                            }
                                        }
                                        i4 = i5;
                                        spanned = spanned;
                                        break;
                                    }
                                    arrayList.add(new C0046e(new D0.B(j4, jW, yVar, sVar, tVar, (AbstractC0095l) null, string, jW2, aVar, mVar, (K0.b) null, j5, hVar, o4, 49152), spanStart, spanEnd));
                                } else {
                                    i4 = i5;
                                    spanned = spanned;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                b5 = 1;
                                i5 = i4;
                                spanned = spanned;
                                b4 = 2;
                            }
                        }
                        c0048g = new C0048g(text.toString(), arrayList, 4);
                    } else {
                        c0048g = new C0048g(text.toString(), null, 6);
                    }
                }
            }
            if (c0048g == null) {
                return;
            }
            C0045d c0045d = new C0045d(G2.a.D(j(), j().f2271a.f655a.length()));
            c0045d.b(c0048g);
            C0048g c0048gC = c0045d.c();
            C0048g c0048gC2 = G2.a.C(j(), j().f2271a.f655a.length());
            C0045d c0045d2 = new C0045d(c0048gC);
            c0045d2.b(c0048gC2);
            C0048g c0048gC3 = c0045d2.c();
            int length2 = c0048g.f655a.length() + D0.I.e(j().f2272b);
            this.f423c.invoke(c(c0048gC3, p046m0.d.p(length2, length2)));
            n(p090y.P.f12354d);
            this.f421a.f12328f = true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [D2.c, E2.m] */
    public final void m() {
        J0.w wVarC = c(j().f2271a, p046m0.d.p(0, j().f2271a.f655a.length()));
        this.f423c.invoke(wVarC);
        this.f438r = J0.w.a(this.f438r, null, wVarC.f2272b, 5);
        f(true);
    }

    public final void n(p090y.P p4) {
        C0914b0 c0914b0 = this.f424d;
        if (c0914b0 != null) {
            if (c0914b0.a() == p4) {
                c0914b0 = null;
            }
            if (c0914b0 != null) {
                c0914b0.f12404k.setValue(p4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a  */
    public final void o() {
        W w3;
        p005b0.d dVar;
        float fE;
        p069s0.r rVarC;
        p069s0.r rVarC2;
        p069s0.r rVarC3;
        p069s0.r rVarC4;
        InterfaceC0865c0 interfaceC0865c0;
        if (h()) {
            C0914b0 c0914b0 = this.f424d;
            if (c0914b0 == null || ((Boolean) c0914b0.f12410q.getValue()).booleanValue()) {
                W w4 = !D0.I.b(j().f2272b) ? new W(this, 0) : null;
                boolean zB = D0.I.b(j().f2272b);
                C0116j0 c0116j0 = this.f430j;
                W w5 = (zB || !((Boolean) c0116j0.getValue()).booleanValue()) ? null : new W(this, 1);
                if (!((Boolean) c0116j0.getValue()).booleanValue() || (interfaceC0865c0 = this.f426f) == null) {
                    w3 = null;
                } else {
                    ClipDescription primaryClipDescription = ((C0874h) interfaceC0865c0).f11925a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        w3 = new W(this, 2);
                    } else {
                        w3 = null;
                    }
                }
                W w6 = D0.I.c(j().f2272b) != j().f2271a.f655a.length() ? new W(this, 3) : null;
                K0 k4 = this.f427g;
                if (k4 != null) {
                    C0914b0 c0914b1 = this.f424d;
                    if (c0914b1 == null) {
                        w6 = w6;
                        dVar = p005b0.d.f7061e;
                    } else {
                        C0914b0 c0914b2 = c0914b1.f12409p ? null : c0914b1;
                        if (c0914b2 != null) {
                            J0 j4 = this.f422b;
                            int i4 = (int) (j().f2272b >> 32);
                            j4.a(i4);
                            J0 j5 = this.f422b;
                            int i5 = (int) (j().f2272b & 4294967295L);
                            j5.a(i5);
                            C0914b0 c0914b3 = this.f424d;
                            long jA0 = 0;
                            long jA1 = (c0914b3 == null || (rVarC4 = c0914b3.c()) == null) ? 0L : rVarC4.a0(i(true));
                            C0914b0 c0914b4 = this.f424d;
                            if (c0914b4 != null && (rVarC3 = c0914b4.c()) != null) {
                                jA0 = rVarC3.a0(i(false));
                            }
                            C0914b0 c0914b5 = this.f424d;
                            float fE2 = 0.0f;
                            if (c0914b5 == null || (rVarC2 = c0914b5.c()) == null) {
                                w6 = w6;
                                fE = 0.0f;
                            } else {
                                D0 d0D = c0914b2.d();
                                fE = p005b0.c.e(rVarC2.a0(p000a.a.P(0.0f, d0D != null ? d0D.f12288a.c(i4).f7063b : 0.0f)));
                            }
                            C0914b0 c0914b6 = this.f424d;
                            if (c0914b6 != null && (rVarC = c0914b6.c()) != null) {
                                D0 d0D2 = c0914b2.d();
                                fE2 = p005b0.c.e(rVarC.a0(p000a.a.P(0.0f, d0D2 != null ? d0D2.f12288a.c(i5).f7063b : 0.0f)));
                            }
                            dVar = new p005b0.d(Math.min(p005b0.c.d(jA1), p005b0.c.d(jA0)), Math.min(fE, fE2), Math.max(p005b0.c.d(jA1), p005b0.c.d(jA0)), (c0914b2.f12394a.f12525g.a() * 25) + Math.max(p005b0.c.e(jA1), p005b0.c.e(jA0)));
                        } else {
                            w6 = w6;
                            dVar = p005b0.d.f7061e;
                        }
                    }
                    p081v0.S s3 = (p081v0.S) k4;
                    o3.g gVar = s3.f11823c;
                    gVar.f9621b = dVar;
                    gVar.f9622c = w4;
                    gVar.f9624e = w5;
                    gVar.f9623d = w3;
                    gVar.f9625f = w6;
                    ActionMode actionMode = s3.f11822b;
                    if (actionMode != null) {
                        actionMode.invalidate();
                    } else {
                        s3.f11824d = 1;
                        s3.f11822b = L0.f11786a.b(s3.f11821a, new p087x0.a(gVar), 1);
                    }
                }
            }
        }
    }

    public final void p(boolean z3) {
        C0914b0 c0914b0 = this.f424d;
        if (c0914b0 != null) {
            c0914b0.f12405l.setValue(Boolean.valueOf(z3));
        }
        if (z3) {
            o();
        } else {
            k();
        }
    }
}
