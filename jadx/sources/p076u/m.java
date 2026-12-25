package p076u;

import C.C0028l;
import D2.e;
import F.F;
import J.C0110g0;
import K2.b;
import K2.d;
import L2.c;
import P0.a;
import P0.j;
import P0.k;
import T.i;
import T.u;
import V.h;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p009c0.z;
import p065r.T;
import p067r2.t;
import p067r2.x;
import p069s0.I;
import p069s0.a0;
import p072t.InterfaceC0781e;
import p072t.InterfaceC0783g;
import p072t.Z;
import p080v.A;
import p080v.B;
import p080v.C0852m;
import p080v.y;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class m extends E2.m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f11021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f11022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Z f11023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f11024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f11025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0783g f11026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0781e f11027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f11028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f11029m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ V2.c f11030n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V.c f11031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f11032p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(w wVar, boolean z3, Z z4, boolean z5, c cVar, InterfaceC0783g interfaceC0783g, InterfaceC0781e interfaceC0781e, boolean z6, int i4, V2.c cVar2, z zVar, V.c cVar3, h hVar) {
        super(2);
        this.f11021e = wVar;
        this.f11022f = z3;
        this.f11023g = z4;
        this.f11024h = z5;
        this.f11025i = cVar;
        this.f11026j = interfaceC0783g;
        this.f11027k = interfaceC0781e;
        this.f11028l = z6;
        this.f11029m = i4;
        this.f11030n = cVar2;
        this.f11031o = cVar3;
        this.f11032p = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:346:0x06ed  */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int iS;
        int iS2;
        float fA;
        long jD;
        boolean z3;
        d dVar;
        List list;
        long j4;
        int i4;
        int iMax;
        int i5;
        int i6;
        int i7;
        p pVar;
        float f4;
        List arrayList;
        List list2;
        int i8;
        int i9;
        ArrayList arrayList2;
        int i10;
        boolean z4;
        ArrayList arrayList3;
        y yVar;
        ArrayList arrayList4;
        o oVar;
        w wVar;
        int[] iArr;
        b bVar;
        p pVar2;
        ArrayList arrayList5;
        float f5;
        p pVar3;
        Object obj3;
        int i11;
        Object obj4;
        int iMin;
        int i12;
        p pVar4;
        Object obj5;
        int i13;
        y yVar2 = (y) obj;
        long j5 = ((a) obj2).f2755a;
        w wVar2 = this.f11021e;
        wVar2.f11106s.getValue();
        boolean z5 = wVar2.f11089b || yVar2.f11669e.w();
        T t4 = T.f10319e;
        T t5 = T.f10318d;
        boolean z6 = this.f11022f;
        x.g(j5, z6 ? t5 : t4);
        k kVar = k.f2771d;
        Z z7 = this.f11023g;
        if (z6) {
            iS = yVar2.f11669e.S(z7.a(yVar2.f11669e.getLayoutDirection()));
        } else {
            k layoutDirection = yVar2.f11669e.getLayoutDirection();
            iS = yVar2.f11669e.S(layoutDirection == kVar ? z7.a(layoutDirection) : z7.b(layoutDirection));
        }
        if (z6) {
            iS2 = yVar2.f11669e.S(z7.b(yVar2.f11669e.getLayoutDirection()));
        } else {
            k layoutDirection2 = yVar2.f11669e.getLayoutDirection();
            iS2 = yVar2.f11669e.S(layoutDirection2 == kVar ? z7.b(layoutDirection2) : z7.a(layoutDirection2));
        }
        int iS3 = yVar2.f11669e.S(z7.f10829b);
        a0 a0Var = yVar2.f11669e;
        int iS4 = a0Var.S(z7.f10831d);
        int i14 = iS3 + iS4;
        int i15 = iS + iS2;
        int i16 = z6 ? i14 : i15;
        boolean z8 = this.f11024h;
        if (z6 && !z8) {
            iS2 = iS3;
        } else if (z6 && z8) {
            iS2 = iS4;
        } else if (!z6 && !z8) {
            iS2 = iS;
        }
        int i17 = i16 - iS2;
        long jV = l.V(-i15, j5, -i14);
        i iVar = (i) this.f11025i.a();
        int i18 = iS2;
        c cVar = iVar.f10985c;
        int iH = a.h(jV);
        int iG = a.g(jV);
        cVar.f10971a.i(iH);
        cVar.f10972b.i(iG);
        InterfaceC0781e interfaceC0781e = this.f11027k;
        InterfaceC0783g interfaceC0783g = this.f11026j;
        if (z6) {
            if (interfaceC0783g == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
            }
            fA = interfaceC0783g.a();
        } else {
            if (interfaceC0781e == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
            }
            fA = interfaceC0781e.a();
        }
        int iS5 = a0Var.S(fA);
        int iC = iVar.c();
        int iG2 = z6 ? a.g(j5) - i14 : a.h(j5) - i15;
        if (!z8 || iG2 > 0) {
            jD = android.support.v4.media.session.b.d(iS, iS3);
        } else {
            if (!z6) {
                iS += iG2;
            }
            if (z6) {
                iS3 += iG2;
            }
            jD = android.support.v4.media.session.b.d(iS, iS3);
        }
        int i19 = iG2;
        l lVar = new l(jV, this.f11022f, iVar, yVar2, iC, iS5, this.f11031o, this.f11032p, this.f11024h, i18, i17, jD, this.f11021e);
        i iVarC = u.c();
        D2.c cVarF = iVarC != null ? iVarC.f() : null;
        i iVarD = u.d(iVarC);
        try {
            F f6 = wVar2.f11091d;
            int iF = ((C0110g0) f6.f897b).f();
            int iG3 = p018f.b.g(iF, f6.f899d, iVar);
            if (iF != iG3) {
                ((C0110g0) f6.f897b).i(iG3);
                p080v.z zVar = (p080v.z) f6.f900e;
                if (iF != zVar.f11673e) {
                    zVar.f11673e = iF;
                    int i20 = (iF / 30) * 30;
                    zVar.f11672d.setValue(E1.b.h0(Math.max(i20 - 100, 0), i20 + TsExtractor.TS_STREAM_TYPE_HDMV_DTS));
                }
            }
            int iF2 = ((C0110g0) f6.f898c).f();
            u.f(iVarC, iVarD, cVarF);
            p054o0.h hVar = wVar2.f11102o;
            boolean zM = hVar.f9469a.m();
            t tVar = t.f10570d;
            B b4 = wVar2.f11105r;
            if (zM || !b4.f11537d.isEmpty()) {
                ArrayList arrayList6 = new ArrayList();
                L.d dVar2 = hVar.f9469a;
                if (!dVar2.m()) {
                    z3 = true;
                    dVar = d.f2469g;
                } else {
                    if (dVar2.l()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Object[] objArr = dVar2.f2476d;
                    int i21 = ((C0852m) objArr[0]).f11638a;
                    int i22 = dVar2.f2478f;
                    if (i22 > 0) {
                        int i23 = 0;
                        do {
                            int i24 = ((C0852m) objArr[i23]).f11638a;
                            if (i24 < i21) {
                                i21 = i24;
                            }
                            i23++;
                        } while (i23 < i22);
                    }
                    if (i21 < 0) {
                        throw new IllegalArgumentException("negative minIndex");
                    }
                    if (dVar2.l()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    Object[] objArr2 = dVar2.f2476d;
                    int i25 = ((C0852m) objArr2[0]).f11639b;
                    int i26 = dVar2.f2478f;
                    if (i26 > 0) {
                        int i27 = 0;
                        do {
                            int i28 = ((C0852m) objArr2[i27]).f11639b;
                            if (i28 > i25) {
                                i25 = i28;
                            }
                            i27++;
                        } while (i27 < i26);
                    }
                    z3 = true;
                    dVar = new d(i21, Math.min(i25, iVar.c() - 1), 1);
                }
                int size = b4.f11537d.size();
                for (int i29 = 0; i29 < size; i29++) {
                    A a3 = (A) b4.get(i29);
                    int iG4 = p018f.b.g(a3.f11533c.f(), a3.f11531a, iVar);
                    int i30 = dVar.f2462d;
                    if ((iG4 > dVar.f2463e || i30 > iG4) && iG4 >= 0 && iG4 < iVar.c()) {
                        arrayList6.add(Integer.valueOf(iG4));
                    }
                }
                int i31 = dVar.f2462d;
                int i32 = dVar.f2463e;
                if (i31 <= i32) {
                    while (true) {
                        arrayList6.add(Integer.valueOf(i31));
                        if (i31 == i32) {
                            break;
                        }
                        i31++;
                    }
                }
                list = arrayList6;
            } else {
                list = tVar;
                z3 = true;
            }
            float fFloatValue = (a0Var.w() || !z5) ? wVar2.f11095h : ((Number) wVar2.f11110w.f9374e.getValue()).floatValue();
            if (this.f11028l) {
                iVar.f10984b.getClass();
            }
            boolean zW = a0Var.w();
            o oVar2 = wVar2.f11090c;
            k kVar2 = new k(yVar2, j5, i15, i14);
            if (i18 < 0) {
                throw new IllegalArgumentException("invalid beforeContentPadding");
            }
            if (i17 < 0) {
                throw new IllegalArgumentException("invalid afterContentPadding");
            }
            l lVar2 = lVar;
            i iVar2 = lVar2.f11007a;
            V2.c cVar2 = this.f11030n;
            androidx.compose.foundation.lazy.layout.a aVar = wVar2.f11101n;
            C0028l c0028l = iVar2.f10986d;
            if (iC <= 0) {
                int iJ = a.j(jV);
                int i33 = a.i(jV);
                aVar.b(iJ, i33, new ArrayList(), c0028l, lVar2, zW, z5, 0, 0);
                if (!zW) {
                    aVar.a();
                    if (!j.a(0L, 0L)) {
                        int iA = l.A((int) 0, jV);
                        i33 = l.z((int) 0, jV);
                        iJ = iA;
                    }
                }
                oVar = new o(null, 0, false, 0.0f, (I) kVar2.b(Integer.valueOf(iJ), Integer.valueOf(i33), n.f11033f), 0.0f, false, cVar2, yVar2, lVar2.f11009c, tVar, -i18, i19 + i17, 0, z6 ? t5 : t4, i17, iS5);
                wVar = wVar2;
            } else {
                int i34 = i19;
                long j6 = 0;
                if (iG3 >= iC) {
                    iG3 = iC - 1;
                    iF2 = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i35 = iF2 - iRound;
                if (iG3 == 0 && i35 < 0) {
                    iRound += i35;
                    i35 = 0;
                }
                p067r2.j jVar = new p067r2.j();
                int i36 = -i18;
                C0028l c0028l2 = c0028l;
                int i37 = i36 + (iS5 < 0 ? iS5 : 0);
                int i38 = i35 + i37;
                int iMax2 = 0;
                while (true) {
                    j4 = lVar2.f11009c;
                    if (i38 >= 0 || iG3 <= 0) {
                        break;
                    }
                    androidx.compose.foundation.lazy.layout.a aVar2 = aVar;
                    int i39 = iG3 - 1;
                    p pVarA = lVar2.a(i39, j4);
                    jVar.add(0, pVarA);
                    iMax2 = Math.max(iMax2, pVarA.f11069p);
                    i38 += pVarA.f11068o;
                    iG3 = i39;
                    aVar = aVar2;
                }
                androidx.compose.foundation.lazy.layout.a aVar3 = aVar;
                if (i38 < i37) {
                    iRound += i38;
                    i38 = i37;
                }
                int i40 = iRound;
                int i41 = i38 - i37;
                int i42 = i34 + i17;
                int i43 = iMax2;
                long j7 = jV;
                int i44 = i42 < 0 ? 0 : i42;
                int i45 = i41;
                int i46 = -i41;
                int i47 = iG3;
                int i48 = 0;
                boolean z9 = false;
                while (i48 < jVar.f10568f) {
                    if (i46 >= i44) {
                        jVar.g(i48);
                        z9 = true;
                    } else {
                        i47++;
                        i46 += ((p) jVar.get(i48)).f11068o;
                        i48++;
                    }
                }
                int i49 = i46;
                int i50 = i43;
                int i51 = i47;
                while (i51 < iC && (i49 < i44 || i49 <= 0 || jVar.isEmpty())) {
                    int i52 = i44;
                    p pVarA2 = lVar2.a(i51, j4);
                    List list3 = list;
                    int i53 = pVarA2.f11068o;
                    i49 += i53;
                    if (i49 <= i37) {
                        i13 = i37;
                        if (i51 != iC - 1) {
                            i45 -= i53;
                            iG3 = i51 + 1;
                            z9 = true;
                        }
                        i51++;
                        i44 = i52;
                        list = list3;
                        i37 = i13;
                    } else {
                        i13 = i37;
                    }
                    int iMax3 = Math.max(i50, pVarA2.f11069p);
                    jVar.addLast(pVarA2);
                    i50 = iMax3;
                    i51++;
                    i44 = i52;
                    list = list3;
                    i37 = i13;
                }
                List list4 = list;
                if (i49 < i34) {
                    int i54 = i34 - i49;
                    i49 += i54;
                    iMax = i50;
                    i6 = i45 - i54;
                    while (i6 < i18 && iG3 > 0) {
                        int i55 = iG3 - 1;
                        int i56 = i51;
                        p pVarA3 = lVar2.a(i55, j4);
                        jVar.add(0, pVarA3);
                        iMax = Math.max(iMax, pVarA3.f11069p);
                        i6 += pVarA3.f11068o;
                        iG3 = i55;
                        i51 = i56;
                    }
                    i4 = i51;
                    i5 = i54 + i40;
                    if (i6 < 0) {
                        i5 += i6;
                        i49 += i6;
                        i6 = 0;
                    }
                } else {
                    i4 = i51;
                    iMax = i50;
                    i5 = i40;
                    i6 = i45;
                }
                float f7 = (Integer.signum(Math.round(fFloatValue)) != Integer.signum(i5) || Math.abs(Math.round(fFloatValue)) < Math.abs(i5)) ? fFloatValue : i5;
                float f8 = fFloatValue - f7;
                float f9 = (!zW || i5 <= i40 || f8 > 0.0f) ? 0.0f : (i5 - i40) + f8;
                if (i6 < 0) {
                    throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                }
                int i57 = -i6;
                p pVar5 = (p) jVar.first();
                if (i18 > 0 || iS5 < 0) {
                    int i58 = jVar.f10568f;
                    p pVar6 = pVar5;
                    int i59 = i6;
                    int i60 = 0;
                    while (i60 < i58) {
                        int i61 = ((p) jVar.get(i60)).f11068o;
                        if (i59 == 0 || i61 > i59) {
                            break;
                        }
                        int i62 = i58;
                        if (i60 == p067r2.m.t(jVar)) {
                            break;
                        }
                        i59 -= i61;
                        i60++;
                        pVar6 = (p) jVar.get(i60);
                        i58 = i62;
                    }
                    i7 = i59;
                    pVar = pVar6;
                } else {
                    i7 = i6;
                    pVar = pVar5;
                }
                int i63 = this.f11029m;
                int i64 = iMax;
                int iMax4 = Math.max(0, iG3 - i63);
                int i65 = iG3 - 1;
                if (iMax4 <= i65) {
                    arrayList = null;
                    while (true) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        f4 = f9;
                        arrayList.add(lVar2.a(i65, j4));
                        if (i65 == iMax4) {
                            break;
                        }
                        i65--;
                        f9 = f4;
                    }
                } else {
                    f4 = f9;
                    arrayList = null;
                }
                int size2 = list4.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i66 = size2 - 1;
                        list2 = list4;
                        int iIntValue = ((Number) list2.get(size2)).intValue();
                        if (iIntValue < iMax4) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(lVar2.a(iIntValue, j4));
                        }
                        if (i66 < 0) {
                            break;
                        }
                        list4 = list2;
                        size2 = i66;
                    }
                } else {
                    list2 = list4;
                }
                if (arrayList == null) {
                    arrayList = tVar;
                }
                int iMax5 = i64;
                int i67 = 0;
                for (int size3 = arrayList.size(); i67 < size3; size3 = size3) {
                    iMax5 = Math.max(iMax5, ((p) arrayList.get(i67)).f11069p);
                    i67++;
                }
                int i68 = ((p) p067r2.l.N(jVar)).f11054a + i63;
                int i69 = iC - 1;
                int iMin2 = Math.min(i68, i69);
                int i70 = ((p) p067r2.l.N(jVar)).f11054a + 1;
                if (i70 <= iMin2) {
                    ArrayList arrayList7 = null;
                    while (true) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        i8 = iMax5;
                        i9 = i49;
                        arrayList2 = arrayList7;
                        arrayList2.add(lVar2.a(i70, j4));
                        if (i70 == iMin2) {
                            break;
                        }
                        i70++;
                        arrayList7 = arrayList2;
                        iMax5 = i8;
                        i49 = i9;
                    }
                } else {
                    i8 = iMax5;
                    i9 = i49;
                    arrayList2 = null;
                }
                if (!zW || oVar2 == null) {
                    i10 = i34;
                    arrayList = arrayList;
                    z4 = zW;
                    arrayList3 = arrayList2;
                } else {
                    ?? r14 = oVar2.f11046j;
                    if (r14.isEmpty()) {
                        i10 = i34;
                        arrayList = arrayList;
                        z4 = zW;
                        arrayList3 = arrayList2;
                    } else {
                        z4 = zW;
                        ArrayList arrayList8 = arrayList2;
                        int size4 = r14.size() - 1;
                        while (true) {
                            if (-1 >= size4) {
                                pVar2 = null;
                                break;
                            }
                            if (((p) r14.get(size4)).f11054a > iMin2 && (size4 == 0 || ((p) r14.get(size4 - 1)).f11054a <= iMin2)) {
                                pVar2 = (p) r14.get(size4);
                                break;
                            }
                            size4--;
                        }
                        p pVar7 = (p) p067r2.l.N(r14);
                        if (pVar2 != null && (i12 = pVar2.f11054a) <= (iMin = Math.min(pVar7.f11054a, i69))) {
                            arrayList5 = arrayList8;
                            while (true) {
                                i10 = i34;
                                if (arrayList5 != null) {
                                    int size5 = arrayList5.size();
                                    int i71 = 0;
                                    while (true) {
                                        if (i71 >= size5) {
                                            obj5 = null;
                                            break;
                                        }
                                        obj5 = arrayList5.get(i71);
                                        int i72 = size5;
                                        if (((p) obj5).f11054a == i12) {
                                            break;
                                        }
                                        i71++;
                                        size5 = i72;
                                    }
                                    pVar4 = (p) obj5;
                                } else {
                                    pVar4 = null;
                                }
                                if (pVar4 == null) {
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(lVar2.a(i12, j4));
                                }
                                if (i12 == iMin) {
                                    break;
                                }
                                i12++;
                                i34 = i10;
                                arrayList = arrayList;
                            }
                        } else {
                            i10 = i34;
                            arrayList = arrayList;
                            arrayList5 = arrayList8;
                        }
                        float f10 = ((oVar2.f11048l - pVar7.f11066m) - pVar7.f11067n) - f7;
                        if (f10 > 0.0f) {
                            int i73 = pVar7.f11054a + 1;
                            arrayList3 = arrayList5;
                            int i74 = 0;
                            while (i73 < iC && i74 < f10) {
                                if (i73 <= iMin2) {
                                    int iA2 = jVar.a();
                                    int i75 = 0;
                                    while (true) {
                                        if (i75 >= iA2) {
                                            f5 = f10;
                                            obj4 = null;
                                            break;
                                        }
                                        obj4 = jVar.get(i75);
                                        f5 = f10;
                                        if (((p) obj4).f11054a == i73) {
                                            break;
                                        }
                                        i75++;
                                        f10 = f5;
                                    }
                                    pVar3 = (p) obj4;
                                } else {
                                    f5 = f10;
                                    if (arrayList3 != null) {
                                        int size6 = arrayList3.size();
                                        int i76 = 0;
                                        while (true) {
                                            if (i76 >= size6) {
                                                obj3 = null;
                                                break;
                                            }
                                            obj3 = arrayList3.get(i76);
                                            if (((p) obj3).f11054a == i73) {
                                                break;
                                            }
                                            i76++;
                                        }
                                        pVar3 = (p) obj3;
                                    } else {
                                        pVar3 = null;
                                    }
                                }
                                if (pVar3 != null) {
                                    i73++;
                                    i11 = pVar3.f11068o;
                                } else {
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                    }
                                    arrayList3.add(lVar2.a(i73, j4));
                                    i73++;
                                    i11 = ((p) p067r2.l.N(arrayList3)).f11068o;
                                }
                                i74 += i11;
                                f10 = f5;
                            }
                        } else {
                            arrayList3 = arrayList5;
                        }
                    }
                }
                if (arrayList3 != null && ((p) p067r2.l.N(arrayList3)).f11054a > iMin2) {
                    iMin2 = ((p) p067r2.l.N(arrayList3)).f11054a;
                }
                int size7 = list2.size();
                for (int i77 = 0; i77 < size7; i77++) {
                    int iIntValue2 = ((Number) list2.get(i77)).intValue();
                    if (iIntValue2 > iMin2) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(lVar2.a(iIntValue2, j4));
                    }
                }
                List list5 = arrayList3 == null ? tVar : arrayList3;
                int size8 = list5.size();
                int iMax6 = i8;
                for (int i78 = 0; i78 < size8; i78++) {
                    iMax6 = Math.max(iMax6, ((p) list5.get(i78)).f11069p);
                }
                boolean z10 = E2.l.a(pVar, jVar.first()) && arrayList.isEmpty() && list5.isEmpty();
                int iA3 = l.A(z6 ? iMax6 : i9, j7);
                if (z6) {
                    iMax6 = i9;
                }
                int iZ = l.z(iMax6, j7);
                int i79 = z6 ? iZ : iA3;
                int i80 = i10;
                int i81 = i9;
                boolean z11 = i81 < Math.min(i79, i80);
                if (z11 && i57 != 0) {
                    throw new IllegalStateException("non-zero itemsScrollOffset");
                }
                int i82 = iC;
                ArrayList arrayList9 = new ArrayList(list5.size() + arrayList.size() + jVar.a());
                if (!z11) {
                    j7 = j7;
                    i80 = i80;
                    i81 = i81;
                    f7 = f7;
                    j6 = 0;
                    c0028l2 = c0028l2;
                    yVar = yVar2;
                    i82 = i82;
                    lVar2 = lVar2;
                    pVar = pVar;
                    arrayList4 = arrayList9;
                    int size9 = arrayList.size();
                    int i83 = i57;
                    int i84 = 0;
                    while (i84 < size9) {
                        List list6 = arrayList;
                        p pVar8 = (p) list6.get(i84);
                        i83 -= pVar8.f11068o;
                        pVar8.c(i83, iA3, iZ);
                        arrayList4.add(pVar8);
                        i84++;
                        arrayList = list6;
                    }
                    int iA4 = jVar.a();
                    int i85 = i57;
                    for (int i86 = 0; i86 < iA4; i86++) {
                        p pVar9 = (p) jVar.get(i86);
                        pVar9.c(i85, iA3, iZ);
                        arrayList4.add(pVar9);
                        i85 += pVar9.f11068o;
                    }
                    int size10 = list5.size();
                    for (int i87 = 0; i87 < size10; i87++) {
                        p pVar10 = (p) list5.get(i87);
                        pVar10.c(i85, iA3, iZ);
                        arrayList4.add(pVar10);
                        i85 += pVar10.f11068o;
                    }
                } else {
                    if (!arrayList.isEmpty() || !list5.isEmpty()) {
                        throw new IllegalArgumentException("no extra items");
                    }
                    int iA5 = jVar.a();
                    int[] iArr2 = new int[iA5];
                    int i88 = 0;
                    while (i88 < iA5) {
                        iArr2[i88] = ((p) jVar.get(!z8 ? i88 : (iA5 - i88) - 1)).f11067n;
                        i88++;
                        arrayList9 = arrayList9;
                    }
                    arrayList4 = arrayList9;
                    int[] iArr3 = new int[iA5];
                    for (int i89 = 0; i89 < iA5; i89++) {
                        iArr3[i89] = 0;
                    }
                    if (z6) {
                        if (interfaceC0783g == null) {
                            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                        }
                        interfaceC0783g.c(i79, yVar2, iArr2, iArr3);
                        iArr = iArr3;
                        yVar = yVar2;
                    } else {
                        if (interfaceC0781e == null) {
                            throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                        }
                        iArr = iArr3;
                        yVar = yVar2;
                        interfaceC0781e.b(yVar2, i79, iArr2, kVar, iArr);
                    }
                    if (z8) {
                        d dVar3 = new d(0, iA5 - 1, 1);
                        bVar = new b(dVar3.f2463e, 0, -dVar3.f2464f);
                    } else {
                        bVar = new d(0, iA5 - 1, 1);
                    }
                    int i90 = bVar.f2462d;
                    int i91 = bVar.f2463e;
                    int i92 = bVar.f2464f;
                    if ((i92 > 0 && i90 <= i91) || (i92 < 0 && i91 <= i90)) {
                        while (true) {
                            int i93 = iArr[i90];
                            p pVar11 = (p) jVar.get(!z8 ? i90 : (iA5 - i90) - 1);
                            if (z8) {
                                i93 = (i79 - i93) - pVar11.f11067n;
                            }
                            pVar11.c(i93, iA3, iZ);
                            arrayList4.add(pVar11);
                            if (i90 == i91) {
                                break;
                            }
                            i90 += i92;
                        }
                    }
                }
                aVar3.b(iA3, iZ, arrayList4, c0028l2, lVar2, z4, z5, i7, i81);
                if (!z4) {
                    aVar3.a();
                    if (!j.a(j6, j6)) {
                        int i94 = z6 ? iZ : iA3;
                        long j8 = j7;
                        iA3 = l.A(Math.max(iA3, (int) j6), j8);
                        iZ = l.z(Math.max(iZ, (int) j6), j8);
                        int i95 = z6 ? iZ : iA3;
                        if (i95 != i94) {
                            int size11 = arrayList4.size();
                            for (int i96 = 0; i96 < size11; i96++) {
                                ((p) arrayList4.get(i96)).f11070q = i95;
                            }
                        }
                    }
                }
                boolean z12 = i4 < i82 || i81 > i80;
                I i97 = (I) kVar2.b(Integer.valueOf(iA3), Integer.valueOf(iZ), new S.h(arrayList4, (p) null, z4, wVar2.f11109v));
                if (!z10) {
                    ArrayList arrayList10 = new ArrayList(arrayList4.size());
                    int size12 = arrayList4.size();
                    for (int i98 = 0; i98 < size12; i98++) {
                        Object obj6 = arrayList4.get(i98);
                        p pVar12 = (p) obj6;
                        if (pVar12.f11054a >= ((p) jVar.first()).f11054a) {
                            if (jVar.isEmpty()) {
                                throw new NoSuchElementException("ArrayDeque is empty.");
                            }
                            if (pVar12.f11054a <= ((p) jVar.f10567e[jVar.m(p067r2.m.t(jVar) + jVar.f10566d)]).f11054a) {
                                arrayList10.add(obj6);
                            }
                        }
                    }
                    arrayList4 = arrayList10;
                }
                wVar = wVar2;
                oVar = new o(pVar, i7, z12, f7, i97, f4, z9, cVar2, yVar, lVar2.f11009c, arrayList4, i36, i42, i82, z6 ? t5 : t4, i17, iS5);
            }
            o oVar3 = oVar;
            wVar.f(oVar3, a0Var.w(), false);
            return oVar3;
        } catch (Throwable th) {
            u.f(iVarC, iVarD, cVarF);
            throw th;
        }
    }
}
