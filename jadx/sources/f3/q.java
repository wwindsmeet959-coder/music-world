package f3;

import C.C0028l;
import E2.x;
import I0.E;
import d3.C0583s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonNull;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p000a.a implements Decoder, c3.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e3.c f7935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f7936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f7937n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final E f7938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e3.h f7940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k f7941r;

    public q(e3.c cVar, w wVar, t tVar, SerialDescriptor serialDescriptor) {
        E2.l.e("json", cVar);
        E2.l.e("descriptor", serialDescriptor);
        this.f7935l = cVar;
        this.f7936m = wVar;
        this.f7937n = tVar;
        this.f7938o = cVar.f7711b;
        this.f7939p = -1;
        e3.h hVar = cVar.f7710a;
        this.f7940q = hVar;
        this.f7941r = hVar.f7740f ? null : new k(serialDescriptor);
    }

    /* JADX DEBUG: Class process forced to load method for inline: f3.t.n(f3.t, java.lang.String, int, java.lang.String, int):void */
    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final float A() {
        t tVar = this.f7937n;
        String strJ = tVar.j();
        try {
            float f4 = Float.parseFloat(strJ);
            if (this.f7935l.f7710a.f7745k || !(Float.isInfinite(f4) || Float.isNaN(f4))) {
                return f4;
            }
            l.m(tVar, Float.valueOf(f4));
            throw null;
        } catch (IllegalArgumentException unused) {
            t.n(tVar, "Failed to parse type 'float' for input '" + strJ + '\'', 0, null, 6);
            throw null;
        }
    }

    public final kotlinx.serialization.json.b C0() {
        return new p(this.f7935l.f7710a, this.f7937n).c();
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final double E() {
        t tVar = this.f7937n;
        String strJ = tVar.j();
        try {
            double d4 = Double.parseDouble(strJ);
            if (this.f7935l.f7710a.f7745k || !(Double.isInfinite(d4) || Double.isNaN(d4))) {
                return d4;
            }
            l.m(tVar, Double.valueOf(d4));
            throw null;
        } catch (IllegalArgumentException unused) {
            t.n(tVar, "Failed to parse type 'double' for input '" + strJ + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final c3.a a(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        e3.c cVar = this.f7935l;
        w wVarL = l.l(cVar, serialDescriptor);
        t tVar = this.f7937n;
        C0028l c0028l = tVar.f7953b;
        int i4 = c0028l.f507e + 1;
        c0028l.f507e = i4;
        Object[] objArr = (Object[]) c0028l.f508f;
        if (i4 == objArr.length) {
            int i5 = i4 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i5);
            E2.l.d("copyOf(...)", objArrCopyOf);
            c0028l.f508f = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf((int[]) c0028l.f509g, i5);
            E2.l.d("copyOf(...)", iArrCopyOf);
            c0028l.f509g = iArrCopyOf;
        }
        ((Object[]) c0028l.f508f)[i4] = serialDescriptor;
        tVar.g(wVarL.f7965d);
        if (tVar.r() == 4) {
            t.n(tVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = wVarL.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new q(cVar, wVarL, tVar, serialDescriptor);
        }
        return (this.f7936m == wVarL && cVar.f7710a.f7740f) ? this : new q(cVar, wVarL, tVar, serialDescriptor);
    }

    @Override // p000a.a, c3.a
    public final void b(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        e3.c cVar = this.f7935l;
        if (cVar.f7710a.f7736b && serialDescriptor.e() == 0) {
            while (m(serialDescriptor) != -1) {
            }
        }
        t tVar = this.f7937n;
        if (tVar.v() && !cVar.f7710a.f7748n) {
            l.i(tVar, "");
            throw null;
        }
        tVar.g(this.f7936m.f7966e);
        C0028l c0028l = tVar.f7953b;
        int i4 = c0028l.f507e;
        int[] iArr = (int[]) c0028l.f509g;
        if (iArr[i4] == -2) {
            iArr[i4] = -1;
            c0028l.f507e = i4 - 1;
        }
        int i5 = c0028l.f507e;
        if (i5 != -1) {
            c0028l.f507e = i5 - 1;
        }
    }

    @Override // c3.a
    public final E c() {
        return this.f7938o;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final long d() {
        return this.f7937n.h();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x011a  */
    /* JADX WARN: Code duplicated, block: B:46:0x011b  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x011b, please report this as an issue */
    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final Object f(KSerializer kSerializer) {
        String message;
        String strA;
        e3.c cVar = this.f7935l;
        t tVar = this.f7937n;
        C0028l c0028l = tVar.f7953b;
        E2.l.e("deserializer", kSerializer);
        try {
            if ((kSerializer instanceof Z2.b) && !cVar.f7710a.f7743i) {
                String strQ = tVar.q(l.f(cVar, ((Z2.b) kSerializer).getDescriptor()), this.f7940q.f7737c);
                if (strQ != null) {
                    try {
                        p046m0.d.L((Z2.b) kSerializer, this, strQ);
                        throw null;
                    } catch (Z2.c e4) {
                        String message2 = e4.getMessage();
                        E2.l.b(message2);
                        String strP0 = N2.o.P0(N2.o.Y0(message2, '\n'), ".");
                        String message3 = e4.getMessage();
                        E2.l.b(message3);
                        t.n(tVar, strP0, 0, N2.o.V0(message3, '\n', ""), 2);
                        throw null;
                    }
                }
                if ((kSerializer instanceof Z2.b) && !cVar.f7710a.f7743i) {
                    String strF = l.f(cVar, ((Z2.b) kSerializer).getDescriptor());
                    kotlinx.serialization.json.b bVarC0 = C0();
                    String strB = ((Z2.b) kSerializer).getDescriptor().b();
                    if (!(bVarC0 instanceof kotlinx.serialization.json.c)) {
                        throw l.b("Expected " + x.a(kotlinx.serialization.json.c.class).b() + ", but had " + x.a(bVarC0.getClass()).b() + " as the serialized body of " + strB + " at element: " + c0028l.e(), bVarC0.toString(), -1);
                    }
                    kotlinx.serialization.json.c cVar2 = (kotlinx.serialization.json.c) bVarC0;
                    kotlinx.serialization.json.b bVar = (kotlinx.serialization.json.b) cVar2.get(strF);
                    if (bVar != null) {
                        kotlinx.serialization.json.d dVarA = e3.i.a(bVar);
                        strA = dVarA instanceof JsonNull ? null : dVarA.a();
                    }
                    try {
                        p046m0.d.L((Z2.b) kSerializer, this, strA);
                        throw null;
                    } catch (Z2.c e5) {
                        String message4 = e5.getMessage();
                        E2.l.b(message4);
                        throw l.b(message4, cVar2.toString(), -1);
                    }
                }
                return kSerializer.deserialize(this);
                message = e.getMessage();
                E2.l.b(message);
                if (N2.o.v0(message, "at path", false)) {
                    throw e;
                }
                throw new Z2.a(e.f5543d, e.getMessage() + " at path: " + c0028l.e(), e);
            }
            return kSerializer.deserialize(this);
        } catch (Z2.a e6) {
            message = e6.getMessage();
            E2.l.b(message);
            if (N2.o.v0(message, "at path", false)) {
                throw e6;
            }
            throw new Z2.a(e6.f5543d, e6.getMessage() + " at path: " + c0028l.e(), e6);
        }
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final boolean g() {
        boolean z3;
        boolean z4;
        t tVar = this.f7937n;
        int iU = tVar.u();
        String str = tVar.f7956e;
        if (iU == str.length()) {
            t.n(tVar, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iU) == '\"') {
            iU++;
            z3 = true;
        } else {
            z3 = false;
        }
        int iT = tVar.t(iU);
        if (iT >= str.length() || iT == -1) {
            t.n(tVar, "EOF", 0, null, 6);
            throw null;
        }
        int i4 = iT + 1;
        int iCharAt = str.charAt(iT) | ' ';
        if (iCharAt == 102) {
            tVar.c(i4, "alse");
            z4 = false;
        } else {
            if (iCharAt != 116) {
                t.n(tVar, "Expected valid boolean literal prefix, but had '" + tVar.j() + '\'', 0, null, 6);
                throw null;
            }
            tVar.c(i4, "rue");
            z4 = true;
        }
        if (z3) {
            if (tVar.f7952a == str.length()) {
                t.n(tVar, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(tVar.f7952a) != '\"') {
                t.n(tVar, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            tVar.f7952a++;
        }
        return z4;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final boolean i() {
        k kVar = this.f7941r;
        return ((kVar != null ? kVar.f7918b : false) || this.f7937n.w(true)) ? false : true;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final char k() {
        t tVar = this.f7937n;
        String strJ = tVar.j();
        if (strJ.length() == 1) {
            return strJ.charAt(0);
        }
        t.n(tVar, "Expected single char, but got '" + strJ + '\'', 0, null, 6);
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v22, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v23, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v25, resolved type: java.lang.Object[] */
    /* JADX WARN: Code duplicated, block: B:176:0x02c7 A[EDGE_INSN: B:176:0x02c7->B:177:0x02c8 BREAK  A[LOOP:2: B:159:0x0266->B:208:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c3.a
    public final int m(SerialDescriptor serialDescriptor) throws Throwable {
        boolean zV;
        boolean z3;
        boolean z4;
        String strS;
        E2.l.e("descriptor", serialDescriptor);
        w wVar = this.f7936m;
        int iOrdinal = wVar.ordinal();
        t tVar = this.f7937n;
        boolean z5 = true;
        int i4 = 0;
        zV = false;
        boolean zV2 = false;
        Throwable th = null;
        char c4 = ':';
        e3.c cVar = this.f7935l;
        int i5 = -1;
        C0028l c0028l = tVar.f7953b;
        if (iOrdinal == 0) {
            boolean zV3 = tVar.v();
            while (true) {
                boolean zB = tVar.b();
                k kVar = this.f7941r;
                if (zB) {
                    e3.h hVar = this.f7940q;
                    boolean z6 = hVar.f7737c;
                    String strK = z6 ? tVar.k() : tVar.d();
                    tVar.g(c4);
                    int iH = l.h(serialDescriptor, cVar, strK);
                    if (iH != -3) {
                        if (hVar.f7742h) {
                            boolean zL = serialDescriptor.l(iH);
                            SerialDescriptor serialDescriptorK = serialDescriptor.k(iH);
                            if (!zL || serialDescriptorK.i() || !tVar.w(z5)) {
                                if (E2.l.a(serialDescriptorK.c(), b3.g.f7110k) && ((!serialDescriptorK.i() || !tVar.w(false)) && (strS = tVar.s(z6)) != null)) {
                                    int iH2 = l.h(serialDescriptorK, cVar, strS);
                                    boolean z7 = !cVar.f7710a.f7740f && serialDescriptorK.i();
                                    if (iH2 == -3 && (zL || z7)) {
                                        tVar.i();
                                    }
                                }
                            }
                            zV = tVar.v();
                            z3 = false;
                        }
                        if (kVar != null) {
                            C0583s c0583s = kVar.f7917a;
                            if (iH < 64) {
                                c0583s.f7662c |= 1 << iH;
                            } else {
                                int i6 = (iH >>> 6) - 1;
                                long[] jArr = c0583s.f7663d;
                                jArr[i6] = jArr[i6] | (1 << (iH & 63));
                            }
                        }
                        i5 = iH;
                    } else {
                        zV = false;
                        z3 = true;
                    }
                    if (z3) {
                        boolean z8 = hVar.f7736b;
                        String str = tVar.f7956e;
                        if (!z8) {
                            tVar.m("Encountered an unknown key '" + strK + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.", N2.o.J0(str.subSequence(0, tVar.f7952a).toString(), strK, 6));
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bR = tVar.r();
                        if (bR == 8 || bR == 6) {
                            while (true) {
                                byte bR2 = tVar.r();
                                z4 = true;
                                if (bR2 != 1) {
                                    if (bR2 == 8 || bR2 == 6) {
                                        arrayList.add(Byte.valueOf(bR2));
                                    } else if (bR2 == 9) {
                                        if (((Number) p067r2.l.N(arrayList)).byteValue() != 8) {
                                            throw l.b("found ] instead of } at path: " + c0028l, str, tVar.f7952a);
                                        }
                                        if (arrayList.isEmpty()) {
                                            throw new NoSuchElementException("List is empty.");
                                        }
                                        arrayList.remove(p067r2.m.t(arrayList));
                                    } else if (bR2 == 7) {
                                        if (((Number) p067r2.l.N(arrayList)).byteValue() != 6) {
                                            throw l.b("found } instead of ] at path: " + c0028l, str, tVar.f7952a);
                                        }
                                        if (arrayList.isEmpty()) {
                                            throw new NoSuchElementException("List is empty.");
                                        }
                                        arrayList.remove(p067r2.m.t(arrayList));
                                    } else if (bR2 == 10) {
                                        t.n(tVar, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    tVar.e();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z6) {
                                    tVar.j();
                                } else {
                                    tVar.d();
                                }
                            }
                        } else {
                            tVar.j();
                            z4 = true;
                        }
                        zV3 = tVar.v();
                        z5 = z4;
                    } else {
                        zV3 = zV;
                        z5 = true;
                    }
                    i4 = 0;
                    th = null;
                    c4 = ':';
                } else {
                    if (zV3 && !cVar.f7710a.f7748n) {
                        l.i(tVar, "object");
                        throw th;
                    }
                    if (kVar == null) {
                        i5 = -1;
                        break;
                    }
                    C0583s c0583s2 = kVar.f7917a;
                    SerialDescriptor serialDescriptor2 = c0583s2.f7660a;
                    int iE = serialDescriptor2.e();
                    while (true) {
                        long j4 = c0583s2.f7662c;
                        long j5 = -1;
                        j jVar = c0583s2.f7661b;
                        if (j4 == -1) {
                            if (iE <= 64) {
                                i5 = -1;
                                break;
                            }
                            long[] jArr2 = c0583s2.f7663d;
                            int length = jArr2.length;
                            loop3: while (true) {
                                if (i4 >= length) {
                                    i5 = -1;
                                    break;
                                }
                                int i7 = i4 + 1;
                                int i8 = i7 * 64;
                                long j6 = jArr2[i4];
                                while (true) {
                                    if (j6 != j5) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j6);
                                        j6 |= 1 << iNumberOfTrailingZeros;
                                        int i9 = iNumberOfTrailingZeros + i8;
                                        if (((Boolean) jVar.invoke(serialDescriptor2, Integer.valueOf(i9))).booleanValue()) {
                                            jArr2[i4] = j6;
                                            i5 = i9;
                                            break;
                                        }
                                        j5 = -1;
                                    } else {
                                        jArr2[i4] = j6;
                                        i4 = i7;
                                        j5 = -1;
                                    }
                                }
                            }
                        } else {
                            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j4);
                            c0583s2.f7662c |= 1 << iNumberOfTrailingZeros2;
                            if (((Boolean) jVar.invoke(serialDescriptor2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                                i5 = iNumberOfTrailingZeros2;
                                break;
                            }
                        }
                    }
                }
            }
        } else if (iOrdinal != 2) {
            boolean zV4 = tVar.v();
            if (tVar.b()) {
                int i10 = this.f7939p;
                if (i10 != -1 && !zV4) {
                    t.n(tVar, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i5 = i10 + 1;
                this.f7939p = i5;
            } else if (zV4 && !cVar.f7710a.f7748n) {
                l.i(tVar, "array");
                throw null;
            }
        } else {
            int i11 = this.f7939p;
            Object[] objArr = i11 % 2 != 0;
            if (objArr != true) {
                tVar.g(':');
            } else if (i11 != -1) {
                zV2 = tVar.v();
            }
            if (tVar.b()) {
                if (objArr != false) {
                    if (this.f7939p == -1) {
                        int i12 = tVar.f7952a;
                        if (zV2) {
                            t.n(tVar, "Unexpected leading comma", i12, null, 4);
                            throw null;
                        }
                    } else {
                        int i13 = tVar.f7952a;
                        if (!zV2) {
                            t.n(tVar, "Expected comma after the key-value pair", i13, null, 4);
                            throw null;
                        }
                    }
                }
                i5 = this.f7939p + 1;
                this.f7939p = i5;
            } else if (zV2 && !cVar.f7710a.f7748n) {
                l.i(tVar, "object");
                throw null;
            }
        }
        if (wVar != w.MAP) {
            ((int[]) c0028l.f509g)[c0028l.f507e] = i5;
        }
        return i5;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final Decoder r(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        return s.a(serialDescriptor) ? new h(this.f7937n, this.f7935l) : this;
    }

    @Override // p000a.a, c3.a
    public final Object t(SerialDescriptor serialDescriptor, int i4, KSerializer kSerializer, Object obj) {
        E2.l.e("descriptor", serialDescriptor);
        E2.l.e("deserializer", kSerializer);
        boolean z3 = this.f7936m == w.MAP && (i4 & 1) == 0;
        C0028l c0028l = this.f7937n.f7953b;
        if (z3) {
            int[] iArr = (int[]) c0028l.f509g;
            int i5 = c0028l.f507e;
            if (iArr[i5] == -2) {
                ((Object[]) c0028l.f508f)[i5] = m.f7920a;
            }
        }
        Object objT = super.t(serialDescriptor, i4, kSerializer, obj);
        if (z3) {
            int[] iArr2 = (int[]) c0028l.f509g;
            int i6 = c0028l.f507e;
            if (iArr2[i6] != -2) {
                int i7 = i6 + 1;
                c0028l.f507e = i7;
                Object[] objArr = (Object[]) c0028l.f508f;
                if (i7 == objArr.length) {
                    int i8 = i7 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i8);
                    E2.l.d("copyOf(...)", objArrCopyOf);
                    c0028l.f508f = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf((int[]) c0028l.f509g, i8);
                    E2.l.d("copyOf(...)", iArrCopyOf);
                    c0028l.f509g = iArrCopyOf;
                }
            }
            Object[] objArr2 = (Object[]) c0028l.f508f;
            int i9 = c0028l.f507e;
            objArr2[i9] = objT;
            ((int[]) c0028l.f509g)[i9] = -2;
        }
        return objT;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final int u() {
        t tVar = this.f7937n;
        long jH = tVar.h();
        int i4 = (int) jH;
        if (jH == i4) {
            return i4;
        }
        t.n(tVar, "Failed to parse int for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final byte w() {
        t tVar = this.f7937n;
        long jH = tVar.h();
        byte b4 = (byte) jH;
        if (jH == b4) {
            return b4;
        }
        t.n(tVar, "Failed to parse byte for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final short y() {
        t tVar = this.f7937n;
        long jH = tVar.h();
        short s3 = (short) jH;
        if (jH == s3) {
            return s3;
        }
        t.n(tVar, "Failed to parse short for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final String z() {
        boolean z3 = this.f7940q.f7737c;
        t tVar = this.f7937n;
        return z3 ? tVar.k() : tVar.i();
    }
}
