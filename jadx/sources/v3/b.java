package v3;

import E2.s;
import E2.v;
import E2.w;
import N2.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p067r2.l;
import p067r2.x;
import u3.C0834h;
import u3.D;
import u3.G;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f12128a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c4) {
        if ('0' <= c4 && c4 < ':') {
            return c4 - '0';
        }
        if ('a' <= c4 && c4 < 'g') {
            return c4 - 'W';
        }
        if ('A' <= c4 && c4 < 'G') {
            return c4 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c4);
    }

    public static final LinkedHashMap b(ArrayList arrayList) {
        String str = z.f11529e;
        z zVarH = p078u1.c.h("/", false);
        p064q2.i[] iVarArr = {new p064q2.i(zVarH, new g(zVarH, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(x.n(1));
        x.q(linkedHashMap, iVarArr);
        for (g gVar : l.T(arrayList, new h())) {
            if (((g) linkedHashMap.put(gVar.f12143a, gVar)) == null) {
                while (true) {
                    z zVar = gVar.f12143a;
                    z zVarC = zVar.c();
                    if (zVarC == null) {
                        break;
                    }
                    g gVar2 = (g) linkedHashMap.get(zVarC);
                    if (gVar2 != null) {
                        gVar2.f12159q.add(zVar);
                        break;
                    }
                    g gVar3 = new g(zVarC, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMap.put(zVarC, gVar3);
                    gVar3.f12159q.add(zVar);
                    gVar = gVar3;
                }
            }
        }
        return linkedHashMap;
    }

    public static final String c(int i4) {
        p3.d.q(16);
        String string = Integer.toString(i4, 16);
        E2.l.d("toString(...)", string);
        return "0x".concat(string);
    }

    public static final g d(D d4) throws IOException {
        int iK = d4.k();
        if (iK != 33639248) {
            throw new IOException("bad zip: expected " + c(33639248) + " but was " + c(iK));
        }
        d4.G(4L);
        short sZ = d4.z();
        int i4 = sZ & 65535;
        if ((sZ & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i4));
        }
        int iZ = d4.z() & 65535;
        int iZ2 = d4.z() & 65535;
        int iZ3 = d4.z() & 65535;
        long jK = ((long) d4.k()) & 4294967295L;
        v vVar = new v();
        vVar.f880d = ((long) d4.k()) & 4294967295L;
        v vVar2 = new v();
        vVar2.f880d = ((long) d4.k()) & 4294967295L;
        int iZ4 = d4.z() & 65535;
        int iZ5 = d4.z() & 65535;
        int iZ6 = d4.z() & 65535;
        d4.G(8L);
        v vVar3 = new v();
        vVar3.f880d = ((long) d4.k()) & 4294967295L;
        String strA = d4.A(iZ4);
        if (o.w0(strA, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j4 = vVar2.f880d == 4294967295L ? 8 : 0L;
        if (vVar.f880d == 4294967295L) {
            j4 += (long) 8;
        }
        if (vVar3.f880d == 4294967295L) {
            j4 += (long) 8;
        }
        long j5 = j4;
        w wVar = new w();
        w wVar2 = new w();
        w wVar3 = new w();
        s sVar = new s();
        e(d4, iZ5, new j(sVar, j5, vVar2, d4, vVar, vVar3, wVar, wVar2, wVar3));
        if (j5 > 0 && !sVar.f877d) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strA2 = d4.A(iZ6);
        String str = z.f11529e;
        return new g(p078u1.c.h("/", false).e(strA), N2.v.l0(strA, false, "/"), strA2, jK, vVar.f880d, vVar2.f880d, iZ, vVar3.f880d, iZ3, iZ2, (Long) wVar.f881d, (Long) wVar2.f881d, (Long) wVar3.f881d, 57344);
    }

    public static final void e(D d4, int i4, D2.e eVar) throws IOException {
        long j4 = i4;
        while (j4 != 0) {
            if (j4 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iZ = d4.z() & 65535;
            long jZ = ((long) d4.z()) & 65535;
            long j5 = j4 - ((long) 4);
            if (j5 < jZ) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            d4.C(jZ);
            C0834h c0834h = d4.f11448e;
            long j6 = c0834h.f11489e;
            eVar.invoke(Integer.valueOf(iZ), Long.valueOf(jZ));
            long j7 = (c0834h.f11489e + jZ) - j6;
            if (j7 < 0) {
                throw new IOException(B.j.g(iZ, "unsupported zip: too many bytes processed for "));
            }
            if (j7 > 0) {
                c0834h.S(j7);
            }
            j4 = j5 - jZ;
        }
    }

    public static final g f(D d4, g gVar) throws IOException {
        int iK = d4.k();
        if (iK != 67324752) {
            throw new IOException("bad zip: expected " + c(67324752) + " but was " + c(iK));
        }
        d4.G(2L);
        short sZ = d4.z();
        int i4 = sZ & 65535;
        if ((sZ & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + c(i4));
        }
        d4.G(18L);
        long jZ = ((long) d4.z()) & 65535;
        int iZ = d4.z() & 65535;
        d4.G(jZ);
        if (gVar == null) {
            d4.G(iZ);
            return null;
        }
        w wVar = new w();
        w wVar2 = new w();
        w wVar3 = new w();
        e(d4, iZ, new i(d4, wVar, wVar2, wVar3));
        return new g(gVar.f12143a, gVar.f12144b, gVar.f12145c, gVar.f12146d, gVar.f12147e, gVar.f12148f, gVar.f12149g, gVar.f12150h, gVar.f12151i, gVar.f12152j, gVar.f12153k, gVar.f12154l, gVar.f12155m, (Integer) wVar.f881d, (Integer) wVar2.f881d, (Integer) wVar3.f881d);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public static final int g(G g4, int i4) {
        int i5;
        E2.l.e("<this>", g4);
        int i6 = i4 + 1;
        int length = g4.f11460h.length;
        int[] iArr = g4.f11461i;
        E2.l.e("<this>", iArr);
        int i7 = length - 1;
        int i8 = 0;
        while (i8 <= i7) {
            i5 = (i8 + i7) >>> 1;
            int i9 = iArr[i5];
            if (i9 < i6) {
                i8 = i5 + 1;
            } else {
                if (i9 <= i6) {
                    if (i5 >= 0) {
                        return i5;
                    }
                    return ~i5;
                }
                i7 = i5 - 1;
            }
        }
        i5 = (-i8) - 1;
        if (i5 >= 0) {
            return i5;
        }
        return ~i5;
    }
}
