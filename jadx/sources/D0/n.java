package D0;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0515q;
import p009c0.N;
import p009c0.O;
import p009c0.S;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f684h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public n(p pVar, long j4, int i4, boolean z3) {
        boolean z4;
        int iG;
        this.f677a = pVar;
        this.f678b = i4;
        if (P0.a.j(j4) != 0 || P0.a.i(j4) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) pVar.f687d;
        int size = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        float f4 = 0.0f;
        while (true) {
            if (i5 >= size) {
                z4 = false;
                break;
            }
            r rVar = (r) arrayList2.get(i5);
            L0.d dVar = rVar.f699a;
            int iH = P0.a.h(j4);
            if (P0.a.c(j4)) {
                iG = P0.a.g(j4) - ((int) Math.ceil(f4));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = P0.a.g(j4);
            }
            C0043b c0043b = new C0043b(dVar, this.f678b - i6, z3, p3.l.e(iH, iG, 5));
            float fB = c0043b.b() + f4;
            E0.A a3 = c0043b.f639d;
            int i7 = i6 + a3.f768g;
            ArrayList arrayList3 = arrayList2;
            arrayList.add(new q(c0043b, rVar.f700b, rVar.f701c, i6, i7, f4, fB));
            if (a3.f765d || (i7 == this.f678b && i5 != p067r2.m.t((ArrayList) this.f677a.f687d))) {
                z4 = true;
                f4 = fB;
                i6 = i7;
                break;
            } else {
                i5++;
                f4 = fB;
                i6 = i7;
                arrayList2 = arrayList3;
            }
        }
        this.f681e = f4;
        this.f682f = i6;
        this.f679c = z4;
        this.f684h = arrayList;
        this.f680d = P0.a.h(j4);
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            q qVar = (q) arrayList.get(i8);
            ?? r7 = qVar.f692a.f641f;
            ArrayList arrayList5 = new ArrayList(r7.size());
            int size3 = r7.size();
            for (int i9 = 0; i9 < size3; i9++) {
                p005b0.d dVar2 = (p005b0.d) r7.get(i9);
                arrayList5.add(dVar2 != null ? dVar2.h(p000a.a.P(0.0f, qVar.f697f)) : null);
            }
            p067r2.r.B(arrayList5, arrayList4);
        }
        if (arrayList4.size() < ((List) this.f677a.f689f).size()) {
            int size4 = ((List) this.f677a.f689f).size() - arrayList4.size();
            ArrayList arrayList6 = new ArrayList(size4);
            for (int i10 = 0; i10 < size4; i10++) {
                arrayList6.add(null);
            }
            arrayList4 = p067r2.l.Q(arrayList4, arrayList6);
        }
        this.f683g = arrayList4;
    }

    public static void g(n nVar, p009c0.r rVar, long j4, O o4, O0.h hVar, p015e0.c cVar) {
        rVar.n();
        ArrayList arrayList = nVar.f684h;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            q qVar = (q) arrayList.get(i4);
            qVar.f692a.f(rVar, j4, o4, hVar, cVar, 3);
            rVar.j(0.0f, qVar.f692a.b());
        }
        rVar.l();
    }

    public static void h(n nVar, p009c0.r rVar, AbstractC0514p abstractC0514p, float f4, O o4, O0.h hVar, p015e0.c cVar) {
        rVar.n();
        ArrayList arrayList = nVar.f684h;
        if (arrayList.size() <= 1 || (abstractC0514p instanceof S)) {
            L0.k.a(nVar, rVar, abstractC0514p, f4, o4, hVar, cVar, 3);
        } else if (abstractC0514p instanceof N) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i4 = 0; i4 < size; i4++) {
                q qVar = (q) arrayList.get(i4);
                fB += qVar.f692a.b();
                fMax = Math.max(fMax, qVar.f692a.d());
            }
            Shader shaderM = ((N) abstractC0514p).M(p3.d.m(fMax, fB));
            Matrix matrix = new Matrix();
            shaderM.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                q qVar2 = (q) arrayList.get(i5);
                qVar2.f692a.g(rVar, new C0515q(shaderM), f4, o4, hVar, cVar, 3);
                C0043b c0043b = qVar2.f692a;
                rVar.j(0.0f, c0043b.b());
                matrix.setTranslate(0.0f, -c0043b.b());
                shaderM.setLocalMatrix(matrix);
            }
        }
        rVar.l();
    }

    public final void a(long j4, float[] fArr) {
        i(I.e(j4));
        j(I.d(j4));
        E2.u uVar = new E2.u();
        uVar.f879d = 0;
        p000a.a.k0(this.f684h, j4, new m(j4, fArr, uVar, new E2.t()));
    }

    public final float b(int i4) {
        k(i4);
        ArrayList arrayList = this.f684h;
        q qVar = (q) arrayList.get(p000a.a.i0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        return c0043b.f639d.e(i4 - qVar.f695d) + qVar.f697f;
    }

    public final int c(float f4) {
        ArrayList arrayList = this.f684h;
        q qVar = (q) arrayList.get(p000a.a.j0(arrayList, f4));
        int i4 = qVar.f694c - qVar.f693b;
        int i5 = qVar.f695d;
        if (i4 == 0) {
            return i5;
        }
        float f5 = f4 - qVar.f697f;
        E0.A a3 = qVar.f692a.f639d;
        return i5 + a3.f767f.getLineForVertical(((int) f5) - a3.f769h);
    }

    public final float d(int i4) {
        k(i4);
        ArrayList arrayList = this.f684h;
        q qVar = (q) arrayList.get(p000a.a.i0(i4, arrayList));
        C0043b c0043b = qVar.f692a;
        return c0043b.f639d.g(i4 - qVar.f695d) + qVar.f697f;
    }

    public final int e(long j4) {
        ArrayList arrayList = this.f684h;
        q qVar = (q) arrayList.get(p000a.a.j0(arrayList, p005b0.c.e(j4)));
        int i4 = qVar.f694c;
        int i5 = qVar.f693b;
        if (i4 - i5 == 0) {
            return i5;
        }
        long jP = p000a.a.P(p005b0.c.d(j4), p005b0.c.e(j4) - qVar.f697f);
        C0043b c0043b = qVar.f692a;
        int iE = (int) p005b0.c.e(jP);
        E0.A a3 = c0043b.f639d;
        int i6 = iE - a3.f769h;
        Layout layout = a3.f767f;
        int lineForVertical = layout.getLineForVertical(i6);
        return i5 + layout.getOffsetForHorizontal(lineForVertical, (a3.b(lineForVertical) * (-1)) + p005b0.c.d(jP));
    }

    public final long f(p005b0.d dVar, int i4, C.r rVar) {
        long jA;
        long j4;
        ArrayList arrayList = this.f684h;
        int iJ0 = p000a.a.j0(arrayList, dVar.f7063b);
        float f4 = ((q) arrayList.get(iJ0)).f698g;
        float f5 = dVar.f7065d;
        if (f4 >= f5 || iJ0 == p067r2.m.t(arrayList)) {
            q qVar = (q) arrayList.get(iJ0);
            return qVar.a(qVar.f692a.c(dVar.h(p000a.a.P(0.0f, -qVar.f697f)), i4, rVar), true);
        }
        int iJ1 = p000a.a.j0(arrayList, f5);
        long jA2 = I.f625b;
        while (true) {
            jA = I.f625b;
            if (!I.a(jA2, jA) || iJ0 > iJ1) {
                break;
            }
            q qVar2 = (q) arrayList.get(iJ0);
            jA2 = qVar2.a(qVar2.f692a.c(dVar.h(p000a.a.P(0.0f, -qVar2.f697f)), i4, rVar), true);
            iJ0++;
        }
        if (I.a(jA2, jA)) {
            return jA;
        }
        while (true) {
            j4 = I.f625b;
            if (!I.a(jA, j4) || iJ0 > iJ1) {
                break;
            }
            q qVar3 = (q) arrayList.get(iJ1);
            jA = qVar3.a(qVar3.f692a.c(dVar.h(p000a.a.P(0.0f, -qVar3.f697f)), i4, rVar), true);
            iJ1--;
        }
        return I.a(jA, j4) ? jA2 : p046m0.d.p((int) (jA2 >> 32), (int) (4294967295L & jA));
    }

    public final void i(int i4) {
        p pVar = this.f677a;
        if (i4 < 0 || i4 >= ((C0048g) pVar.f688e).f655a.length()) {
            StringBuilder sbP = B.j.p("offset(", ") is out of bounds [0, ", i4);
            sbP.append(((C0048g) pVar.f688e).f655a.length());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    public final void j(int i4) {
        p pVar = this.f677a;
        if (i4 < 0 || i4 > ((C0048g) pVar.f688e).f655a.length()) {
            StringBuilder sbP = B.j.p("offset(", ") is out of bounds [0, ", i4);
            sbP.append(((C0048g) pVar.f688e).f655a.length());
            sbP.append(']');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    public final void k(int i4) {
        int i5 = this.f682f;
        if (i4 < 0 || i4 >= i5) {
            throw new IllegalArgumentException(("lineIndex(" + i4 + ") is out of bounds [0, " + i5 + ')').toString());
        }
    }
}
