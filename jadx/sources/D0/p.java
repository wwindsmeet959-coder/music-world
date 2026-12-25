package D0;

import D0.p;
import I0.InterfaceC0094k;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.TextUtils;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import java.io.File;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class p implements s, p064q2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f691h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public p(C0048g c0048g, J j4, List list, P0.b bVar, InterfaceC0094k interfaceC0094k) {
        t tVar;
        String strSubstring;
        int i4;
        int i5;
        C0048g c0048g2 = c0048g;
        this.f688e = c0048g2;
        this.f689f = list;
        p064q2.g gVar = p064q2.g.f10126e;
        this.f690g = p064q2.a.c(gVar, new o(this, 1));
        this.f691h = p064q2.a.c(gVar, new o(this, 0));
        C0048g c0048g3 = AbstractC0049h.f659a;
        int length = c0048g2.f655a.length();
        List list2 = c0048g2.f657c;
        list2 = list2 == null ? p067r2.t.f10570d : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            tVar = j4.f630b;
            if (i6 >= size) {
                break;
            }
            C0046e c0046e = (C0046e) list2.get(i6);
            t tVar2 = (t) c0046e.f651a;
            int i8 = c0046e.f652b;
            if (i8 != i7) {
                arrayList.add(new C0046e(tVar, i7, i8));
            }
            t tVarA = tVar.a(tVar2);
            int i9 = c0046e.f653c;
            arrayList.add(new C0046e(tVarA, i8, i9));
            i6++;
            i7 = i9;
        }
        if (i7 != length) {
            arrayList.add(new C0046e(tVar, i7, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C0046e(tVar, 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            C0046e c0046e2 = (C0046e) arrayList.get(i10);
            int i11 = c0046e2.f652b;
            int i12 = c0046e2.f653c;
            if (i11 != i12) {
                strSubstring = c0048g2.f655a.substring(i11, i12);
                E2.l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            } else {
                strSubstring = "";
            }
            C0048g c0048g4 = new C0048g(strSubstring, AbstractC0049h.b(c0048g2, i11, i12), null, null);
            t tVar3 = (t) c0046e2.f651a;
            if (O0.i.a(tVar3.f703b, Integer.MIN_VALUE)) {
                tVar3 = new t(tVar3.f702a, tVar.f703b, tVar3.f704c, tVar3.f705d, tVar3.f706e, tVar3.f707f, tVar3.f708g, tVar3.f709h, tVar3.f710i);
            }
            J j5 = new J(j4.f629a, tVar.a(tVar3));
            List listB = c0048g4.b();
            List list3 = (List) this.f689f;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            int i13 = 0;
            while (true) {
                i4 = c0046e2.f652b;
                if (i13 >= size3) {
                    break;
                }
                Object obj = list3.get(i13);
                C0046e c0046e3 = (C0046e) obj;
                if (AbstractC0049h.c(i4, i12, c0046e3.f652b, c0046e3.f653c)) {
                    arrayList3.add(obj);
                }
                i13++;
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = arrayList3.size();
            for (int i14 = 0; i14 < size4; i14++) {
                C0046e c0046e4 = (C0046e) arrayList3.get(i14);
                int i15 = c0046e4.f652b;
                if (i4 > i15 || (i5 = c0046e4.f653c) > i12) {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
                arrayList4.add(new C0046e(c0046e4.f651a, i15 - i4, i5 - i4));
            }
            r rVar = new r(new L0.d(strSubstring, j5, listB, arrayList4, interfaceC0094k, bVar), i4, i12);
            arrayList2 = arrayList2;
            arrayList2.add(rVar);
            i10++;
            arrayList = arrayList;
            size2 = size2;
            c0048g2 = c0048g;
        }
        this.f687d = arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q2.f] */
    @Override // D0.s
    public float a() {
        return ((Number) this.f690g.getValue()).floatValue();
    }

    @Override // D0.s
    public boolean b() {
        ArrayList arrayList = (ArrayList) this.f687d;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((r) arrayList.get(i4)).f699a.b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q2.f] */
    @Override // D0.s
    public float c() {
        return ((Number) this.f691h.getValue()).floatValue();
    }

    public void d(J1.f fVar, Class cls) {
        ((ArrayList) this.f690g).add(new p064q2.i(fVar, cls));
    }

    public void e(M1.a aVar, Class cls) {
        ((ArrayList) this.f688e).add(new p064q2.i(aVar, cls));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public Bidi f(int i4) {
        Bidi bidi;
        boolean[] zArr = (boolean[]) this.f690g;
        boolean z3 = zArr[i4];
        ArrayList arrayList = (ArrayList) this.f689f;
        if (z3) {
            return (Bidi) arrayList.get(i4);
        }
        ArrayList arrayList2 = (ArrayList) this.f687d;
        int iIntValue = i4 == 0 ? 0 : ((Number) arrayList2.get(i4 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList2.get(i4)).intValue();
        int i5 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f691h;
        if (cArr == null || cArr.length < i5) {
            cArr = new char[i5];
        }
        char[] cArr2 = cArr;
        Layout layout = (Layout) this.f688e;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i5)) {
            bidi = new Bidi(cArr2, 0, null, 0, i5, layout.getParagraphDirection(layout.getLineForOffset(m(i4))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList.set(i4, bidi);
        zArr[i4] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f691h;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f691h = cArr2;
        return bidi;
    }

    public F1.l g() {
        P1.c cVar = (P1.c) this.f689f;
        p064q2.n nVarD = (p064q2.n) this.f690g;
        if (nVarD == null) {
            final int i4 = 0;
            nVarD = p064q2.a.d(new D2.a(this) { // from class: F1.d

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p f1015e;

                {
                    this.f1015e = this;
                }

                @Override // D2.a
                public final Object a() {
                    I1.k kVarA;
                    switch (i4) {
                        case 0:
                            return new N1.a((Context) this.f1015e.f688e).a();
                        default:
                            p pVar = this.f1015e;
                            S1.j jVar = S1.j.f3174a;
                            Context context = (Context) pVar.f688e;
                            synchronized (jVar) {
                                try {
                                    kVarA = S1.j.f3175b;
                                    if (kVarA == null) {
                                        I1.a aVar = new I1.a();
                                        Bitmap.Config config = S1.e.f3160a;
                                        File cacheDir = context.getCacheDir();
                                        if (cacheDir == null) {
                                            throw new IllegalStateException("cacheDir == null");
                                        }
                                        cacheDir.mkdirs();
                                        File fileG0 = B2.c.g0(cacheDir);
                                        String str = z.f11529e;
                                        aVar.f1778a = p078u1.c.i(fileG0);
                                        kVarA = aVar.a();
                                        S1.j.f3175b = kVarA;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return kVarA;
                    }
                }
            });
        }
        p064q2.n nVar = nVarD;
        p064q2.n nVarD2 = (p064q2.n) this.f691h;
        if (nVarD2 == null) {
            final int i5 = 1;
            nVarD2 = p064q2.a.d(new D2.a(this) { // from class: F1.d

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p f1015e;

                {
                    this.f1015e = this;
                }

                @Override // D2.a
                public final Object a() {
                    I1.k kVarA;
                    switch (i5) {
                        case 0:
                            return new N1.a((Context) this.f1015e.f688e).a();
                        default:
                            p pVar = this.f1015e;
                            S1.j jVar = S1.j.f3174a;
                            Context context = (Context) pVar.f688e;
                            synchronized (jVar) {
                                try {
                                    kVarA = S1.j.f3175b;
                                    if (kVarA == null) {
                                        I1.a aVar = new I1.a();
                                        Bitmap.Config config = S1.e.f3160a;
                                        File cacheDir = context.getCacheDir();
                                        if (cacheDir == null) {
                                            throw new IllegalStateException("cacheDir == null");
                                        }
                                        cacheDir.mkdirs();
                                        File fileG0 = B2.c.g0(cacheDir);
                                        String str = z.f11529e;
                                        aVar.f1778a = p078u1.c.i(fileG0);
                                        kVarA = aVar.a();
                                        S1.j.f3175b = kVarA;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return kVarA;
                    }
                }
            });
        }
        p064q2.n nVar2 = nVarD2;
        p064q2.n nVarD3 = p064q2.a.d(new F1.e(0));
        p067r2.t tVar = p067r2.t.f10570d;
        return new F1.l((Context) this.f688e, cVar, nVar, nVar2, nVarD3, new F1.b(tVar, tVar, tVar, tVar, tVar), (S1.i) this.f687d);
    }

    @Override // p064q2.f
    public Object getValue() {
        T t4 = (T) this.f687d;
        if (t4 != null) {
            return t4;
        }
        P1.n nVarD = ((T1.q) this.f689f).f3399f.d();
        V v4 = (V) ((T1.q) this.f690g).a();
        p066r1.d dVarC = ((T1.q) this.f691h).f3399f.c();
        E2.l.e("factory", v4);
        T tA = new X(nVarD, v4, dVarC).a((E2.f) this.f688e);
        this.f687d = tA;
        return tA;
    }

    public h3.u h() {
        Map mapUnmodifiableMap;
        h3.o oVar = (h3.o) this.f688e;
        if (oVar == null) {
            throw new IllegalStateException("url == null");
        }
        String str = (String) this.f689f;
        h3.m mVarE = ((E2.z) this.f690g).e();
        F0.f fVar = (F0.f) this.f691h;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f687d;
        byte[] bArr = i3.b.f8574a;
        E2.l.e("<this>", linkedHashMap);
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = p067r2.u.f10571d;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            E2.l.d("{\n    Collections.unmodi…(LinkedHashMap(this))\n  }", mapUnmodifiableMap);
        }
        return new h3.u(oVar, str, mVarE, fVar, mapUnmodifiableMap);
    }

    public void i(h3.c cVar) {
        E2.l.e("cacheControl", cVar);
        String string = cVar.toString();
        if (string.length() == 0) {
            ((E2.z) this.f690g).p("Cache-Control");
        } else {
            n("Cache-Control", string);
        }
    }

    public float j(int i4, boolean z3) {
        Layout layout = (Layout) this.f688e;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i4));
        if (i4 > lineEnd) {
            i4 = lineEnd;
        }
        return z3 ? layout.getPrimaryHorizontal(i4) : layout.getSecondaryHorizontal(i4);
    }

    public float k(boolean z3, int i4, boolean z4) {
        int iO = i4;
        if (!z4) {
            return j(iO, z3);
        }
        Layout layout = (Layout) this.f688e;
        int iC = E0.v.c(layout, iO, z4);
        int lineStart = layout.getLineStart(iC);
        int lineEnd = layout.getLineEnd(iC);
        if (iO != lineStart && iO != lineEnd) {
            return j(iO, z3);
        }
        if (iO == 0 || iO == layout.getText().length()) {
            return j(iO, z3);
        }
        int iL = l(iO, z4);
        boolean z5 = layout.getParagraphDirection(layout.getLineForOffset(m(iL))) == -1;
        int iO2 = o(lineEnd, lineStart);
        int iM = m(iL);
        int i5 = lineStart - iM;
        int i6 = iO2 - iM;
        Bidi bidiF = f(iL);
        Bidi bidiCreateLineBidi = bidiF != null ? bidiF.createLineBidi(i5, i6) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z3 || z5 == zIsRtlCharAt) {
                z5 = !z5;
            }
            return iO == lineStart ? z5 : !z5 ? layout.getLineLeft(iC) : layout.getLineRight(iC);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        E0.m[] mVarArr = new E0.m[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            mVarArr[i7] = new E0.m(bidiCreateLineBidi.getRunStart(i7) + lineStart, bidiCreateLineBidi.getRunLimit(i7) + lineStart, bidiCreateLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) bidiCreateLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, mVarArr, 0, runCount);
        if (iO == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i9 = -1;
                    break;
                }
                if (mVarArr[i9].f792a == iO) {
                    break;
                }
                i9++;
            }
            boolean z6 = (z3 || z5 == mVarArr[i9].f794c) ? !z5 : z5;
            if (i9 == 0 && z6) {
                return layout.getLineLeft(iC);
            }
            if (i9 != runCount - 1 || z6) {
                return z6 ? layout.getPrimaryHorizontal(mVarArr[i9 - 1].f792a) : layout.getPrimaryHorizontal(mVarArr[i9 + 1].f792a);
            }
            return layout.getLineRight(iC);
        }
        if (iO > iO2) {
            iO = o(iO, lineStart);
        }
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i10 = -1;
                break;
            }
            if (mVarArr[i10].f793b == iO) {
                break;
            }
            i10++;
        }
        boolean z7 = (z3 || z5 == mVarArr[i10].f794c) ? z5 : !z5;
        if (i10 == 0 && z7) {
            return layout.getLineLeft(iC);
        }
        if (i10 != runCount - 1 || z7) {
            return z7 ? layout.getPrimaryHorizontal(mVarArr[i10 - 1].f793b) : layout.getPrimaryHorizontal(mVarArr[i10 + 1].f793b);
        }
        return layout.getLineRight(iC);
    }

    public int l(int i4, boolean z3) {
        ArrayList arrayList = (ArrayList) this.f687d;
        int iS = p067r2.m.s(arrayList, Integer.valueOf(i4));
        int i5 = iS < 0 ? -(iS + 1) : iS + 1;
        if (z3 && i5 > 0) {
            int i6 = i5 - 1;
            if (i4 == ((Number) arrayList.get(i6)).intValue()) {
                return i6;
            }
        }
        return i5;
    }

    public int m(int i4) {
        if (i4 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f687d).get(i4 - 1)).intValue();
    }

    public void n(String str, String str2) {
        E2.l.e("value", str2);
        E2.z zVar = (E2.z) this.f690g;
        zVar.getClass();
        p016e1.f.g(str);
        p016e1.f.h(str2, str);
        zVar.p(str);
        zVar.a(str, str2);
    }

    public int o(int i4, int i5) {
        while (i4 > i5) {
            char cCharAt = ((Layout) this.f688e).getText().charAt(i4 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((E2.l.f(cCharAt, 8192) < 0 || E2.l.f(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                break;
            }
            i4--;
        }
        return i4;
    }

    public void p(String str, F0.f fVar) {
        E2.l.e("method", str);
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (fVar == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                throw new IllegalArgumentException(B.j.k("method ", str, " must have a request body.").toString());
            }
        } else if (!p067r2.x.p(str)) {
            throw new IllegalArgumentException(B.j.k("method ", str, " must not have a request body.").toString());
        }
        this.f689f = str;
        this.f691h = fVar;
    }

    public void q(String str) {
        E2.l.e("url", str);
        if (N2.v.s0(str, true, "ws:")) {
            String strSubstring = str.substring(3);
            E2.l.d("this as java.lang.String).substring(startIndex)", strSubstring);
            str = "http:".concat(strSubstring);
        } else if (N2.v.s0(str, true, "wss:")) {
            String strSubstring2 = str.substring(4);
            E2.l.d("this as java.lang.String).substring(startIndex)", strSubstring2);
            str = "https:".concat(strSubstring2);
        }
        E2.l.e("<this>", str);
        h3.n nVar = new h3.n();
        nVar.c(null, str);
        this.f688e = nVar.a();
    }

    public p(Context context) {
        this.f688e = context.getApplicationContext();
        this.f689f = S1.d.f3159a;
        this.f690g = null;
        this.f691h = null;
        this.f687d = new S1.i(true, true, true, 4, H1.j.f1476d);
    }

    public p() {
        this.f687d = new LinkedHashMap();
        this.f689f = "GET";
        this.f690g = new E2.z(2, false);
    }
}
