package p072t;

import D0.C0042a;
import D2.c;
import D2.e;
import D2.f;
import E2.l;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import R.a;
import V.n;
import V.q;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import java.util.ArrayList;
import java.util.List;
import p041l.C0634i;
import p053o.AbstractC0649j;
import p054o0.C0667c;
import p069s0.G;
import p069s0.H;
import p069s0.K;
import p069s0.Q;
import p077u0.C0809h;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0801z f10760a = new C0801z();

    public static final void a(q qVar, InterfaceC0781e interfaceC0781e, InterfaceC0783g interfaceC0783g, int i4, int i5, O o4, a aVar, C0127p c0127p, int i6, int i7) {
        q qVar2;
        int i8;
        K k4;
        int i9;
        int i10;
        boolean z3;
        O o5;
        Object obj;
        O o6;
        q qVar3;
        int i11;
        int i12;
        c0127p.X(437853230);
        int i13 = i7 & 1;
        if (i13 != 0) {
            i8 = i6 | 6;
            qVar2 = qVar;
        } else if ((i6 & 6) == 0) {
            qVar2 = qVar;
            i8 = (c0127p.g(qVar2) ? 4 : 2) | i6;
        } else {
            qVar2 = qVar;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= c0127p.g(interfaceC0781e) ? 32 : 16;
        }
        if ((i6 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i8 |= c0127p.g(interfaceC0783g) ? 256 : 128;
        }
        int i14 = i8 | 224256;
        if ((1572864 & i6) == 0) {
            i14 |= c0127p.i(aVar) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i15 = i14;
        if ((i15 & 599187) == 599186 && c0127p.C()) {
            c0127p.Q();
            i11 = i4;
            i12 = i5;
            o6 = o4;
            qVar3 = qVar2;
        } else {
            q qVar4 = i13 != 0 ? n.f3688a : qVar2;
            O o7 = O.f10796e;
            int i16 = i15 & 458752;
            boolean z4 = i16 == 131072;
            Object objL = c0127p.L();
            Object obj2 = C0119l.f2024a;
            if (z4 || objL == obj2) {
                objL = new K(o7.f10797a, o7.f10798b);
                c0127p.f0(objL);
            }
            K k5 = (K) objL;
            int i17 = i15 >> 3;
            boolean zG = (((i17 & 7168) ^ 3072) > 2048 && c0127p.e(Log.LOG_LEVEL_OFF)) | ((((i17 & 14) ^ 6) > 4 && c0127p.g(interfaceC0781e)) || (i17 & 6) == 4) | ((((i17 & 112) ^ 48) > 32 && c0127p.g(interfaceC0783g)) || (i17 & 48) == 32) | (((i17 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && c0127p.e(Log.LOG_LEVEL_OFF)) | c0127p.g(k5);
            Object objL2 = c0127p.L();
            if (zG || objL2 == obj2) {
                k4 = k5;
                i9 = Integer.MAX_VALUE;
                i10 = Integer.MAX_VALUE;
                Object n4 = new N(interfaceC0781e, interfaceC0783g, interfaceC0781e.a(), f10760a, interfaceC0783g.a(), Log.LOG_LEVEL_OFF, Log.LOG_LEVEL_OFF, k4);
                c0127p.f0(n4);
                objL2 = n4;
            } else {
                k4 = k5;
                i9 = Integer.MAX_VALUE;
                i10 = Integer.MAX_VALUE;
            }
            N n5 = (N) objL2;
            boolean z5 = ((i15 & 3670016) == 1048576) | (i16 == 131072);
            Object objL3 = c0127p.L();
            if (z5 || objL3 == obj2) {
                ArrayList arrayList = new ArrayList();
                z3 = true;
                arrayList.add(new a(-139531073, true, new C0042a(10, aVar)));
                o5 = o7;
                c cVar = o5.f10799c;
                K k6 = k4;
                e eVar = cVar != null ? (e) cVar.invoke(k6) : null;
                c cVar2 = o5.f10800d;
                e eVar2 = cVar2 != null ? (e) cVar2.invoke(k6) : null;
                int iB = AbstractC0649j.b(2);
                if (iB != 2) {
                    if (iB == 3) {
                        if (eVar != null) {
                            arrayList.add(eVar);
                        }
                        if (eVar2 != null) {
                            arrayList.add(eVar2);
                        }
                    }
                } else if (eVar != null) {
                    arrayList.add(eVar);
                }
                c0127p.f0(arrayList);
                obj = arrayList;
            } else {
                o5 = o7;
                z3 = true;
                obj = objL3;
            }
            a aVar2 = new a(-1953651383, z3, new C0042a(8, (List) obj));
            boolean zG2 = c0127p.g(n5);
            Object objL4 = c0127p.L();
            if (zG2 || objL4 == obj2) {
                objL4 = new K(n5);
                c0127p.f0(objL4);
            }
            H h4 = (H) objL4;
            int i18 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            q qVarD = V.a.d(c0127p, qVar4);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar3 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar3);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, h4);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i18))) {
                p046m0.a.h(i18, c0127p, i18, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            aVar2.invoke(c0127p, 0);
            c0127p.q(z3);
            o6 = o5;
            qVar3 = qVar4;
            i11 = i9;
            i12 = i10;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new F(qVar3, interfaceC0781e, interfaceC0783g, i11, i12, o6, aVar, i6, i7);
        }
    }

    public static final long b(List list, f fVar, f fVar2, int i4, int i5, int i6, int i7, int i8, K k4) {
        int i9 = 0;
        if (list.isEmpty()) {
            return C0634i.a(0, 0);
        }
        int i10 = Log.LOG_LEVEL_OFF;
        E e4 = new E(i7, k4, p3.l.d(0, i4, 0, Log.LOG_LEVEL_OFF), i8, i5, i6);
        G g4 = (G) p067r2.l.J(0, list);
        int iIntValue = g4 != null ? ((Number) fVar2.b(g4, 0, Integer.valueOf(i4))).intValue() : 0;
        int iIntValue2 = g4 != null ? ((Number) fVar.b(g4, 0, Integer.valueOf(iIntValue))).intValue() : 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        if (e4.b(list.size() > 1, 0, C0634i.a(i4, Log.LOG_LEVEL_OFF), g4 == null ? null : new C0634i(C0634i.a(iIntValue2, iIntValue)), 0, 0, 0, false, false).f9450b) {
            C0634i c0634iA = k4.a(0, 0, g4 != null);
            return C0634i.a(c0634iA != null ? (int) (c0634iA.f8752a & 4294967295L) : 0, 0);
        }
        int size = list.size();
        int i14 = i4;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < size) {
            int i18 = i14 - iIntValue2;
            int i19 = i15 + 1;
            int iMax = Math.max(i13, iIntValue);
            G g5 = (G) p067r2.l.J(i19, list);
            int iIntValue3 = g5 != null ? ((Number) fVar2.b(g5, Integer.valueOf(i19), Integer.valueOf(i4))).intValue() : i9;
            int iIntValue4 = g5 != null ? ((Number) fVar.b(g5, Integer.valueOf(i19), Integer.valueOf(iIntValue3))).intValue() + i5 : 0;
            boolean z3 = i15 + 2 < list.size();
            int i20 = i19 - i17;
            i15 = i19;
            C0667c c0667cB = e4.b(z3, i20, C0634i.a(i18, i10), g5 == null ? null : new C0634i(C0634i.a(iIntValue4, iIntValue3)), i11, i12, iMax, false, false);
            if (c0667cB.f9449a) {
                int i21 = iMax + i6 + i12;
                D dA = e4.a(c0667cB, g5 != null, i11, i21, i18, i20);
                int i22 = iIntValue4 - i5;
                i11++;
                if (c0667cB.f9450b) {
                    if (dA != null && !dA.f10740d) {
                        i21 += ((int) (dA.f10739c & 4294967295L)) + i6;
                    }
                    i12 = i21;
                    return C0634i.a(i12 - i6, i15);
                }
                i14 = i4;
                i12 = i21;
                iIntValue2 = i22;
                i17 = i15;
                i13 = 0;
            } else {
                i13 = iMax;
                i14 = i18;
                iIntValue2 = iIntValue4;
            }
            iIntValue = iIntValue3;
            i16 = i15;
            i9 = 0;
            i10 = Log.LOG_LEVEL_OFF;
        }
        i15 = i16;
        return C0634i.a(i12 - i6, i15);
    }

    public static final long c(G g4, N n4, long j4, c cVar) {
        if (AbstractC0778b.g(AbstractC0778b.f(g4)) != 0.0f) {
            n4.getClass();
            int iF0 = g4.f0(Log.LOG_LEVEL_OFF);
            return C0634i.a(iF0, g4.j0(iF0));
        }
        AbstractC0778b.f(g4);
        Q qC = g4.c(j4);
        cVar.invoke(qC);
        n4.getClass();
        return C0634i.a(qC.n0(), qC.m0());
    }
}
