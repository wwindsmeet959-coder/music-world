package G;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.W;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.P;
import p009c0.U;
import p013d1.AbstractC0551d;
import p053o.AbstractC0649j;
import p057p.C0;
import p072t.Z;
import p081v0.AbstractC0871f0;

/* JADX INFO: renamed from: G.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0069e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S0.x f1167a = new S0.x(true, 14);

    public static final void a(boolean z3, D2.a aVar, V.q qVar, long j4, C0 c4, S0.x xVar, P p4, long j5, float f4, float f5, R.a aVar2, C0127p c0127p, int i4, int i5) {
        int i6;
        V.q qVar2;
        long jFloatToRawIntBits;
        C0 c0O;
        P pA;
        long jA;
        float f6;
        float f7;
        int i7;
        P p5;
        S0.x xVar2;
        C0 c5;
        V.q qVar3;
        S0.x xVar3;
        P p6;
        long j6;
        c0127p.X(1431928300);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.h(z3) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.i(aVar) ? 32 : 16;
        }
        int i8 = i6 | 3456;
        if ((i4 & 24576) == 0) {
            i8 = i6 | 11648;
        }
        int i9 = 196608 | i8;
        if ((1572864 & i4) == 0) {
            i9 = 720896 | i8;
        }
        if ((12582912 & i4) == 0) {
            i9 |= 4194304;
        }
        int i10 = i9 | 905969664;
        int i11 = i5 | 6;
        if ((i5 & 48) == 0) {
            i11 |= c0127p.i(aVar2) ? 32 : 16;
        }
        if ((306783379 & i10) == 306783378 && (i11 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
            qVar3 = qVar;
            j6 = j4;
            c5 = c4;
            xVar3 = xVar;
            p6 = p4;
            jA = j5;
            f6 = f4;
            f7 = f5;
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                qVar2 = V.n.f3688a;
                float f8 = 0;
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (((long) Float.floatToRawIntBits(f8)) << 32);
                c0O = AbstractC0551d.o(c0127p);
                S0.x xVar4 = f1167a;
                float f9 = r.f1241a;
                int i12 = I.f.f1564b;
                E e4 = (E) c0127p.l(F.f1064a);
                switch (AbstractC0649j.b(i12)) {
                    case 0:
                        pA = e4.f1063e;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 1:
                        pA = F.a(e4.f1063e);
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 2:
                        pA = e4.f1059a;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 3:
                        pA = F.a(e4.f1059a);
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 4:
                        pA = p086x.e.f12236a;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 5:
                        pA = e4.f1062d;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 6:
                        float f10 = (float) 0.0d;
                        pA = p086x.d.a(e4.f1062d, new p086x.b(f10), null, new p086x.b(f10), 6);
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 7:
                        pA = F.a(e4.f1062d);
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 8:
                        pA = e4.f1061c;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 9:
                        pA = AbstractC0514p.f7286a;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    case 10:
                        pA = e4.f1060b;
                        jA = AbstractC0072h.a((C0070f) c0127p.l(AbstractC0072h.f1214a), 37);
                        f6 = r.f1241a;
                        f7 = r.f1242b;
                        i7 = i10 & (-33087489);
                        p5 = pA;
                        xVar2 = xVar4;
                        break;
                    default:
                        throw new B1.c();
                }
            } else {
                c0127p.Q();
                int i13 = i10 & (-33087489);
                qVar2 = qVar;
                jFloatToRawIntBits = j4;
                c0O = c4;
                p5 = p4;
                jA = j5;
                f6 = f4;
                f7 = f5;
                i7 = i13;
                xVar2 = xVar;
            }
            c0127p.r();
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            if (objL == obj) {
                objL = new p053o.M(Boolean.FALSE);
                c0127p.f0(objL);
            }
            p053o.M m4 = (p053o.M) objL;
            m4.f9197c.setValue(Boolean.valueOf(z3));
            if (((Boolean) m4.f9196b.getValue()).booleanValue() || ((Boolean) m4.f9197c.getValue()).booleanValue()) {
                Object objL2 = c0127p.L();
                if (objL2 == obj) {
                    objL2 = C0103d.N(new U(U.f7257b), W.f1975i);
                    c0127p.f0(objL2);
                }
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL2;
                P0.b bVar = (P0.b) c0127p.l(AbstractC0871f0.f11906f);
                int i14 = i7;
                boolean zG = ((i7 & 7168) == 2048) | c0127p.g(bVar);
                Object objL3 = c0127p.L();
                if (zG || objL3 == obj) {
                    objL3 = new H.d(jFloatToRawIntBits, bVar, new C0067c(interfaceC0102c0, 0));
                    c0127p.f0(objL3);
                }
                S0.k.a((H.d) objL3, aVar, xVar2, R.f.b(2126968933, new C0065a(qVar2, m4, interfaceC0102c0, c0O, p5, jA, f6, f7, aVar2), c0127p), c0127p, (i14 & 112) | 3072 | ((i14 >> 9) & 896), 0);
            } else {
                xVar2 = xVar2;
            }
            c5 = c0O;
            qVar3 = qVar2;
            xVar3 = xVar2;
            p6 = p5;
            j6 = jFloatToRawIntBits;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0066b(z3, aVar, qVar3, j6, c5, xVar3, p6, jA, f6, f7, aVar2, i4, i5);
        }
    }

    public static final void b(R.a aVar, D2.a aVar2, V.q qVar, D2.e eVar, D2.e eVar2, boolean z3, s sVar, Z z4, p068s.i iVar, C0127p c0127p, int i4) {
        int i5;
        boolean z5;
        int i6;
        V.q qVar2;
        Z z6;
        D2.e eVar3;
        D2.e eVar4;
        p068s.i iVar2;
        s sVar2;
        V.q qVar3;
        D2.e eVar5;
        D2.e eVar6;
        boolean z7;
        s sVar3;
        Z z8;
        p068s.i iVar3;
        c0127p.X(1826340448);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0127p.i(aVar) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar2) ? 32 : 16;
        }
        int i7 = 224640 | i5;
        if ((i4 & 1572864) == 0) {
            i7 = 748928 | i5;
        }
        int i8 = 113246208 | i7;
        if ((38347923 & i8) == 38347922 && c0127p.C()) {
            c0127p.Q();
            qVar3 = qVar;
            eVar5 = eVar;
            eVar6 = eVar2;
            z7 = z3;
            sVar3 = sVar;
            z8 = z4;
            iVar3 = iVar;
        } else {
            c0127p.S();
            if ((i4 & 1) == 0 || c0127p.A()) {
                V.n nVar = V.n.f3688a;
                float f4 = r.f1241a;
                C0070f c0070f = (C0070f) c0127p.l(AbstractC0072h.f1214a);
                s sVar4 = c0070f.f1176K;
                if (sVar4 == null) {
                    sVar4 = new s(AbstractC0072h.a(c0070f, I.e.f1560i), AbstractC0072h.a(c0070f, I.e.f1561j), AbstractC0072h.a(c0070f, I.e.f1562k), C0518u.c(I.e.f1552a, AbstractC0072h.a(c0070f, I.e.f1557f)), C0518u.c(I.e.f1553b, AbstractC0072h.a(c0070f, I.e.f1558g)), C0518u.c(I.e.f1554c, AbstractC0072h.a(c0070f, I.e.f1559h)));
                    c0070f.f1176K = sVar4;
                }
                z5 = true;
                i6 = i8 & (-3670017);
                qVar2 = nVar;
                z6 = r.f1243c;
                eVar3 = null;
                eVar4 = null;
                iVar2 = null;
                sVar2 = sVar4;
            } else {
                c0127p.Q();
                i6 = i8 & (-3670017);
                qVar2 = qVar;
                eVar3 = eVar;
                eVar4 = eVar2;
                z5 = z3;
                sVar2 = sVar;
                z6 = z4;
                iVar2 = iVar;
            }
            c0127p.r();
            y.b(aVar, aVar2, qVar2, eVar3, eVar4, z5, sVar2, z6, iVar2, c0127p, i6 & 268435454);
            qVar3 = qVar2;
            eVar5 = eVar3;
            eVar6 = eVar4;
            z7 = z5;
            sVar3 = sVar2;
            z8 = z6;
            iVar3 = iVar2;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0068d(aVar, aVar2, qVar3, eVar5, eVar6, z7, sVar3, z8, iVar3, i4, 0);
        }
    }
}
