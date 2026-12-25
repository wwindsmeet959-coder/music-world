package f3;

import I0.E;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p000a.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t f7914l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final E f7915m;

    public h(t tVar, e3.c cVar) {
        E2.l.e("json", cVar);
        this.f7914l = tVar;
        this.f7915m = cVar.f7711b;
    }

    @Override // c3.a
    public final E c() {
        return this.f7915m;
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final long d() {
        t tVar = this.f7914l;
        String strJ = tVar.j();
        try {
            E2.l.e("<this>", strJ);
            p064q2.t tVarP = G2.a.P(strJ);
            if (tVarP != null) {
                return tVarP.f10145d;
            }
            N2.v.n0(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            t.n(tVar, "Failed to parse type 'ULong' for input '" + strJ + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // c3.a
    public final int m(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        throw new IllegalStateException("unsupported");
    }

    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final int u() {
        t tVar = this.f7914l;
        String strJ = tVar.j();
        try {
            E2.l.e("<this>", strJ);
            p064q2.r rVarO = G2.a.O(strJ);
            if (rVarO != null) {
                return rVarO.f10143d;
            }
            N2.v.n0(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            t.n(tVar, "Failed to parse type 'UInt' for input '" + strJ + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final byte w() {
        p064q2.p pVar;
        t tVar = this.f7914l;
        String strJ = tVar.j();
        try {
            E2.l.e("<this>", strJ);
            p064q2.r rVarO = G2.a.O(strJ);
            if (rVarO != null) {
                int i4 = rVarO.f10143d;
                if (Integer.compareUnsigned(i4, 255) > 0) {
                    pVar = null;
                } else {
                    pVar = new p064q2.p((byte) i4);
                }
            } else {
                pVar = null;
            }
            if (pVar != null) {
                return pVar.f10141d;
            }
            N2.v.n0(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            t.n(tVar, "Failed to parse type 'UByte' for input '" + strJ + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    @Override // p000a.a, kotlinx.serialization.encoding.Decoder
    public final short y() {
        p064q2.w wVar;
        t tVar = this.f7914l;
        String strJ = tVar.j();
        try {
            E2.l.e("<this>", strJ);
            p064q2.r rVarO = G2.a.O(strJ);
            if (rVarO != null) {
                int i4 = rVarO.f10143d;
                if (Integer.compareUnsigned(i4, 65535) > 0) {
                    wVar = null;
                } else {
                    wVar = new p064q2.w((short) i4);
                }
            } else {
                wVar = null;
            }
            if (wVar != null) {
                return wVar.f10148d;
            }
            N2.v.n0(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            t.n(tVar, "Failed to parse type 'UShort' for input '" + strJ + '\'', 0, null, 6);
            throw null;
        }
    }
}
