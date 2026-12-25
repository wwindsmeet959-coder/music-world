package F;

import I0.C0091h;
import J.C0110g0;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.IOException;
import java.util.ArrayList;
import o3.C0668a;
import p009c0.C0518u;
import p053o.AbstractC0644e;
import p053o.AbstractC0663y;
import p053o.C0643d;
import p053o.m0;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f898c = AbstractC0644e.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f899d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f900e;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.a */
    /* JADX WARN: Multi-variable type inference failed */
    public F(D2.a aVar, boolean z3) {
        this.f896a = z3;
        this.f897b = (E2.m) aVar;
    }

    public IOException a(boolean z3, boolean z4, IOException iOException) {
        if (iOException != null) {
            h(iOException);
        }
        l3.h hVar = (l3.h) this.f897b;
        if (z4) {
            if (iOException != null) {
                E2.l.e("call", hVar);
            } else {
                E2.l.e("call", hVar);
            }
        }
        if (z3) {
            if (iOException != null) {
                E2.l.e("call", hVar);
            } else {
                E2.l.e("call", hVar);
            }
        }
        return hVar.h(this, z4, z3, iOException);
    }

    public void b(p077u0.F f4, float f5, long j4) {
        float fFloatValue = ((Number) ((C0643d) this.f898c).d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jC = C0518u.c(fFloatValue, j4);
            if (!this.f896a) {
                f4.h0(jC, f5, (120 & 4) != 0 ? f4.W() : 0L, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                return;
            }
            p015e0.b bVar = f4.f11158d;
            float fE = p005b0.f.e(bVar.b());
            float fB = p005b0.f.b(bVar.b());
            C0091h c0091h = bVar.f7680e;
            long jO = c0091h.o();
            c0091h.j().n();
            try {
                ((C0091h) ((A.G) c0091h.f1744e).f30e).j().i(0.0f, 0.0f, fE, fB, 1);
                f4.h0(jC, f5, (120 & 4) != 0 ? f4.W() : 0L, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
            } finally {
                p046m0.a.j(c0091h, jO);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [D2.a, E2.m] */
    public void c(p068s.h hVar, InterfaceC0178w interfaceC0178w) {
        float f4;
        boolean z3 = hVar instanceof p068s.f;
        ArrayList arrayList = (ArrayList) this.f899d;
        if (z3) {
            arrayList.add(hVar);
        } else if (hVar instanceof p068s.g) {
            arrayList.remove(((p068s.g) hVar).f10588a);
        } else if (hVar instanceof p068s.d) {
            arrayList.add(hVar);
        } else if (hVar instanceof p068s.e) {
            arrayList.remove(((p068s.e) hVar).f10587a);
        } else if (hVar instanceof p068s.b) {
            arrayList.add(hVar);
        } else if (hVar instanceof p068s.c) {
            arrayList.remove(((p068s.c) hVar).f10586a);
        } else if (!(hVar instanceof p068s.a)) {
            return;
        } else {
            arrayList.remove(((p068s.a) hVar).f10585a);
        }
        p068s.h hVar2 = (p068s.h) p067r2.l.O(arrayList);
        if (E2.l.a((p068s.h) this.f900e, hVar2)) {
            return;
        }
        if (hVar2 != null) {
            C0064h c0064h = (C0064h) ((E2.m) this.f897b).a();
            if (z3) {
                f4 = c0064h.f936c;
            } else if (hVar instanceof p068s.d) {
                f4 = c0064h.f935b;
            } else {
                f4 = hVar instanceof p068s.b ? c0064h.f934a : 0.0f;
            }
            m0 m0Var = w.f982a;
            boolean z4 = hVar2 instanceof p068s.f;
            m0 m0Var2 = w.f982a;
            if (!z4 && ((hVar2 instanceof p068s.d) || (hVar2 instanceof p068s.b))) {
                m0Var2 = new m0(45, 0, AbstractC0663y.f9429c);
            }
            AbstractC0180y.q(interfaceC0178w, null, null, new D(this, f4, m0Var2, null), 3);
        } else {
            p068s.h hVar3 = (p068s.h) this.f900e;
            m0 m0Var3 = w.f982a;
            boolean z5 = hVar3 instanceof p068s.f;
            m0 m0Var4 = w.f982a;
            if (!z5 && !(hVar3 instanceof p068s.d) && (hVar3 instanceof p068s.b)) {
                m0Var4 = new m0(150, 0, AbstractC0663y.f9429c);
            }
            AbstractC0180y.q(interfaceC0178w, null, null, new E(this, m0Var4, null), 3);
        }
        this.f900e = hVar2;
    }

    public h3.x d(h3.w wVar) throws IOException {
        m3.d dVar = (m3.d) this.f899d;
        try {
            String strB = h3.w.b(wVar, "Content-Type");
            long jA = dVar.a(wVar);
            return new h3.x(strB, jA, p013d1.r.d(new l3.c(this, dVar.d(wVar), jA)), 1);
        } catch (IOException e4) {
            E2.l.e("call", (l3.h) this.f897b);
            h(e4);
            throw e4;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public int e(A.A a3, C0897t c0897t, boolean z3) {
        int i4;
        Object[] objArr;
        C0091h c0091h;
        int i5;
        p077u0.r rVar = (p077u0.r) this.f900e;
        if (this.f896a) {
            return 0;
        }
        try {
            this.f896a = true;
            A.A aM = ((k3.d) this.f899d).m(a3, c0897t);
            p041l.n nVar = (p041l.n) aM.f1e;
            int iD = nVar.d();
            while (true) {
                if (i4 >= iD) {
                    objArr = true;
                    break;
                }
                p054o0.s sVar = (p054o0.s) nVar.e(i4);
                i4 = (sVar.f9491d || sVar.f9495h) ? 0 : i4 + 1;
                objArr = false;
                break;
            }
            int iD2 = nVar.d();
            int i6 = 0;
            while (true) {
                c0091h = (C0091h) this.f898c;
                if (i6 >= iD2) {
                    break;
                }
                p054o0.s sVar2 = (p054o0.s) nVar.e(i6);
                if (objArr != false || p054o0.q.a(sVar2)) {
                    ((p077u0.D) this.f897b).w(sVar2.f9490c, (p077u0.r) this.f900e, p054o0.q.e(sVar2.f9496i, 1), true);
                    if (!rVar.isEmpty()) {
                        c0091h.b(sVar2.f9488a, rVar, p054o0.q.a(sVar2));
                        rVar.clear();
                    }
                }
                i6++;
            }
            ((p054o0.h) c0091h.f1745f).d();
            boolean zD = c0091h.d(aM, z3);
            int iD3 = nVar.d();
            for (int i7 = 0; i7 < iD3; i7++) {
                p054o0.s sVar3 = (p054o0.s) nVar.e(i7);
                if (!p005b0.c.b(p054o0.q.i(sVar3, true), 0L) && sVar3.b()) {
                    i5 = 2;
                    return (zD ? 1 : 0) | i5;
                }
            }
            i5 = 0;
            return (zD ? 1 : 0) | i5;
        } finally {
            this.f896a = false;
        }
    }

    public void f() {
        if (this.f896a) {
            return;
        }
        p041l.n nVar = (p041l.n) ((k3.d) this.f899d).f8683e;
        int i4 = nVar.f8760g;
        Object[] objArr = nVar.f8759f;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            objArr[i6] = null;
        }
        nVar.f8760g = 0;
        nVar.f8757d = false;
        C0091h c0091h = (C0091h) this.f898c;
        L.d dVar = ((p054o0.h) c0091h.f1745f).f9469a;
        int i7 = dVar.f2478f;
        if (i7 > 0) {
            Object[] objArr2 = dVar.f2476d;
            do {
                ((p054o0.g) objArr2[i5]).f();
                i5++;
            } while (i5 < i7);
        }
        ((p054o0.h) c0091h.f1745f).f9469a.h();
    }

    public h3.v g(boolean z3) throws IOException {
        try {
            h3.v vVarG = ((m3.d) this.f899d).g(z3);
            if (vVarG != null) {
                vVarG.f8348m = this;
            }
            return vVarG;
        } catch (IOException e4) {
            E2.l.e("call", (l3.h) this.f897b);
            h(e4);
            throw e4;
        }
    }

    public void h(IOException iOException) {
        this.f896a = true;
        ((l3.d) this.f898c).c(iOException);
        l3.j jVarH = ((m3.d) this.f899d).h();
        l3.h hVar = (l3.h) this.f897b;
        synchronized (jVarH) {
            try {
                E2.l.e("call", hVar);
                if (!(iOException instanceof o3.B)) {
                    if (!(jVarH.f8902g != null) || (iOException instanceof C0668a)) {
                        jVarH.f8905j = true;
                        if (jVarH.f8908m == 0) {
                            l3.j.d(hVar.f8881d, jVarH.f8897b, iOException);
                            jVarH.f8907l++;
                        }
                    }
                } else if (((o3.B) iOException).f9588d == 8) {
                    int i4 = jVarH.f8909n + 1;
                    jVarH.f8909n = i4;
                    if (i4 > 1) {
                        jVarH.f8905j = true;
                        jVarH.f8907l++;
                    }
                } else if (((o3.B) iOException).f9588d != 9 || !hVar.f8893p) {
                    jVarH.f8905j = true;
                    jVarH.f8907l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(int i4, int i5) {
        if (i4 < 0.0f) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i4 + ')').toString());
        }
        ((C0110g0) this.f897b).i(i4);
        p080v.z zVar = (p080v.z) this.f900e;
        if (i4 != zVar.f11673e) {
            zVar.f11673e = i4;
            int i6 = (i4 / 30) * 30;
            zVar.f11672d.setValue(E1.b.h0(Math.max(i6 - 100, 0), i6 + TsExtractor.TS_STREAM_TYPE_HDMV_DTS));
        }
        ((C0110g0) this.f898c).i(i5);
    }
}
