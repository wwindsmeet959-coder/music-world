package I0;

import J.AbstractC0099b;
import J.C0103d;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import androidx.lifecycle.C0427v;
import androidx.lifecycle.N;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p028h1.C0603m;
import p077u0.AbstractC0807f;
import p081v0.C0897t;

/* JADX INFO: renamed from: I0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0091h implements O1.e, p036j2.a, p036j2.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1746g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0091h(Object obj, Object obj2, Object obj3, int i4) {
        this.f1743d = i4;
        this.f1744e = obj;
        this.f1745f = obj2;
        this.f1746g = obj3;
    }

    public static final void a(C0091h c0091h, Network network, boolean z3) {
        boolean z4;
        boolean z5 = false;
        for (Network network2 : ((ConnectivityManager) c0091h.f1744e).getAllNetworks()) {
            if (E2.l.a(network2, network)) {
                z4 = z3;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) c0091h.f1744e).getNetworkCapabilities(network2);
                z4 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z4) {
                z5 = true;
                break;
            }
        }
        S1.k kVar = (S1.k) c0091h.f1745f;
        synchronized (kVar) {
            try {
                if (((F1.l) kVar.f3176d.get()) != null) {
                    kVar.f3180h = z5;
                } else {
                    kVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A() {
        S.l lVar = (S.l) this.f1744e;
        LinkedHashMap linkedHashMap = lVar.f3080c;
        String str = (String) this.f1745f;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((A.z) this.f1746g);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        lVar.f3080c.put(str, list);
    }

    public void B() {
        ArrayList arrayList = (ArrayList) this.f1745f;
        if (arrayList.isEmpty()) {
            C0103d.Y("empty stack");
            throw null;
        }
        this.f1746g = arrayList.remove(arrayList.size() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    public void b(long j4, List list, boolean z3) {
        long[] jArr;
        boolean z4;
        long[] jArr2;
        boolean z5;
        int i4;
        p054o0.g gVar;
        Object objB;
        p041l.y yVar;
        Object obj;
        p054o0.h hVar = (p054o0.h) this.f1745f;
        p041l.u uVar = (p041l.u) this.f1746g;
        int i5 = 0;
        uVar.f8793e = 0;
        long[] jArr3 = uVar.f8789a;
        char c4 = 7;
        if (jArr3 != p041l.G.f8722a) {
            p067r2.k.G(jArr3);
            long[] jArr4 = uVar.f8789a;
            int i6 = uVar.f8792d;
            int i7 = i6 >> 3;
            long j5 = 255 << ((i6 & 7) << 3);
            jArr4[i7] = (jArr4[i7] & (~j5)) | j5;
        }
        p067r2.k.F(uVar.f8791c, 0, uVar.f8792d);
        uVar.f8794f = p041l.G.c(uVar.f8792d) - uVar.f8793e;
        int size = list.size();
        boolean z6 = true;
        p054o0.h hVar2 = hVar;
        int i8 = 0;
        boolean z7 = true;
        while (i8 < size) {
            V.p pVar = (V.p) list.get(i8);
            if (z7) {
                L.d dVar = hVar2.f9469a;
                int i9 = dVar.f2478f;
                if (i9 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = dVar.f2476d;
                int i10 = i5;
                while (true) {
                    obj = objArr[i10];
                    if (E2.l.a(((p054o0.g) obj).f9461b, pVar)) {
                        break;
                    }
                    int i11 = i10 + 1;
                    if (i11 >= i9) {
                        obj = null;
                        break;
                    }
                    i10 = i11;
                }
                gVar = (p054o0.g) obj;
                if (gVar != null) {
                    gVar.f9467h = true;
                    gVar.f9462c.c(j4);
                    Object objB2 = uVar.b(j4);
                    p041l.y yVar2 = objB2;
                    if (objB2 == null) {
                        p041l.y yVar3 = new p041l.y();
                        uVar.d(j4, yVar3);
                        yVar2 = yVar3;
                    }
                    yVar2.a(gVar);
                } else {
                    z7 = false;
                    gVar = new p054o0.g(pVar);
                    gVar.f9462c.c(j4);
                    objB = uVar.b(j4);
                    yVar = objB;
                    if (objB == null) {
                        p041l.y yVar4 = new p041l.y();
                        uVar.d(j4, yVar4);
                        yVar = yVar4;
                    }
                    yVar.a(gVar);
                    hVar2.f9469a.c(gVar);
                }
            } else {
                gVar = new p054o0.g(pVar);
                gVar.f9462c.c(j4);
                objB = uVar.b(j4);
                yVar = objB;
                if (objB == null) {
                    p041l.y yVar5 = new p041l.y();
                    uVar.d(j4, yVar5);
                    yVar = yVar5;
                }
                yVar.a(gVar);
                hVar2.f9469a.c(gVar);
            }
            hVar2 = gVar;
            i8++;
            i5 = 0;
        }
        if (!z3) {
            return;
        }
        long[] jArr5 = uVar.f8790b;
        Object[] objArr2 = uVar.f8791c;
        long[] jArr6 = uVar.f8789a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j6 = jArr6[i12];
            if ((((~j6) << c4) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                int i15 = 0;
                while (i15 < i14) {
                    if ((j6 & 255) < 128) {
                        int i16 = (i12 << 3) + i15;
                        long j7 = jArr5[i16];
                        p041l.y yVar6 = (p041l.y) objArr2[i16];
                        L.d dVar2 = hVar.f9469a;
                        int i17 = dVar2.f2478f;
                        if (i17 > 0) {
                            Object[] objArr3 = dVar2.f2476d;
                            int i18 = 0;
                            while (true) {
                                ((p054o0.g) objArr3[i18]).i(j7, yVar6);
                                jArr2 = jArr5;
                                z5 = true;
                                int i19 = i18 + 1;
                                if (i19 >= i17) {
                                    break;
                                }
                                i18 = i19;
                                jArr5 = jArr2;
                            }
                        } else {
                            jArr2 = jArr5;
                            z5 = true;
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr5;
                        z5 = z6;
                        i4 = i13;
                    }
                    j6 >>= i4;
                    i15++;
                    z6 = z5;
                    i13 = i4;
                    jArr5 = jArr2;
                }
                jArr = jArr5;
                z4 = z6;
                if (i14 != i13) {
                    return;
                }
            } else {
                jArr = jArr5;
                z4 = z6;
            }
            if (i12 == length) {
                return;
            }
            i12++;
            z6 = z4;
            jArr5 = jArr;
            c4 = 7;
        }
    }

    public void c() {
        ((ArrayList) this.f1745f).clear();
        this.f1746g = (p077u0.D) this.f1744e;
        ((p077u0.D) this.f1744e).L();
    }

    public boolean d(A.A a3, boolean z3) {
        boolean z4;
        boolean z5;
        p054o0.h hVar = (p054o0.h) this.f1745f;
        if (!hVar.a((p041l.n) a3.f1e, (p069s0.r) this.f1744e, a3, z3)) {
            return false;
        }
        L.d dVar = hVar.f9469a;
        int i4 = dVar.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVar.f2476d;
            int i5 = 0;
            z4 = false;
            do {
                z4 = ((p054o0.g) objArr[i5]).h(a3, z3) || z4;
                i5++;
            } while (i5 < i4);
        } else {
            z4 = false;
        }
        int i6 = dVar.f2478f;
        if (i6 > 0) {
            Object[] objArr2 = dVar.f2476d;
            int i7 = 0;
            z5 = false;
            do {
                z5 = ((p054o0.g) objArr2[i7]).g(a3) || z5;
                i7++;
            } while (i7 < i6);
        } else {
            z5 = false;
        }
        hVar.c(a3);
        return z5 || z4;
    }

    @Override // O1.e
    public boolean e() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f1744e;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object f(long j4, long j5, w2.c cVar) {
        p050n0.a aVar;
        long j6;
        if (cVar instanceof p050n0.a) {
            aVar = (p050n0.a) cVar;
            int i4 = aVar.f9115f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aVar.f9115f = i4 - Integer.MIN_VALUE;
            } else {
                aVar = new p050n0.a(this, cVar);
            }
        } else {
            aVar = new p050n0.a(this, cVar);
        }
        p050n0.a aVar2 = aVar;
        Object objJ0 = aVar2.f9113d;
        p083v2.a aVar3 = p083v2.a.f12117d;
        int i5 = aVar2.f9115f;
        if (i5 == 0) {
            p064q2.a.e(objJ0);
            p050n0.e eVar = (p050n0.e) this.f1744e;
            p050n0.e eVar2 = null;
            if (eVar != null && eVar.f3701p) {
                eVar2 = (p050n0.e) AbstractC0807f.k(eVar);
            }
            if (eVar2 != null) {
                aVar2.f9115f = 1;
                objJ0 = eVar2.J0(j4, j5, aVar2);
                if (objJ0 == aVar3) {
                    return aVar3;
                }
            } else {
                j6 = 0;
            }
            return new P0.o(j6);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p064q2.a.e(objJ0);
        j6 = ((P0.o) objJ0).f2779a;
        return new P0.o(j6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(long j4, w2.c cVar) {
        p050n0.b bVar;
        long j5;
        if (cVar instanceof p050n0.b) {
            bVar = (p050n0.b) cVar;
            int i4 = bVar.f9118f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f9118f = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new p050n0.b(this, cVar);
            }
        } else {
            bVar = new p050n0.b(this, cVar);
        }
        Object objL0 = bVar.f9116d;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = bVar.f9118f;
        if (i5 == 0) {
            p064q2.a.e(objL0);
            p050n0.e eVar = (p050n0.e) this.f1744e;
            p050n0.e eVar2 = null;
            if (eVar != null && eVar.f3701p) {
                eVar2 = (p050n0.e) AbstractC0807f.k(eVar);
            }
            if (eVar2 != null) {
                bVar.f9118f = 1;
                objL0 = eVar2.L0(j4, bVar);
                if (objL0 == aVar) {
                    return aVar;
                }
            } else {
                j5 = 0;
            }
            return new P0.o(j5);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p064q2.a.e(objL0);
        j5 = ((P0.o) objL0).f2779a;
        return new P0.o(j5);
    }

    public void h(Object obj) {
        ((ArrayList) this.f1745f).add(this.f1746g);
        this.f1746g = obj;
    }

    public Object i() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0099b.f1986a) {
            return this.f1746g;
        }
        R.e eVar = (R.e) ((AtomicReference) this.f1744e).get();
        int iA = eVar.a(id);
        if (iA >= 0) {
            return eVar.f3028c[iA];
        }
        return null;
    }

    public p009c0.r j() {
        return ((p015e0.b) this.f1746g).f7679d.f7677c;
    }

    public Object k() {
        return this.f1746g;
    }

    public P0.b l() {
        return ((p015e0.b) this.f1746g).f7679d.f7675a;
    }

    public p019f0.b m() {
        return (p019f0.b) this.f1745f;
    }

    public P0.k n() {
        return ((p015e0.b) this.f1746g).f7679d.f7676b;
    }

    public long o() {
        return ((p015e0.b) this.f1746g).f7679d.f7678d;
    }

    public T p(E2.f fVar, String str) {
        boolean zIsInstance;
        T tA;
        E2.l.e("key", str);
        LinkedHashMap linkedHashMap = ((P1.n) this.f1744e).f2874a;
        T t4 = (T) linkedHashMap.get(str);
        Class clsL = fVar.f870a;
        E2.l.e("jClass", clsL);
        Map map = E2.f.f867b;
        E2.l.c("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>", map);
        Integer num = (Integer) map.get(clsL);
        if (num != null) {
            zIsInstance = E2.A.e(num.intValue(), t4);
        } else {
            if (clsL.isPrimitive()) {
                clsL = E1.b.L(E2.x.a(clsL));
            }
            zIsInstance = clsL.isInstance(t4);
        }
        V v4 = (V) this.f1745f;
        if (zIsInstance) {
            if (v4 instanceof Q) {
                Q q4 = (Q) v4;
                E2.l.b(t4);
                C0427v c0427v = q4.f6220d;
                if (c0427v != null) {
                    p088x1.e eVar = q4.f6221e;
                    E2.l.b(eVar);
                    N.b(t4, eVar, c0427v);
                }
            }
            E2.l.c("null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel", t4);
            return t4;
        }
        p066r1.d dVar = new p066r1.d((p066r1.c) this.f1746g);
        dVar.f10550a.put(p070s1.c.f10702d, str);
        try {
            try {
                tA = v4.b(fVar, dVar);
            } catch (AbstractMethodError unused) {
                tA = v4.c(E1.b.K(fVar), dVar);
            }
        } catch (AbstractMethodError unused2) {
            tA = v4.a(E1.b.K(fVar));
        }
        E2.l.e("viewModel", tA);
        T t5 = (T) linkedHashMap.put(str, tA);
        if (t5 != null) {
            t5.c();
        }
        return tA;
    }

    public boolean q(CharSequence charSequence, int i4, int i5, p047m1.q qVar) {
        if ((qVar.f8997c & 3) == 0) {
            p047m1.c cVar = (p047m1.c) this.f1746g;
            p051n1.a aVarC = qVar.c();
            int iA = aVarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarC.f9136g).getShort(iA + aVarC.f9133d);
            }
            cVar.getClass();
            ThreadLocal threadLocal = p047m1.c.f8954b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i4 < i5) {
                sb.append(charSequence.charAt(i4));
                i4++;
            }
            TextPaint textPaint = cVar.f8955a;
            String string = sb.toString();
            int i6 = X0.d.f5239a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i7 = qVar.f8997c & 4;
            qVar.f8997c = zHasGlyph ? i7 | 2 : i7 | 1;
        }
        return (qVar.f8997c & 3) == 2;
    }

    public boolean r() {
        C0091h c0091h;
        return ((M) this.f1744e).getValue() != this.f1746g || ((c0091h = (C0091h) this.f1745f) != null && c0091h.r());
    }

    public void s() {
        C0897t c0897t = ((p077u0.D) this.f1744e).f11135l;
        if (c0897t != null) {
            c0897t.w();
        }
    }

    @Override // O1.e
    public void shutdown() {
        ((ConnectivityManager) this.f1744e).unregisterNetworkCallback((O1.f) this.f1746g);
    }

    public Object t(CharSequence charSequence, int i4, int i5, int i6, boolean z3, p047m1.l lVar) {
        int i7;
        char c4;
        H0.b bVar = new H0.b((p047m1.p) ((C0603m) this.f1745f).f8135f);
        int iCodePointAt = Character.codePointAt(charSequence, i4);
        boolean zK = true;
        int i8 = 0;
        int iCharCount = i4;
        loop0: while (true) {
            i7 = iCharCount;
            while (true) {
                if (iCharCount < i5 && i8 < i6 && zK) {
                    SparseArray sparseArray = ((p047m1.p) bVar.f1447f).f8992a;
                    p047m1.p pVar = sparseArray == null ? null : (p047m1.p) sparseArray.get(iCodePointAt);
                    if (bVar.f1443b == 2) {
                        if (pVar != null) {
                            bVar.f1447f = pVar;
                            bVar.f1445d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                bVar.d();
                            } else if (iCodePointAt != 65039) {
                                p047m1.p pVar2 = (p047m1.p) bVar.f1447f;
                                if (pVar2.f8993b != null) {
                                    if (bVar.f1445d != 1) {
                                        bVar.f1448g = pVar2;
                                        bVar.d();
                                    } else if (bVar.e()) {
                                        bVar.f1448g = (p047m1.p) bVar.f1447f;
                                        bVar.d();
                                    } else {
                                        bVar.d();
                                    }
                                    c4 = 3;
                                } else {
                                    bVar.d();
                                }
                            }
                            c4 = 1;
                        }
                        c4 = 2;
                    } else if (pVar == null) {
                        bVar.d();
                        c4 = 1;
                    } else {
                        bVar.f1443b = 2;
                        bVar.f1447f = pVar;
                        bVar.f1445d = 1;
                        c4 = 2;
                    }
                    bVar.f1444c = iCodePointAt;
                    if (c4 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i7)) + i7;
                        if (iCharCount >= i5) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c4 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i5) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c4 == 3) {
                        if (!z3 && q(charSequence, i7, iCharCount, ((p047m1.p) bVar.f1448g).f8993b)) {
                            break;
                        }
                        zK = lVar.k(charSequence, i7, iCharCount, ((p047m1.p) bVar.f1448g).f8993b);
                        i8++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (bVar.f1443b == 2 && ((p047m1.p) bVar.f1447f).f8993b != null && ((bVar.f1445d > 1 || bVar.e()) && i8 < i6 && zK && (z3 || !q(charSequence, i7, iCharCount, ((p047m1.p) bVar.f1447f).f8993b)))) {
            lVar.k(charSequence, i7, iCharCount, ((p047m1.p) bVar.f1447f).f8993b);
        }
        return lVar.d();
    }

    public String toString() {
        switch (this.f1743d) {
            case 10:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f1744e);
                sb.append('{');
                A.A a3 = (A.A) ((A.A) this.f1745f).f1e;
                String str = "";
                while (a3 != null) {
                    Object obj = a3.f2f;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    a3 = (A.A) a3.f1e;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == AbstractC0099b.f1986a) {
            this.f1746g = obj;
            return;
        }
        synchronized (this.f1745f) {
            R.e eVar = (R.e) ((AtomicReference) this.f1744e).get();
            int iA = eVar.a(id);
            if (iA < 0) {
                ((AtomicReference) this.f1744e).set(eVar.b(id, obj));
            } else {
                eVar.f3028c[iA] = obj;
            }
        }
    }

    public void v(p009c0.r rVar) {
        ((p015e0.b) this.f1746g).f7679d.f7677c = rVar;
    }

    public void w(P0.b bVar) {
        ((p015e0.b) this.f1746g).f7679d.f7675a = bVar;
    }

    public void x(p019f0.b bVar) {
        this.f1745f = bVar;
    }

    public void y(P0.k kVar) {
        ((p015e0.b) this.f1746g).f7679d.f7676b = kVar;
    }

    public void z(long j4) {
        ((p015e0.b) this.f1746g).f7679d.f7678d = j4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0091h(P1.n nVar, V v4, p066r1.c cVar) {
        this.f1743d = 15;
        E2.l.e("extras", cVar);
        this.f1744e = nVar;
        this.f1745f = v4;
        this.f1746g = cVar;
    }

    public C0091h(p069s0.r rVar) {
        this.f1743d = 14;
        this.f1744e = rVar;
        this.f1745f = new p054o0.h(0);
        p041l.u uVar = new p041l.u();
        uVar.f8789a = p041l.G.f8722a;
        uVar.f8790b = p041l.m.f8756a;
        uVar.f8791c = p045m.a.f8928c;
        uVar.c(p041l.G.f(10));
        this.f1746g = uVar;
    }

    public C0091h(View view) {
        this.f1743d = 2;
        this.f1744e = view;
        this.f1745f = p064q2.a.c(p064q2.g.f10126e, new A.z(10, this));
        this.f1746g = new A.G(view);
    }

    public C0091h(p015e0.b bVar) {
        this.f1743d = 11;
        this.f1746g = bVar;
        this.f1744e = new A.G(25, this);
    }

    public C0091h(ConnectivityManager connectivityManager, S1.k kVar) {
        this.f1743d = 6;
        this.f1744e = connectivityManager;
        this.f1745f = kVar;
        O1.f fVar = new O1.f(this);
        this.f1746g = fVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), fVar);
    }

    public C0091h(C0603m c0603m, E e4, p047m1.c cVar, Set set) {
        this.f1743d = 12;
        this.f1744e = e4;
        this.f1745f = c0603m;
        this.f1746g = cVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            t(str, 0, str.length(), 1, true, new V2.u(str, 1));
        }
    }

    public C0091h(T1.l lVar, T1.i iVar, int i4) {
        this.f1743d = i4;
        switch (i4) {
            case 9:
                this.f1744e = lVar;
                break;
            default:
                this.f1744e = lVar;
                this.f1745f = iVar;
                break;
        }
    }

    public C0091h(String str) {
        this.f1743d = 10;
        A.A a3 = new A.A(13, false);
        this.f1745f = a3;
        this.f1746g = a3;
        this.f1744e = str;
    }

    public C0091h(M m4, C0091h c0091h) {
        this.f1743d = 4;
        this.f1744e = m4;
        this.f1745f = c0091h;
        this.f1746g = m4.getValue();
    }

    public C0091h(p077u0.D d4) {
        this.f1743d = 17;
        this.f1744e = d4;
        this.f1745f = new ArrayList();
        this.f1746g = d4;
    }

    public C0091h(int i4) {
        this.f1743d = i4;
        switch (i4) {
            case 1:
                this.f1744e = new AtomicReference(R.f.f3029a);
                this.f1745f = new Object();
                break;
            case 3:
                this.f1746g = new E(2);
                break;
            case 5:
                this.f1744e = new WeakHashMap();
                this.f1745f = new WeakHashMap();
                this.f1746g = new WeakHashMap();
                break;
            case 13:
                this.f1745f = new A.z(25, this);
                break;
            default:
                this.f1744e = new H0.b();
                H0.c cVar = new H0.c();
                cVar.f1449a = H0.a.f1440a;
                cVar.f1450b = H0.a.f1441b;
                cVar.f1451c = 0;
                this.f1745f = cVar;
                this.f1746g = new E(2);
                break;
        }
    }
}
