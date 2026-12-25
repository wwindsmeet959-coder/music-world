package p069s0;

import E1.b;
import E2.w;
import K2.d;
import P0.a;
import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p041l.C0634i;
import p041l.k;
import p041l.r;
import p041l.s;
import p054o0.C0667c;
import p067r2.l;
import p067r2.t;
import p067r2.u;
import p072t.AbstractC0778b;
import p072t.C0788l;
import p072t.D;
import p072t.E;
import p072t.G;
import p072t.H;
import p072t.I;
import p072t.InterfaceC0783g;
import p072t.J;
import p072t.N;
import p077u0.AbstractC0807f;

/* JADX INFO: loaded from: classes.dex */
public final class K implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f10616a;

    public K(N n4) {
        this.f10616a = n4;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [D2.f, E2.m] */
    /* JADX WARN: Type inference failed for: r3v5, types: [D2.f, E2.m] */
    @Override // p069s0.H
    public final int a(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayListL = AbstractC0807f.l(interfaceC0766o);
        N n4 = this.f10616a;
        n4.getClass();
        List list2 = (List) l.J(1, arrayListL);
        G g4 = list2 != null ? (G) l.I(list2) : null;
        List list3 = (List) l.J(2, arrayListL);
        n4.f10792h.b(g4, list3 != null ? (G) l.I(list3) : null, p3.l.e(i4, 0, 13));
        List list4 = (List) l.I(arrayListL);
        if (list4 == null) {
            list4 = t.f10570d;
        }
        return (int) (I.b(list4, n4.f10795k, n4.f10794j, i4, interfaceC0766o.S(n4.f10787c), interfaceC0766o.S(n4.f10789e), n4.f10790f, n4.f10791g, n4.f10792h) >> 32);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Type inference failed for: r7v3, types: [D2.f, E2.m] */
    /* JADX WARN: Type inference failed for: r9v4, types: [D2.f, E2.m] */
    @Override // p069s0.H
    public final int b(InterfaceC0766o interfaceC0766o, List list, int i4) {
        int i5;
        ArrayList arrayListL = AbstractC0807f.l(interfaceC0766o);
        N n4 = this.f10616a;
        n4.getClass();
        List list2 = (List) l.J(1, arrayListL);
        G g4 = list2 != null ? (G) l.I(list2) : null;
        List list3 = (List) l.J(2, arrayListL);
        n4.f10792h.b(g4, list3 != null ? (G) l.I(list3) : null, p3.l.e(0, i4, 7));
        List list4 = (List) l.I(arrayListL);
        if (list4 == null) {
            list4 = t.f10570d;
        }
        int iS = interfaceC0766o.S(n4.f10787c);
        int iS2 = interfaceC0766o.S(n4.f10789e);
        ?? r7 = n4.f10795k;
        ?? r9 = n4.f10794j;
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr = new int[size];
        for (int i6 = 0; i6 < size; i6++) {
            iArr[i6] = 0;
        }
        int size2 = list4.size();
        int[] iArr2 = new int[size2];
        for (int i7 = 0; i7 < size2; i7++) {
            iArr2[i7] = 0;
        }
        int size3 = list4.size();
        for (int i8 = 0; i8 < size3; i8++) {
            G g5 = (G) list4.get(i8);
            int iIntValue = ((Number) r7.b(g5, Integer.valueOf(i8), Integer.valueOf(i4))).intValue();
            iArr[i8] = iIntValue;
            iArr2[i8] = ((Number) r9.b(g5, Integer.valueOf(i8), Integer.valueOf(iIntValue))).intValue();
        }
        int i9 = n4.f10791g;
        int i10 = n4.f10790f;
        int i11 = Log.LOG_LEVEL_OFF;
        if (i9 != Integer.MAX_VALUE && i10 != Integer.MAX_VALUE) {
            i11 = i10 * i9;
        }
        int size4 = list4.size();
        p072t.K k4 = n4.f10792h;
        if (i11 < size4) {
            k4.getClass();
        }
        if (i11 >= list4.size()) {
            int i12 = k4.f10764a;
        }
        int iMin = Math.min(i11, list4.size());
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            i13 += iArr[i14];
        }
        boolean z3 = true;
        int size5 = ((list4.size() - 1) * iS) + i13;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i15 = iArr2[0];
        d dVar = new d(1, size2 - 1, 1);
        int i16 = dVar.f2464f;
        int i17 = dVar.f2463e;
        if (i16 > 0) {
            if (1 > i17) {
                z3 = false;
            }
        } else if (1 >= i17) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i18 = z3 ? 1 : i17;
        while (true) {
            int i19 = i18;
            if (!z3) {
                if (size == 0) {
                    throw new NoSuchElementException();
                }
                int i20 = iArr[0];
                d dVar2 = new d(1, size - 1, 1);
                int i21 = dVar2.f2464f;
                int i22 = dVar2.f2463e;
                boolean z4 = i21 <= 0 ? 1 >= i22 : 1 <= i22;
                int i23 = z4 ? 1 : i22;
                while (z4) {
                    if (i23 != i22) {
                        i5 = i23 + i21;
                    } else {
                        if (!z4) {
                            throw new NoSuchElementException();
                        }
                        z4 = false;
                        i5 = i23;
                    }
                    int i24 = iArr[i23];
                    if (i20 < i24) {
                        i20 = i24;
                    }
                    i23 = i5;
                }
                int i25 = size5;
                int i26 = i25;
                while (i20 <= i25 && i15 != i4) {
                    i26 = (i20 + i25) / 2;
                    int[] iArr3 = iArr2;
                    int[] iArr4 = iArr;
                    long jB = I.b(list4, new G(iArr, 0), new G(iArr2, 1), i26, iS, iS2, i10, i9, k4);
                    i15 = (int) (jB >> 32);
                    int i27 = (int) (jB & 4294967295L);
                    if (i15 > i4 || i27 < iMin) {
                        i20 = i26 + 1;
                        if (i20 > i25) {
                            return i20;
                        }
                    } else {
                        if (i15 >= i4) {
                            return i26;
                        }
                        i25 = i26 - 1;
                    }
                    iArr2 = iArr3;
                    iArr = iArr4;
                }
                return i26;
            }
            if (i19 != i17) {
                i18 = i19 + i16;
            } else {
                if (!z3) {
                    throw new NoSuchElementException();
                }
                i18 = i19;
                z3 = false;
            }
            int i28 = iArr2[i19];
            if (i15 < i28) {
                i15 = i28;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: s0.Q[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p069s0.H
    public final I e(J j4, List list, long j5) throws Throwable {
        G g4;
        G g5;
        s sVar;
        C0634i c0634i;
        int iMin;
        r rVar;
        int i4;
        r rVar2;
        Integer numValueOf;
        int i5;
        D dA;
        ArrayList arrayListL = AbstractC0807f.l(j4);
        N n4 = this.f10616a;
        int i6 = n4.f10791g;
        u uVar = u.f10571d;
        if (i6 != 0 && n4.f10790f != 0 && !arrayListL.isEmpty()) {
            int iG = a.g(j5);
            p072t.K k4 = n4.f10792h;
            if (iG != 0) {
                List list2 = (List) l.H(arrayListL);
                if (list2.isEmpty()) {
                    return j4.R(0, 0, uVar, C0788l.f10877i);
                }
                List list3 = (List) l.J(1, arrayListL);
                G g6 = list3 != null ? (G) l.I(list3) : null;
                List list4 = (List) l.J(2, arrayListL);
                G g7 = list4 != null ? (G) l.I(list4) : null;
                list2.size();
                k4.getClass();
                long j6 = AbstractC0778b.j(AbstractC0778b.e(10, AbstractC0778b.d(1, j5)));
                if (g6 != null) {
                    I.c(g6, n4, j6, new J(k4, n4, 0));
                    k4.f10766c = g6;
                }
                if (g7 != null) {
                    I.c(g7, n4, j6, new J(k4, n4, 1));
                    k4.f10768e = g7;
                }
                Iterator it = list2.iterator();
                long jD = AbstractC0778b.d(1, j5);
                L.d dVar = new L.d(new I[16]);
                int iH = a.h(jD);
                int iJ = a.j(jD);
                int iG2 = a.g(jD);
                s sVar2 = k.f8754a;
                s sVar3 = new s();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(j4.E(n4.f10787c));
                int iCeil2 = (int) Math.ceil(j4.E(n4.f10789e));
                long jD2 = p3.l.d(0, iH, 0, iG2);
                long j7 = AbstractC0778b.j(AbstractC0778b.e(14, jD2));
                w wVar = new w();
                if (it.hasNext()) {
                    try {
                        g4 = (G) it.next();
                    } catch (IndexOutOfBoundsException unused) {
                        g4 = null;
                    }
                    g5 = g4;
                } else {
                    g5 = null;
                }
                C0634i c0634i2 = g5 != null ? new C0634i(I.c(g5, n4, j7, new p054o0.l(wVar, 4))) : null;
                long j8 = jD2;
                Integer numValueOf2 = c0634i2 != null ? Integer.valueOf((int) (c0634i2.f8752a >> 32)) : null;
                Integer numValueOf3 = c0634i2 != null ? Integer.valueOf((int) (c0634i2.f8752a & 4294967295L)) : null;
                r rVar3 = new r();
                r rVar4 = new r();
                Integer num = numValueOf3;
                int i7 = n4.f10790f;
                r rVar5 = rVar3;
                p072t.K k5 = n4.f10792h;
                r rVar6 = rVar4;
                E e4 = new E(i7, k5, jD, n4.f10791g, iCeil, iCeil2);
                C0667c c0667cB = e4.b(it.hasNext(), 0, C0634i.a(iH, iG2), c0634i2, 0, 0, 0, false, false);
                int i8 = iJ;
                int i9 = iH;
                int i10 = i9;
                D dA2 = c0667cB.f9450b ? e4.a(c0667cB, c0634i2 != null, -1, 0, iH, 0) : null;
                int i11 = iG2;
                G g8 = g5;
                int iMax = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (!c0667cB.f9450b && g8 != null) {
                    E2.l.b(numValueOf2);
                    int iIntValue = numValueOf2.intValue();
                    E2.l.b(num);
                    int i17 = i8;
                    E e5 = e4;
                    int i18 = i12 + iIntValue;
                    iMax = Math.max(iMax, num.intValue());
                    int i19 = i9 - iIntValue;
                    int i20 = i16 + 1;
                    k5.getClass();
                    arrayList.add(g8);
                    sVar3.i(i16, wVar.f881d);
                    int i21 = i20 - i13;
                    if (it.hasNext()) {
                        try {
                            g8 = (G) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                            g8 = null;
                        }
                    } else {
                        g8 = null;
                    }
                    wVar.f881d = null;
                    C0634i c0634i3 = g8 != null ? new C0634i(I.c(g8, n4, j7, new p054o0.l(wVar, 3))) : null;
                    Integer numValueOf4 = c0634i3 != null ? Integer.valueOf(((int) (c0634i3.f8752a >> 32)) + iCeil) : null;
                    long j9 = j7;
                    Integer numValueOf5 = c0634i3 != null ? Integer.valueOf((int) (c0634i3.f8752a & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    long jA = C0634i.a(i19, i11);
                    if (c0634i3 == null) {
                        c0634i = null;
                    } else {
                        E2.l.b(numValueOf4);
                        int iIntValue2 = numValueOf4.intValue();
                        E2.l.b(numValueOf5);
                        c0634i = new C0634i(C0634i.a(iIntValue2, numValueOf5.intValue()));
                    }
                    C0667c c0667cB2 = e5.b(zHasNext, i21, jA, c0634i, i15, i14, iMax, false, false);
                    int i22 = i18;
                    if (c0667cB2.f9449a) {
                        int iMax2 = Math.max(i17, i22);
                        int i23 = i10;
                        iMin = Math.min(iMax2, i23);
                        int i24 = i14 + iMax;
                        dA = e5.a(c0667cB2, c0634i3 != null, i15, i24, i19, i21);
                        rVar = rVar6;
                        rVar.a(iMax);
                        int i25 = (i11 - i24) - iCeil2;
                        rVar2 = rVar5;
                        rVar2.a(i20);
                        i15++;
                        numValueOf = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - iCeil) : null;
                        i11 = i25;
                        i13 = i20;
                        i5 = i23;
                        i4 = i5;
                        i14 = i24 + iCeil2;
                        iMax = 0;
                        i22 = 0;
                    } else {
                        iMin = i17;
                        rVar = rVar6;
                        i4 = i10;
                        rVar2 = rVar5;
                        numValueOf = numValueOf4;
                        i5 = i19;
                        dA = dA2;
                    }
                    rVar5 = rVar2;
                    dA2 = dA;
                    rVar6 = rVar;
                    i8 = iMin;
                    c0667cB = c0667cB2;
                    i11 = i11;
                    i10 = i4;
                    i9 = i5;
                    i16 = i20;
                    i12 = i22;
                    e4 = e5;
                    j7 = j9;
                    numValueOf2 = numValueOf;
                    num = numValueOf5;
                    sVar3 = sVar3;
                }
                s sVar4 = sVar3;
                int i26 = i8;
                r rVar7 = rVar5;
                r rVar8 = rVar6;
                if (dA2 != null) {
                    D d4 = dA2;
                    arrayList.add(d4.f10737a);
                    sVar = sVar4;
                    sVar.i(arrayList.size() - 1, d4.f10738b);
                    int i27 = rVar7.f8777b - 1;
                    boolean z3 = d4.f10740d;
                    long j10 = d4.f10739c;
                    if (z3) {
                        rVar8.e(i27, Math.max(rVar8.c(i27), (int) (j10 & 4294967295L)));
                        int i28 = rVar7.f8777b;
                        if (i28 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        rVar7.e(i27, rVar7.f8776a[i28 - 1] + 1);
                    } else {
                        rVar8.a((int) (4294967295L & j10));
                        int i29 = rVar7.f8777b;
                        if (i29 == 0) {
                            throw new NoSuchElementException("IntList is empty.");
                        }
                        rVar7.a(rVar7.f8776a[i29 - 1] + 1);
                    }
                } else {
                    sVar = sVar4;
                }
                int size = arrayList.size();
                Object[] objArr = new Q[size];
                for (int i30 = 0; i30 < size; i30++) {
                    objArr[i30] = sVar.f(i30);
                }
                int i31 = rVar7.f8777b;
                int[] iArr = new int[i31];
                for (int i32 = 0; i32 < i31; i32++) {
                    iArr[i32] = 0;
                }
                int i33 = 0;
                int i34 = rVar7.f8777b;
                int[] iArr2 = new int[i34];
                int i35 = 0;
                while (i35 < i34) {
                    iArr2[i35] = i33;
                    i35++;
                    i33 = 0;
                }
                int[] iArr3 = rVar7.f8776a;
                int i36 = rVar7.f8777b;
                int iMax3 = i26;
                int i37 = 0;
                int i38 = 0;
                int i39 = 0;
                while (i37 < i36) {
                    int i40 = iArr3[i37];
                    int i41 = iMax3;
                    int i42 = i37;
                    int i43 = iMax3;
                    int i44 = iCeil;
                    int i45 = iCeil;
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = arrayList;
                    Q[] qArr = objArr;
                    int[] iArr4 = iArr3;
                    Object[] objArr2 = objArr;
                    L.d dVar2 = dVar;
                    int i46 = i38;
                    int[] iArr5 = iArr2;
                    I i47 = AbstractC0778b.i(n4, i41, a.i(j8), a.h(j8), rVar8.c(i37), i44, j4, arrayList2, qArr, i46, i40, iArr, i42);
                    int iK = i47.k();
                    int iD = i47.d();
                    iArr5[i42] = iD;
                    i39 += iD;
                    iMax3 = Math.max(i43, iK);
                    dVar2.c(i47);
                    i37 = i42 + 1;
                    dVar = dVar2;
                    iArr2 = iArr5;
                    i38 = i40;
                    i36 = i36;
                    iCeil = i45;
                    arrayList = arrayList3;
                    objArr = objArr2;
                    iArr3 = iArr4;
                    j8 = j8;
                    rVar8 = rVar8;
                    n4 = n4;
                }
                L.d dVar3 = dVar;
                int i48 = iMax3;
                int[] iArr6 = iArr2;
                N n5 = n4;
                if (dVar3.l()) {
                    i48 = 0;
                    i39 = 0;
                }
                InterfaceC0783g interfaceC0783g = n5.f10786b;
                int iC = b.C(((dVar3.f2478f - 1) * j4.S(interfaceC0783g.a())) + i39, a.i(jD), a.g(jD));
                interfaceC0783g.c(iC, j4, iArr6, iArr);
                return j4.R(b.C(i48, a.j(jD), a.h(jD)), iC, uVar, new H(0, dVar3));
            }
            k4.getClass();
        }
        return j4.R(0, 0, uVar, C0788l.f10876h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K) && E2.l.a(this.f10616a, ((K) obj).f10616a);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [D2.f, E2.m] */
    @Override // p069s0.H
    public final int f(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayListL = AbstractC0807f.l(interfaceC0766o);
        N n4 = this.f10616a;
        n4.getClass();
        List list2 = (List) l.J(1, arrayListL);
        G g4 = list2 != null ? (G) l.I(list2) : null;
        List list3 = (List) l.J(2, arrayListL);
        n4.f10792h.b(g4, list3 != null ? (G) l.I(list3) : null, p3.l.e(0, i4, 7));
        List list4 = (List) l.I(arrayListL);
        if (list4 == null) {
            list4 = t.f10570d;
        }
        int iS = interfaceC0766o.S(n4.f10787c);
        ?? r4 = n4.f10793i;
        int size = list4.size();
        int i5 = 0;
        int iMax = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < size) {
            int iIntValue = ((Number) r4.b((G) list4.get(i5), Integer.valueOf(i5), Integer.valueOf(i4))).intValue() + iS;
            int i8 = i5 + 1;
            if (i8 - i6 == n4.f10790f || i8 == list4.size()) {
                iMax = Math.max(iMax, (i7 + iIntValue) - iS);
                i6 = i5;
                i7 = 0;
            } else {
                i7 += iIntValue;
            }
            i5 = i8;
        }
        return iMax;
    }

    public final int hashCode() {
        return this.f10616a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [D2.f, E2.m] */
    /* JADX WARN: Type inference failed for: r3v5, types: [D2.f, E2.m] */
    @Override // p069s0.H
    public final int j(InterfaceC0766o interfaceC0766o, List list, int i4) {
        ArrayList arrayListL = AbstractC0807f.l(interfaceC0766o);
        N n4 = this.f10616a;
        n4.getClass();
        List list2 = (List) l.J(1, arrayListL);
        G g4 = list2 != null ? (G) l.I(list2) : null;
        List list3 = (List) l.J(2, arrayListL);
        n4.f10792h.b(g4, list3 != null ? (G) l.I(list3) : null, p3.l.e(i4, 0, 13));
        List list4 = (List) l.I(arrayListL);
        if (list4 == null) {
            list4 = t.f10570d;
        }
        return (int) (I.b(list4, n4.f10795k, n4.f10794j, i4, interfaceC0766o.S(n4.f10787c), interfaceC0766o.S(n4.f10789e), n4.f10790f, n4.f10791g, n4.f10792h) >> 32);
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f10616a + ')';
    }
}
