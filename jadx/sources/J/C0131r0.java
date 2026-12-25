package J;

import D0.C0048g;
import J0.C0148a;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.List;
import p053o.AbstractC0649j;
import p090y.C0927i;

/* JADX INFO: renamed from: J.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0131r0 extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2096h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0131r0(int i4, int i5, Object obj, Object obj2) {
        super(1);
        this.f2093e = i5;
        this.f2095g = obj;
        this.f2094f = i4;
        this.f2096h = obj2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:276:0x05b5  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        InterfaceC0129q interfaceC0129q;
        int i4;
        int i5;
        InterfaceC0129q interfaceC0129q2;
        int i6;
        int i7;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        D0.G g4;
        D0.G g5;
        p090y.D0 d4;
        p090y.D0 d5;
        D0.G g6;
        D0.G g7;
        p090y.D0 d6;
        p090y.D0 d7;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        A.A a3;
        int i8 = 28;
        p064q2.y yVar = p064q2.y.f10150a;
        Object obj2 = this.f2096h;
        Object obj3 = this.f2095g;
        int i9 = this.f2094f;
        int i10 = 0;
        int i11 = 1;
        switch (this.f2093e) {
            case 0:
                InterfaceC0129q interfaceC0129q3 = (InterfaceC0129q) obj;
                C0133s0 c0133s0 = (C0133s0) obj3;
                if (c0133s0.f2102e == i9) {
                    p041l.x xVar = (p041l.x) obj2;
                    if (E2.l.a(xVar, c0133s0.f2103f) && (interfaceC0129q3 instanceof C0136u)) {
                        long[] jArr = xVar.f8806a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i12 = 0;
                            while (true) {
                                long j4 = jArr[i12];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i13 = 8;
                                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                                    int i15 = i10;
                                    while (i15 < i14) {
                                        if ((j4 & 255) < 128) {
                                            int i16 = (i12 << 3) + i15;
                                            Object obj4 = xVar.f8807b[i16];
                                            boolean z3 = xVar.f8808c[i16] != i9;
                                            if (z3) {
                                                C0136u c0136u = (C0136u) interfaceC0129q3;
                                                interfaceC0129q2 = interfaceC0129q3;
                                                c0136u.f2127j.u(obj4, c0133s0);
                                                if (obj4 instanceof G) {
                                                    G g8 = (G) obj4;
                                                    i6 = i9;
                                                    if (!((p041l.A) c0136u.f2127j.f30e).b(g8)) {
                                                        c0136u.f2130m.v(g8);
                                                    }
                                                    p041l.A a4 = c0133s0.f2104g;
                                                    if (a4 != null) {
                                                        a4.g(obj4);
                                                    }
                                                }
                                                if (z3) {
                                                    xVar.e(i16);
                                                }
                                                i7 = 8;
                                            } else {
                                                interfaceC0129q2 = interfaceC0129q3;
                                            }
                                            i6 = i9;
                                            if (z3) {
                                                xVar.e(i16);
                                            }
                                            i7 = 8;
                                        } else {
                                            interfaceC0129q2 = interfaceC0129q3;
                                            i6 = i9;
                                            i7 = i13;
                                        }
                                        j4 >>= i7;
                                        i15++;
                                        i13 = i7;
                                        i11 = 1;
                                        interfaceC0129q3 = interfaceC0129q2;
                                        i9 = i6;
                                    }
                                    interfaceC0129q = interfaceC0129q3;
                                    i4 = i9;
                                    i5 = i11;
                                    if (i14 != i13) {
                                        break;
                                    }
                                } else {
                                    interfaceC0129q = interfaceC0129q3;
                                    i4 = i9;
                                    i5 = i11;
                                }
                                if (i12 != length) {
                                    i12 += i5;
                                    i11 = i5;
                                    interfaceC0129q3 = interfaceC0129q;
                                    i9 = i4;
                                    i10 = 0;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                p069s0.P p4 = (p069s0.P) obj;
                p057p.E0 e4 = (p057p.E0) obj3;
                int iC = E1.b.C(e4.f9760q.f9743a.f(), 0, i9);
                int i17 = e4.f9761r ? iC - i9 : -iC;
                boolean z4 = e4.f9762s;
                int i18 = z4 ? 0 : i17;
                if (!z4) {
                    i17 = 0;
                }
                p057p.D0 d8 = new p057p.D0(i18, i17, i10, (p069s0.Q) obj2);
                p4.f10623a = true;
                d8.invoke(p4);
                p4.f10623a = false;
                break;
            default:
                C.T t4 = (C.T) obj;
                J0.w wVar = null;
                p090y.r0 r0Var = (p090y.r0) obj3;
                switch (AbstractC0649j.b(i9)) {
                    case 0:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (D0.I.b(t4.f411f)) {
                                t4.i();
                            } else if (!t4.f()) {
                                int iD = D0.I.d(t4.f411f);
                                t4.p(iD, iD);
                            } else {
                                int iE = D0.I.e(t4.f411f);
                                t4.p(iE, iE);
                            }
                        }
                        break;
                    case 1:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (D0.I.b(t4.f411f)) {
                                t4.l();
                            } else if (!t4.f()) {
                                int iE2 = D0.I.e(t4.f411f);
                                t4.p(iE2, iE2);
                            } else {
                                int iD2 = D0.I.d(t4.f411f);
                                t4.p(iD2, iD2);
                            }
                        }
                        break;
                    case 2:
                        C.g0 g0Var = t4.f410e;
                        g0Var.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (!t4.f()) {
                                g0Var.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numE = t4.e()) != null) {
                                    int iIntValue = numE.intValue();
                                    t4.p(iIntValue, iIntValue);
                                }
                            } else {
                                g0Var.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numD = t4.d()) != null) {
                                    int iIntValue2 = numD.intValue();
                                    t4.p(iIntValue2, iIntValue2);
                                }
                            }
                        }
                        break;
                    case 3:
                        C.g0 g0Var2 = t4.f410e;
                        g0Var2.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (!t4.f()) {
                                g0Var2.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numD2 = t4.d()) != null) {
                                    int iIntValue3 = numD2.intValue();
                                    t4.p(iIntValue3, iIntValue3);
                                }
                            } else {
                                g0Var2.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numE2 = t4.e()) != null) {
                                    int iIntValue4 = numE2.intValue();
                                    t4.p(iIntValue4, iIntValue4);
                                }
                            }
                        }
                        break;
                    case 4:
                        t4.j();
                        break;
                    case 5:
                        t4.k();
                        break;
                    case 6:
                        t4.n();
                        break;
                    case 7:
                        t4.m();
                        break;
                    case 8:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (!t4.f()) {
                                t4.m();
                            } else {
                                t4.n();
                            }
                        }
                        break;
                    case 9:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (!t4.f()) {
                                t4.n();
                            } else {
                                t4.m();
                            }
                        }
                        break;
                    case 10:
                        if (t4.f412g.f655a.length() > 0 && (g4 = t4.f408c) != null) {
                            int iG = t4.g(g4, -1);
                            t4.p(iG, iG);
                        }
                        break;
                    case 11:
                        if (t4.f412g.f655a.length() > 0 && (g5 = t4.f408c) != null) {
                            int iG2 = t4.g(g5, 1);
                            t4.p(iG2, iG2);
                        }
                        break;
                    case 12:
                        if (t4.f412g.f655a.length() > 0 && (d4 = t4.f414i) != null) {
                            int iH = t4.h(d4, -1);
                            t4.p(iH, iH);
                        }
                        break;
                    case 13:
                        if (t4.f412g.f655a.length() > 0 && (d5 = t4.f414i) != null) {
                            int iH2 = t4.h(d5, 1);
                            t4.p(iH2, iH2);
                        }
                        break;
                    case 14:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            t4.p(0, 0);
                        }
                        break;
                    case 15:
                        t4.f410e.f492a = null;
                        C0048g c0048g = t4.f412g;
                        if (c0048g.f655a.length() > 0) {
                            int length2 = c0048g.f655a.length();
                            t4.p(length2, length2);
                        }
                        break;
                    case 16:
                        r0Var.f12572b.b(false);
                        break;
                    case 17:
                        r0Var.f12572b.l();
                        break;
                    case 18:
                        r0Var.f12572b.d();
                        break;
                    case 19:
                        List listA = t4.a(C0927i.f12451k);
                        if (listA != null) {
                            r0Var.a(listA);
                        }
                        break;
                    case 20:
                        List listA2 = t4.a(C0927i.f12452l);
                        if (listA2 != null) {
                            r0Var.a(listA2);
                        }
                        break;
                    case 21:
                        List listA3 = t4.a(C0927i.f12453m);
                        if (listA3 != null) {
                            r0Var.a(listA3);
                        }
                        break;
                    case 22:
                        List listA4 = t4.a(C0927i.f12454n);
                        if (listA4 != null) {
                            r0Var.a(listA4);
                        }
                        break;
                    case 23:
                        List listA5 = t4.a(C0927i.f12455o);
                        if (listA5 != null) {
                            r0Var.a(listA5);
                        }
                        break;
                    case 24:
                        List listA6 = t4.a(C0927i.f12456p);
                        if (listA6 != null) {
                            r0Var.a(listA6);
                        }
                        break;
                    case 25:
                        t4.f410e.f492a = null;
                        C0048g c0048g2 = t4.f412g;
                        if (c0048g2.f655a.length() > 0) {
                            t4.p(0, c0048g2.f655a.length());
                        }
                        break;
                    case 26:
                        t4.i();
                        t4.o();
                        break;
                    case 27:
                        t4.l();
                        t4.o();
                        break;
                    case 28:
                        if (t4.f412g.f655a.length() > 0 && (g6 = t4.f408c) != null) {
                            int iG3 = t4.g(g6, -1);
                            t4.p(iG3, iG3);
                        }
                        t4.o();
                        break;
                    case 29:
                        if (t4.f412g.f655a.length() > 0 && (g7 = t4.f408c) != null) {
                            int iG4 = t4.g(g7, 1);
                            t4.p(iG4, iG4);
                        }
                        t4.o();
                        break;
                    case 30:
                        if (t4.f412g.f655a.length() > 0 && (d6 = t4.f414i) != null) {
                            int iH3 = t4.h(d6, -1);
                            t4.p(iH3, iH3);
                        }
                        t4.o();
                        break;
                    case 31:
                        if (t4.f412g.f655a.length() > 0 && (d7 = t4.f414i) != null) {
                            int iH4 = t4.h(d7, 1);
                            t4.p(iH4, iH4);
                        }
                        t4.o();
                        break;
                    case 32:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            t4.p(0, 0);
                        }
                        t4.o();
                        break;
                    case 33:
                        t4.f410e.f492a = null;
                        C0048g c0048g3 = t4.f412g;
                        if (c0048g3.f655a.length() > 0) {
                            int length3 = c0048g3.f655a.length();
                            t4.p(length3, length3);
                        }
                        t4.o();
                        break;
                    case 34:
                        C.g0 g0Var3 = t4.f410e;
                        g0Var3.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (t4.f()) {
                                g0Var3.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numE3 = t4.e()) != null) {
                                    int iIntValue5 = numE3.intValue();
                                    t4.p(iIntValue5, iIntValue5);
                                }
                            } else {
                                g0Var3.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numD3 = t4.d()) != null) {
                                    int iIntValue6 = numD3.intValue();
                                    t4.p(iIntValue6, iIntValue6);
                                }
                            }
                        }
                        t4.o();
                        break;
                    case 35:
                        C.g0 g0Var4 = t4.f410e;
                        g0Var4.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (t4.f()) {
                                g0Var4.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numD4 = t4.d()) != null) {
                                    int iIntValue7 = numD4.intValue();
                                    t4.p(iIntValue7, iIntValue7);
                                }
                            } else {
                                g0Var4.f492a = null;
                                if (t4.f412g.f655a.length() > 0 && (numE4 = t4.e()) != null) {
                                    int iIntValue8 = numE4.intValue();
                                    t4.p(iIntValue8, iIntValue8);
                                }
                            }
                        }
                        t4.o();
                        break;
                    case TsExtractor.TS_STREAM_TYPE_H265 /* 36 */:
                        t4.j();
                        t4.o();
                        break;
                    case 37:
                        t4.k();
                        t4.o();
                        break;
                    case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                        t4.n();
                        t4.o();
                        break;
                    case NalUnitUtil.H265_NAL_UNIT_TYPE_PREFIX_SEI /* 39 */:
                        t4.m();
                        t4.o();
                        break;
                    case 40:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (t4.f()) {
                                t4.n();
                            } else {
                                t4.m();
                            }
                        }
                        t4.o();
                        break;
                    case 41:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            if (t4.f()) {
                                t4.m();
                            } else {
                                t4.n();
                            }
                        }
                        t4.o();
                        break;
                    case AacUtil.AUDIO_OBJECT_TYPE_AAC_XHE /* 42 */:
                        t4.f410e.f492a = null;
                        if (t4.f412g.f655a.length() > 0) {
                            long j5 = t4.f411f;
                            int i19 = D0.I.f626c;
                            int i20 = (int) (j5 & 4294967295L);
                            t4.p(i20, i20);
                        }
                        break;
                    case 43:
                        if (!r0Var.f12575e) {
                            r0Var.a(p016e1.f.l(new C0148a("\n", 1)));
                        } else {
                            r0Var.f12571a.f12414u.invoke(new J0.l(r0Var.f12582l));
                        }
                        break;
                    case 44:
                        if (!r0Var.f12575e) {
                            r0Var.a(p016e1.f.l(new C0148a("\t", 1)));
                        } else {
                            ((E2.s) obj2).f877d = false;
                        }
                        break;
                    case TsExtractor.TS_STREAM_TYPE_MHAS /* 45 */:
                        p090y.I0 i1 = r0Var.f12578h;
                        if (i1 != null) {
                            i1.a(J0.w.a(t4.f413h, t4.f412g, t4.f411f, 4));
                        }
                        p090y.I0 i21 = r0Var.f12578h;
                        if (i21 != null) {
                            A.A a5 = i21.f12324b;
                            if (a5 != null && (a3 = (A.A) a5.f1e) != null) {
                                i21.f12324b = a3;
                                i21.f12326d -= ((J0.w) a5.f2f).f2271a.f655a.length();
                                i21.f12325c = new A.A(i21.f12325c, (J0.w) a5.f2f, i8);
                                wVar = (J0.w) a3.f2f;
                            }
                            if (wVar != null) {
                                r0Var.f12581k.invoke(wVar);
                            }
                        }
                        break;
                    case 46:
                        p090y.I0 i22 = r0Var.f12578h;
                        if (i22 != null) {
                            A.A a6 = i22.f12325c;
                            if (a6 != null) {
                                i22.f12325c = (A.A) a6.f1e;
                                J0.w wVar2 = (J0.w) a6.f2f;
                                i22.f12324b = new A.A(i22.f12324b, wVar2, i8);
                                i22.f12326d = wVar2.f2271a.f655a.length() + i22.f12326d;
                                wVar = (J0.w) a6.f2f;
                            }
                            if (wVar != null) {
                                r0Var.f12581k.invoke(wVar);
                            }
                        }
                        break;
                }
                break;
        }
        return yVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0131r0(int i4, p090y.r0 r0Var, E2.s sVar) {
        super(1);
        this.f2093e = 2;
        this.f2094f = i4;
        this.f2095g = r0Var;
        this.f2096h = sVar;
    }
}
