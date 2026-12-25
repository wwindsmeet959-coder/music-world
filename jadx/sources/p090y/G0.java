package p090y;

import B0.j;
import C.C0017a;
import D0.AbstractC0053l;
import D0.B;
import D0.C0045d;
import D0.C0046e;
import D0.C0048g;
import D0.G;
import D0.H;
import E2.l;
import E2.z;
import J.C0103d;
import J.C0110g0;
import J.C0116j0;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.W;
import S.h;
import T.t;
import V.n;
import V.q;
import android.graphics.Matrix;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.x;
import h3.e;
import java.util.ArrayList;
import java.util.List;
import p000a.a;
import p005b0.c;
import p005b0.d;
import p009c0.C0507i;
import p054o0.o;
import p068s.i;
import p072t.AbstractC0790n;
import p081v0.AbstractC0871f0;

/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f12314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0116j0 f12315b = C0103d.N(null, W.f1975i);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0048g f12316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f12317d;

    public G0(C0048g c0048g) {
        B b4;
        this.f12314a = c0048g;
        C0045d c0045d = new C0045d(c0048g);
        List listA = c0048g.a(c0048g.f655a.length());
        int size = listA.size();
        for (int i4 = 0; i4 < size; i4++) {
            C0046e c0046e = (C0046e) listA.get(i4);
            H hA = ((AbstractC0053l) c0046e.f651a).a();
            if (hA != null && (b4 = hA.f621a) != null) {
                c0045d.a(b4, c0046e.f652b, c0046e.f653c);
            }
        }
        this.f12316c = c0045d.c();
        this.f12317d = new t();
    }

    public final void a(C0127p c0127p, int i4) {
        int i5;
        char c4;
        C0507i c0507iJ;
        boolean z3;
        B b4;
        q qVarN;
        G g4;
        c0127p.X(1154651354);
        char c5 = 2;
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(this) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            Object obj = (p081v0.W) c0127p.l(AbstractC0871f0.f11916p);
            C0048g c0048g = this.f12316c;
            List listA = c0048g.a(c0048g.f655a.length());
            int size = listA.size();
            int i6 = 0;
            while (i6 < size) {
                C0046e c0046e = (C0046e) listA.get(i6);
                int i7 = c0046e.f652b;
                int i8 = c0046e.f653c;
                if (i7 != i8) {
                    c0127p.V(1383677450);
                    boolean zBooleanValue = ((Boolean) new C0936o(this, 2).a()).booleanValue();
                    int i9 = c0046e.f652b;
                    if (zBooleanValue && (g4 = (G) this.f12315b.getValue()) != null) {
                        c0507iJ = g4.j(i9, i8);
                        d dVarB = g4.b(i9);
                        long jP = a.P(g4.e(i9) == g4.e(i8) ? Math.min(g4.b(i8 - 1).f7062a, dVarB.f7062a) : 0.0f, dVarB.f7063b) ^ (-9223372034707292160L);
                        Matrix matrix = c0507iJ.f7276d;
                        if (matrix == null) {
                            c0507iJ.f7276d = new Matrix();
                        } else {
                            matrix.reset();
                        }
                        Matrix matrix2 = c0507iJ.f7276d;
                        l.b(matrix2);
                        matrix2.setTranslate(c.d(jP), c.e(jP));
                        Matrix matrix3 = c0507iJ.f7276d;
                        l.b(matrix3);
                        c0507iJ.f7273a.transform(matrix3);
                    } else {
                        c0507iJ = null;
                    }
                    k3.d dVar = c0507iJ != null ? new k3.d(10, c0507iJ) : null;
                    q qVar = n.f3688a;
                    if (dVar != null && (qVarN = G2.a.n(qVar, dVar)) != null) {
                        qVar = qVarN;
                    }
                    Object objL = c0127p.L();
                    Object obj2 = C0119l.f2024a;
                    if (objL == obj2) {
                        objL = new i();
                        c0127p.f0(objL);
                    }
                    i iVar = (i) objL;
                    q qVarH = androidx.compose.foundation.a.h(qVar.c(new H0(new x(this, i9, i8))), iVar);
                    o.f9483a.getClass();
                    q qVarA = j.a(p054o0.q.h(qVarH, p054o0.q.f9485b), C0927i.f12458r);
                    boolean zI = c0127p.i(this) | c0127p.g(c0046e) | c0127p.i(obj);
                    Object objL2 = c0127p.L();
                    if (zI || objL2 == obj2) {
                        objL2 = new e(this, c0046e, obj, 9);
                        c0127p.f0(objL2);
                    }
                    AbstractC0790n.a(androidx.compose.foundation.a.g(qVarA, iVar, (D2.a) objL2), c0127p, 0);
                    AbstractC0053l abstractC0053l = (AbstractC0053l) c0046e.f651a;
                    H hA = abstractC0053l.a();
                    if (hA == null || (hA.f621a == null && hA.f622b == null && hA.f623c == null && hA.f624d == null)) {
                        z3 = false;
                        c4 = 2;
                        c0127p.V(1386435086);
                        c0127p.q(false);
                    } else {
                        c0127p.V(1384566902);
                        Object objL3 = c0127p.L();
                        if (objL3 == obj2) {
                            objL3 = new C0916c0();
                            c0127p.f0(objL3);
                        }
                        C0916c0 c0916c0 = (C0916c0) objL3;
                        Object objL4 = c0127p.L();
                        if (objL4 == obj2) {
                            b4 = null;
                            objL4 = new E0(c0916c0, iVar, null);
                            c0127p.f0(objL4);
                        } else {
                            b4 = null;
                        }
                        C0103d.g((D2.e) objL4, c0127p, iVar);
                        c4 = 2;
                        Boolean boolValueOf = Boolean.valueOf((c0916c0.f12422a.f() & 2) != 0);
                        C0110g0 c0110g0 = c0916c0.f12422a;
                        Boolean boolValueOf2 = Boolean.valueOf((c0110g0.f() & 1) != 0);
                        Boolean boolValueOf3 = Boolean.valueOf((c0110g0.f() & 4) != 0);
                        H hA2 = abstractC0053l.a();
                        B b5 = hA2 != null ? hA2.f621a : b4;
                        H hA3 = abstractC0053l.a();
                        B b6 = hA3 != null ? hA3.f622b : b4;
                        H hA4 = abstractC0053l.a();
                        B b7 = hA4 != null ? hA4.f623c : b4;
                        H hA5 = abstractC0053l.a();
                        if (hA5 != null) {
                            b4 = hA5.f624d;
                        }
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, b5, b6, b7, b4};
                        boolean zI2 = c0127p.i(this) | c0127p.g(c0046e);
                        Object objL5 = c0127p.L();
                        if (zI2 || objL5 == obj2) {
                            objL5 = new h(this, c0046e, c0916c0, 13);
                            c0127p.f0(objL5);
                        }
                        b(objArr, (D2.c) objL5, c0127p, (i5 << 6) & 896);
                        z3 = false;
                        c0127p.q(false);
                    }
                    c0127p.q(z3);
                } else {
                    c4 = c5;
                    c0127p.V(1386448974);
                    c0127p.q(false);
                }
                i6++;
                c5 = c4;
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new S0.q(this, i4, 7);
        }
    }

    public final void b(Object[] objArr, D2.c cVar, C0127p c0127p, int i4) {
        c0127p.X(-2083052099);
        int i5 = (i4 & 48) == 0 ? (c0127p.i(cVar) ? 32 : 16) | i4 : i4;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(this) ? 256 : 128;
        }
        c0127p.R(-416686647, 0, Integer.valueOf(objArr.length), null);
        for (Object obj : objArr) {
            i5 |= c0127p.i(obj) ? 4 : 0;
        }
        c0127p.q(false);
        if ((i5 & 14) == 0) {
            i5 |= 2;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            z zVar = new z(2);
            ArrayList arrayList = zVar.f883d;
            arrayList.add(cVar);
            zVar.b(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zI = c0127p.i(this) | ((i5 & 112) == 32);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new C0935n(this, cVar, 1);
                c0127p.f0(objL);
            }
            C0103d.f(array, (D2.c) objL, c0127p);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0017a(this, objArr, cVar, i4, 8);
        }
    }
}
